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
        assertEquals(200, modules.size());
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
}
