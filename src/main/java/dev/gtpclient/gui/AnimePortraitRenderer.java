package dev.gtpclient.gui;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.texture.NativeImageBackedTexture;
import net.minecraft.util.Identifier;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.Base64;

/** Bundled, offline anime portrait used by the ClickGUI side panel. */
public final class AnimePortraitRenderer {
    private static Identifier texture;
    private static boolean attempted;
    private AnimePortraitRenderer() {}

    private static void load() {
        if (attempted) return;
        attempted = true;
        try (InputStream in = AnimePortraitRenderer.class.getClassLoader()
                .getResourceAsStream("assets/baoplusclient/textures/gui/luna.jpg.b64")) {
            if (in == null) return;
            byte[] encoded = in.readAllBytes();
            byte[] jpg = Base64.getDecoder().decode(encoded);
            NativeImage image = NativeImage.read(new ByteArrayInputStream(jpg));
            texture = MinecraftClient.getInstance().getTextureManager()
                    .registerDynamicTexture("baoplus_luna", new NativeImageBackedTexture(image));
        } catch (Exception ignored) {
            texture = null;
        }
    }

    public static void render(DrawContext ctx, int x, int y, int width, int height) {
        load();
        if (texture != null) {
            ctx.drawTexture(texture, x, y, 0, 0, width, height, 96, 171);
        } else {
            ctx.fill(x, y, x + width, y + height, 0xFF20243A);
            ctx.drawCenteredTextWithShadow(MinecraftClient.getInstance().textRenderer,
                    "LUNA", x + width / 2, y + height / 2, 0xFFFFB7D4);
        }
    }
}
