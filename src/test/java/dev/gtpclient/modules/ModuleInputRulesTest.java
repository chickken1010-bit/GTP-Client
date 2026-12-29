package dev.gtpclient.modules;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

final class ModuleInputRulesTest {
    @Test
    void tpaRequestsRequireAnExactWhitelistedPlayerName() {
        String requester = ModuleInputRules.extractTpaRequester(
            "Alice_123 has requested to teleport to you.");
        assertEquals("Alice_123", requester);
        assertTrue(ModuleInputRules.isWhitelistedTpa(requester, "bob, alice_123"));
        assertFalse(ModuleInputRules.isWhitelistedTpa(requester, "alice"));
        assertFalse(ModuleInputRules.isWhitelistedTpa(requester, ""));
    }

    @Test
    void unrelatedChatDoesNotBecomeATpaRequest() {
        assertNull(ModuleInputRules.extractTpaRequester("Alice joined the game."));
        assertNull(ModuleInputRules.extractTpaRequester(null));
    }

    @Test
    void sellCommandValidationRejectsCommandInjectionAndPunctuation() {
        assertTrue(ModuleInputRules.isSafeSellCommand("sell all"));
        assertTrue(ModuleInputRules.isSafeSellCommand("/sell_all"));
        assertFalse(ModuleInputRules.isSafeSellCommand("sell all; op me"));
        assertFalse(ModuleInputRules.isSafeSellCommand("say hello!"));
        assertFalse(ModuleInputRules.isSafeSellCommand(""));
        assertFalse(ModuleInputRules.isSafeSellCommand(null));
    }
}
