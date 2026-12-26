package dev.gtpclient.modules;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

/** Declarative module conflict rules. Dependencies can be added as feature packs grow. */
public final class ModuleDependencyManager {
    private static final Map<String, Set<String>> CONFLICTS = new LinkedHashMap<>();
    private ModuleDependencyManager() {}
    public static void registerConflict(String first, String second) {
        CONFLICTS.computeIfAbsent(first, ignored -> new LinkedHashSet<>()).add(second);
        CONFLICTS.computeIfAbsent(second, ignored -> new LinkedHashSet<>()).add(first);
    }
    public static String conflictFor(String moduleName) {
        for (String otherName : CONFLICTS.getOrDefault(moduleName, Set.of())) {
            ModuleManager.Module other = ModuleManager.find(otherName);
            if (other != null && other.enabled) return moduleName + " conflicts with enabled module " + otherName + ". Disable it first.";
        }
        return null;
    }
}