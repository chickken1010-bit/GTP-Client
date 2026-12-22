package dev.baoplus.addon.modules.core;

import dev.baoplus.addon.BaoPlusAddon;
import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.meteorclient.settings.BoolSetting;
import meteordevelopment.meteorclient.settings.IntSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.block.Blocks;
import net.minecraft.client.MinecraftClient;
import net.minecraft.item.Items;
import net.minecraft.util.Hand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.hit.BlockHitResult;

public final class SurroundHelper extends Module {
    private final Setting<Integer> delay = settings.getDefaultGroup().add(
        new IntSetting.Builder().name("tre-dat-tick")
            .description("Số tick tối thiểu giữa hai lần đặt block.")
            .defaultValue(2).range(1, 20).sliderRange(1, 10).build());
    private final Setting<Boolean> safeMode = settings.getDefaultGroup().add(
        new BoolSetting.Builder().name("che-do-an-toan")
            .description("Chỉ đặt khi đang đứng đất và không ở trong chất lỏng.")
            .defaultValue(true).build());

    private int ticks;

    public SurroundHelper() {
        super(BaoPlusAddon.CORE, "surround-helper",
            "Đặt obsidian quanh chân người chơi để hỗ trợ dựng surround; chỉ dùng block có sẵn trong hotbar, server có thể từ chối đặt.");
    }

    @EventHandler
    private void onTick(TickEvent.Post event) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || mc.world == null || mc.interactionManager == null) return;
        if (safeMode.get() && (!mc.player.isOnGround() || mc.player.isTouchingWater() || mc.player.isInLava())) return;
        if (++ticks < delay.get()) return;
        int slot = -1;
        for (int i = 0; i < 9; i++) {
            if (mc.player.getInventory().getStack(i).isOf(Items.OBSIDIAN)) { slot = i; break; }
        }
        if (slot < 0) return;
        BlockPos feet = mc.player.getBlockPos();
        Direction[] directions = {Direction.NORTH, Direction.SOUTH, Direction.EAST, Direction.WEST};
        for (Direction direction : directions) {
            BlockPos target = feet.offset(direction);
            if (!mc.world.getBlockState(target).isReplaceable()) continue;
            BlockPos support = target.down();
            if (mc.world.getBlockState(support).isAir()) continue;
            int oldSlot = mc.player.getInventory().getSelectedSlot();
            mc.player.getInventory().setSelectedSlot(slot);
            BlockHitResult hit = new BlockHitResult(Vec3d.ofCenter(support).add(0, 0.5, 0), Direction.UP, support, false);
            mc.interactionManager.interactBlock(mc.player, Hand.MAIN_HAND, hit);
            mc.player.swingHand(Hand.MAIN_HAND);
            mc.player.getInventory().setSelectedSlot(oldSlot);
            ticks = 0;
            return;
        }
    }

    @Override public String getInfoString() { return delay.get() + " tick"; }
}
