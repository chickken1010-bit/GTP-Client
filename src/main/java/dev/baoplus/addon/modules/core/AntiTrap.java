package dev.baoplus.addon.modules.core;

import dev.baoplus.addon.BaoPlusAddon;
import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.meteorclient.settings.BoolSetting;
import meteordevelopment.meteorclient.settings.IntSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.MinecraftClient;
import net.minecraft.item.Items;
import net.minecraft.util.Hand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;

public final class AntiTrap extends Module {
    private final Setting<Integer> threshold = settings.getDefaultGroup().add(
        new IntSetting.Builder().name("so-mat-bi-chan")
            .description("Số hướng ngang bị block chắn để xác định trạng thái bị kẹt.")
            .defaultValue(3).range(2, 4).sliderRange(2, 4).build());
    private final Setting<Boolean> autoPearl = settings.getDefaultGroup().add(
        new BoolSetting.Builder().name("tu-nem-pearl")
            .description("Tự ném pearl khi bị kẹt và máu đủ cao; có thể dịch chuyển tới vị trí nguy hiểm.")
            .defaultValue(false).build());
    private final Setting<Integer> cooldown = settings.getDefaultGroup().add(
        new IntSetting.Builder().name("hoi-chieu-tick")
            .description("Số tick tối thiểu giữa các lần thử thoát.")
            .defaultValue(40).range(10, 200).sliderRange(10, 100).build());

    private int blockedSides, ticks;
    private boolean trapped;

    public AntiTrap() {
        super(BaoPlusAddon.CORE, "anti-trap",
            "Phát hiện bị bao vây bởi block và hiển thị cảnh báo; tùy chọn dùng ender pearl để thoát khi đủ máu.");
    }

    @EventHandler
    private void onTick(TickEvent.Post event) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || mc.world == null || mc.interactionManager == null) return;
        if (ticks > 0) ticks--;
        BlockPos pos = mc.player.getBlockPos();
        blockedSides = 0;
        for (Direction direction : Direction.Type.HORIZONTAL) {
            BlockPos side = pos.offset(direction);
            boolean blocked = !mc.world.getBlockState(side).isAir()
                && !mc.world.getBlockState(side.up()).isAir();
            if (blocked) blockedSides++;
        }
        trapped = blockedSides >= threshold.get() || mc.world.getBlockState(pos).isOf(net.minecraft.block.Blocks.COBWEB);
        if (!trapped || !autoPearl.get() || ticks > 0 || mc.player.getHealth() < 8.0F) return;
        for (int i = 0; i < 9; i++) {
            if (mc.player.getInventory().getStack(i).isOf(Items.ENDER_PEARL)) {
                int old = mc.player.getInventory().selectedSlot;
                mc.player.getInventory().selectedSlot = i;
                mc.interactionManager.interactItem(mc.player, Hand.MAIN_HAND);
                mc.player.swingHand(Hand.MAIN_HAND);
                mc.player.getInventory().selectedSlot = old;
                ticks = cooldown.get();
                break;
            }
        }
    }

    @Override public String getInfoString() { return trapped ? "§cBỊ BẪY" : "an toàn"; }
}
