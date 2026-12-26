package dev.gtpclient.modules;

import org.junit.jupiter.api.Test;

import java.util.HashSet;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class ModuleRegistryTest {
    @Test
    void everyRegisteredModuleHasUniqueSettings() {
        Set<String> moduleNames = new HashSet<>();
        for (ModuleManager.Module module : ModuleManager.all()) {
            assertTrue(moduleNames.add(module.name), "Duplicate module registration: " + module.name);
            assertFalse(module.settings.isEmpty(), "Module has no typed settings: " + module.name);

            Set<String> settingIds = new HashSet<>();
            for (ModuleSetting<?> setting : module.settings) {
                assertTrue(settingIds.add(setting.id()),
                    "Duplicate setting id: " + module.name + "." + setting.id());
            }
        }
        assertEquals(ModuleManager.all().size(), moduleNames.size());
    }

    @Test
    void everyModuleSettingRoundTripsItsDefaultValue() {
        for (ModuleManager.Module module : ModuleManager.all()) {
            for (ModuleSetting<?> setting : module.settings) {
                if (setting.kind() == ModuleSetting.Kind.GROUP) continue;
                String before = setting.serialize();
                setting.deserialize(before);
                String after = setting.serialize();
                assertEquals(before, after,
                    "Setting failed default round-trip: " + module.name + "." + setting.id()
                        + " (" + setting.kind() + ", value=" + setting.value()
                        + ", default=" + setting.defaultValue() + ", before=" + before + ", after=" + after + ")");
            }
        }
    }
}
