package dev.baoplus.addon.modules.core;

import dev.baoplus.addon.BaoPlusAddon;
import meteordevelopment.meteorclient.settings.IntSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.systems.modules.Module;
import net.minecraft.client.MinecraftClient;
import net.minecraft.item.ItemStack;

public final class DurabilityAlert extends Module {
    private final Setting<Integer> threshold = settings.getDefaultGroup().add(
        new IntSetting.Builder().name("nguong-do-ben")
            .description("Cảnh báo khi độ bền còn lại của trang bị bằng hoặc thấp hơn ngưỡng.")
            .defaultValue(20).range(1, 500).sliderRange(1, 100).build());

    public DurabilityAlert() {
        super(BaoPlusAddon.CORE, "durability-alert",
            "Theo dõi độ bền giáp và vật phẩm đang cầm; chỉ cảnh báo, không tự sửa hoặc thay trang bị.");
    }

    private int lowestRemaining() {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null) return -1;
        int lowest = Integer.MAX_VALUE;
        for (ItemStack stack : mc.player.getInventory().armor) {
            if (!stack.isEmpty() && stack.isDamageable()) lowest = Math.min(lowest, stack.getMaxDamage() - stack.getDamage());
        }
        ItemStack main = mc.player.getMainHandStack();
        if (!main.isEmpty() && main.isDamageable()) lowest = Math.min(lowest, main.getMaxDamage() - main.getDamage());
        ItemStack off = mc.player.getOffHandStack();
        if (!off.isEmpty() && off.isDamageable()) lowest = Math.min(lowest, off.getMaxDamage() - off.getDamage());
        return lowest == Integer.MAX_VALUE ? -1 : lowest;
    }

    @Override
    public String getInfoString() {
        int remaining = lowestRemaining();
        if (remaining < 0) return "không có";
        return remaining <= threshold.get() ? "§c" + remaining + " độ bền" : remaining + " độ bền";
    }
}
