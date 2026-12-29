package dev.gtpclient.modules;

import static org.junit.jupiter.api.Assertions.*;
import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;

final class ModuleSafetyPolicyTest {
    @Test
    void registryNamesAreUniqueAndMatchTheStandaloneBaseline() {
        var modules = ModuleManager.all();
        Set<String> names = new HashSet<>();
        for (var module : modules) assertTrue(names.add(module.name), "Duplicate module: " + module.name);
        assertEquals(172, modules.size());
    }

    @Test
    void serverSafeUsesAnExplicitDefaultDenyPolicy() {
        assertTrue(ModuleManager.isServerSafeAllowed("ServerSafe"));
        assertTrue(ModuleManager.isServerSafeAllowed("FPS"));
        assertTrue(ModuleManager.isServerSafeAllowed("Coordinates"));
        assertTrue(ModuleManager.isServerSafeAllowed("InventoryLedger"));
        assertFalse(ModuleManager.isServerSafeAllowed("KillAura"));
        assertFalse(ModuleManager.isServerSafeAllowed("Flight"));
        assertFalse(ModuleManager.isServerSafeAllowed("PlayerESP"));
        assertFalse(ModuleManager.isServerSafeAllowed("OreDensityAnalyzer"));
        assertFalse(ModuleManager.isServerSafeAllowed("ChunkClaimOverlay"));
        assertFalse(ModuleManager.isServerSafeAllowed("WaypointRoutePlanner"));
        assertFalse(ModuleManager.isServerSafeAllowed("NotARealModule"));
    }
    @Test
    void combatAndSurvivalModulesExposeUsableSettings() {
        assertEquals(1, ModuleManager.settingValue("AutoTotem", "delayTicks", Integer.class, -1));
        assertTrue(ModuleManager.settingValue("AutoTotem", "includeHotbar", Boolean.class, false));
        assertEquals(4.0, ModuleManager.settingValue("KillAura", "range", Double.class, -1.0));
        assertTrue(ModuleManager.settingValue("KillAura", "playersOnly", Boolean.class, false));
        assertEquals(65, ModuleManager.settingValue("KillAura", "rotationStrength", Integer.class, -1));
        assertTrue(ModuleManager.settingValue("AimAssist", "playersOnly", Boolean.class, false));
        assertTrue(ModuleManager.settingValue("TriggerBot", "playersOnly", Boolean.class, false));
        assertTrue(ModuleManager.settingValue("AutoClicker", "weaponOnly", Boolean.class, false));
    }

    @Test
    void retiredPlaceholderAndDuplicateModulesAreAbsent() {
        for (String retired : Set.of("WaypointDistanceHUD","WaypointBeam","WaypointArrivalAlert","WaypointDimensionFilter","WaypointColorTags","WaypointRoutePlanner","WaypointExport","WaypointImport","WaypointFolder","WaypointSearch","OreDensityAnalyzer","AncientDebrisFinder","DiamondVeinFinder","SpawnerFinder","TrialChamberFinder","VaultFinder","ChestClusterFinder","ShulkerClusterFinder","BarrelClusterFinder","HopperClusterFinder","FurnaceClusterFinder","Tracers","ItemESP","TargetESP","BlockHighlight","BurrowFinder","ChunkBorders","Waypoints")) {
            assertNull(ModuleManager.find(retired), "Retired module still registered: " + retired);
        }
    }

}
