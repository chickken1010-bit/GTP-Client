package dev.gtpclient.modules;
import net.minecraft.client.MinecraftClient;
import net.minecraft.text.Text;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Consumer;

/** Isolated per-module tick handlers; one module failure cannot stop the client tick. */
public final class ModuleRuntime {
    private static final Map<String, Consumer<MinecraftClient>> TICKS = new LinkedHashMap<>();
    private static final Map<String,Runnable> ENABLE = new LinkedHashMap<>();
    private static final Map<String,Runnable> DISABLE = new LinkedHashMap<>();
    private ModuleRuntime() {}
    public static void register(String moduleName, Consumer<MinecraftClient> tick) {
        if (ModuleManager.find(moduleName) == null) throw new IllegalArgumentException("Unknown module: " + moduleName);
        if (TICKS.putIfAbsent(moduleName, tick) != null) throw new IllegalStateException("Tick handler already registered: " + moduleName);
    }
    public static void registerLifecycle(String moduleName,Runnable onEnable,Runnable onDisable) {
        if (ModuleManager.find(moduleName)==null) throw new IllegalArgumentException("Unknown module: "+moduleName);
        ENABLE.put(moduleName,onEnable==null?()->{}:onEnable);
        DISABLE.put(moduleName,onDisable==null?()->{}:onDisable);
    }
    public static void transition(ModuleManager.Module module,boolean enabled) {
        if(module.enabled==enabled)return;
        try {
            module.enabled=enabled;
            Runnable callback=(enabled?ENABLE:DISABLE).get(module.name);
            if(callback!=null)callback.run();
            module.lastError="";
        } catch(RuntimeException error) {
            module.enabled=false;
            try { Runnable cleanup=DISABLE.get(module.name); if(cleanup!=null)cleanup.run(); } catch(RuntimeException ignored) {}
            module.lastError=error.getClass().getSimpleName()+": "+String.valueOf(error.getMessage());
        }
    }
    public static void tick(MinecraftClient client) {
        for (var entry : TICKS.entrySet()) {
            ModuleManager.Module module = ModuleManager.find(entry.getKey());
            if (module == null || !ModuleManager.on(module.name)) continue;
            try {
                entry.getValue().accept(client);
            } catch (RuntimeException error) {
                module.enabled = false;
                String failure=error.getClass().getSimpleName() + ": " + String.valueOf(error.getMessage());
                try { Runnable cleanup=DISABLE.get(module.name); if(cleanup!=null)cleanup.run(); } catch(RuntimeException cleanupError) { failure += " | cleanup: "+cleanupError.getMessage(); }
                module.lastError = failure;
                if (client.player != null) client.player.sendMessage(Text.literal("[BảoPlusClient] " + module.name + " disabled after an error: " + module.lastError), false);
                ConfigManager.save();
            }
        }
    }
}