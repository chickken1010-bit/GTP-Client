package dev.baoplus.addon.modules.core;

import dev.baoplus.addon.BaoPlusAddon;
import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.meteorclient.settings.BoolSetting;
import meteordevelopment.meteorclient.settings.IntSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.block.RespawnAnchorBlock;
import net.minecraft.client.MinecraftClient;
import net.minecraft.item.Items;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;

public final class AnchorMacro extends Module {
    private final Setting<Boolean> autoCharge = settings.getDefaultGroup().add(
        new BoolSetting.Builder().name("tu-sac-glowstone")
            .description("Tự dùng glowstone khi crosshair nhắm respawn anchor chưa đầy.")
            .defaultValue(true).build());
    private final Setting<Boolean> autoDetonate = settings.getDefaultGroup().add(
        new BoolSetting.Builder().name("tu-kich-no-ngoai-nether")
            .description("Tự kích hoạt anchor đã nạp khi ở dimension không hỗ trợ respawn anchor; có thể gây nổ sát người.")
            .defaultValue(false).build());
    private final Setting<Integer> delay = settings.getDefaultGroup().add(
        new IntSetting.Builder().name("tre-tick")
            .description("Số tick tối thiểu giữa hai thao tác anchor.")
            .defaultValue(4).range(1, 20).sliderRange(1, 10).build());

    private int ticks;

    public AnchorMacro() {
        super(BaoPlusAddon.CORE, "anchor-macro",
            "Tự sạc respawn anchor bằng glowstone và tùy chọn kích nổ ngoài Nether; bật chế độ nổ có thể gây sát thương cho chính người dùng.");
    }

    @EventHandler
    private void onTick(TickEvent.Post event) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || mc.world == null || mc.interactionManager == null
            || !(mc.crosshairTarget instanceof BlockHitResult hit)) return;
        var state = mc.world.getBlockState(hit.getBlockPos());
        if (!state.isOf(net.minecraft.block.Blocks.RESPAWN_ANCHOR)) return;
        if (++ticks < delay.get()) return;
        int charges = state.get(RespawnAnchorBlock.CHARGES);
        boolean respawnWorks = mc.world.getDimension().respawnAnchorWorks();
        if (autoCharge.get() && charges < 4 && mc.player.getMainHandStack().isOf(Items.GLOWSTONE)) {
            mc.interactionManager.interactBlock(mc.player, Hand.MAIN_HAND, hit);
            mc.player.swingHand(Hand.MAIN_HAND);
            ticks = 0;
            return;
        }
        if (autoDetonate.get() && !respawnWorks && charges > 0) {
            mc.interactionManager.interactBlock(mc.player, Hand.MAIN_HAND, hit);
            mc.player.swingHand(Hand.MAIN_HAND);
            ticks = 0;
        }
    }

    @Override public String getInfoString() { return autoDetonate.get() ? "nổ: bật" : "an toàn"; }
}
