package dev.gtpclient.modules;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/** Small, deterministic validation helpers for chat-triggered modules. */
public final class ModuleInputRules {
    private static final Pattern TPA_REQUEST = Pattern.compile(
        "^\\s*([A-Za-z0-9_]{3,16})\\s+(?:has requested to teleport to you|requested to teleport to you|wants to teleport to you)\\b.*$",
        Pattern.CASE_INSENSITIVE);
    private static final Pattern SAFE_COMMAND = Pattern.compile("[A-Za-z0-9_ ]{1,64}");

    private ModuleInputRules() {}

    public static String extractTpaRequester(String message) {
        if (message == null) return null;
        Matcher matcher = TPA_REQUEST.matcher(message.trim());
        return matcher.matches() ? matcher.group(1) : null;
    }

    public static boolean isWhitelistedTpa(String requester, String whitelist) {
        if (requester == null || whitelist == null || whitelist.isBlank()) return false;
        for (String entry : whitelist.split(",")) {
            if (requester.equalsIgnoreCase(entry.trim())) return true;
        }
        return false;
    }

    public static boolean isSafeSellCommand(String command) {
        if (command == null) return false;
        String value = command.trim().replaceFirst("^/", "");
        return SAFE_COMMAND.matcher(value).matches();
    }
}
