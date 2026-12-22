package dev.baoplus.addon.modules.core;

import dev.baoplus.addon.BaoPlusAddon;
import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.meteorclient.settings.BoolSetting;
import meteordevelopment.meteorclient.settings.IntSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.block.BlockState;
import net.minecraft.client.MinecraftClient;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Items;
import net.minecraft.util.Hand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.hit.BlockHitResult;

public final class Scaffold extends Module {
    private final Setting<Integer> delay = settings.getDefaultGroup().add(
        new IntSetting.Builder().name("tre-dat-tick")
            .description("Số tick tối thiểu giữa hai lần đặt block.")
            .defaultValue(2).range(1, 20).sliderRange(1, 10).build());
    private final Setting<Boolean> safeMode = settings.getDefaultGroup().add(
        new BoolSetting.Builder().name("che-do-an-toan")
            .description("Chỉ đặt block khi người chơi gần mặt đất và có block đỡ bên cạnh.")
            .defaultValue(true).build());

    private int ticks;

    public Scaffold() {
        super(BaoPlusAddon.CORE, "scaffold",
            "Tự đặt block dưới chân khi vị trí kế tiếp trống và có mặt block lân cận để đặt; chỉ dùng block trong hotbar.");
    }

    @EventHandler
    private void onTick(TickEvent.Post event) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || mc.world == null || mc.interactionManager == null) return;
        if (++ticks < delay.get()) return;
        BlockPos target = mc.player.getBlockPos().down();
        if (!mc.world.getBlockState(target).isReplaceable()) return;
        if (safeMode.get() && (mc.player.fallDistance > 1.5F || mc.player.getY() - target.getY() > 1.5)) return;
        int slot = -1;
        for (int i = 0; i < 9; i++) {
            var stack = mc.player.getInventory().getStack(i);
            if (stack.getItem() instanceof BlockItem && stack.getItem() != Items.TNT
                && stack.getItem() != Items.SAND && stack.getItem() != Items.GRAVEL) {
                slot = i; break;
            }
        }
        if (slot < 0) return;
        for (Direction direction : Direction.values()) {
            BlockPos support = target.offset(direction);
            BlockState state = mc.world.getBlockState(support);
            if (state.isAir() || state.isReplaceable()) continue;
            Direction face = direction.getOpposite();
            Vec3d hitPos = Vec3d.ofCenter(support).add(face.getOffsetX() * 0.5,
                face.getOffsetY() * 0.5, face.getOffsetZ() * 0.5);
            int oldSlot = mc.player.getInventory().selectedSlot;
            mc.player.getInventory().selectedSlot = slot;
            BlockHitResult hit = new BlockHitResult(hitPos, face, support, false);
            mc.interactionManager.interactBlock(mc.player, Hand.MAIN_HAND, hit);
            mc.player.swingHand(Hand.MAIN_HAND);
            mc.player.getInventory().selectedSlot = oldSlot;
            ticks = 0;
            return;
        }
    }

    @Override public String getInfoString() { return delay.get() + " tick"; }
}
