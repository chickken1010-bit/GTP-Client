package dev.baoplus.addon.modules.core;

import dev.baoplus.addon.BaoPlusAddon;
import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.meteorclient.settings.BoolSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.AxeItem;
import net.minecraft.item.SwordItem;

public final class AutoWeapon extends Module {
    private final Setting<Boolean> preferAxe = settings.getDefaultGroup().add(
        new BoolSetting.Builder().name("uu-tien-riu")
            .description("Ưu tiên rìu trước kiếm khi tìm vũ khí trong hotbar.")
            .defaultValue(false).build());
    private final Setting<Boolean> onlyWhenTargeting = settings.getDefaultGroup().add(
        new BoolSetting.Builder().name("chi-khi-nham-muc-tieu")
            .description("Chỉ tự chọn vũ khí khi crosshair đang nhắm sinh vật sống.")
            .defaultValue(true).build());

    public AutoWeapon() {
        super(BaoPlusAddon.CORE, "auto-weapon",
            "Tự chọn kiếm/rìu từ hotbar khi nhắm sinh vật sống; không tự tạo vật phẩm hoặc thay đổi sát thương máy chủ.");
    }

    @EventHandler
    private void onTick(TickEvent.Post event) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || mc.world == null) return;
        if (onlyWhenTargeting.get() && !(mc.targetedEntity instanceof LivingEntity)) return;
        int selected = -1;
        for (int i = 0; i < 9; i++) {
            var item = mc.player.getInventory().getStack(i).getItem();
            if (preferAxe.get() ? item instanceof AxeItem : item instanceof SwordItem) {
                selected = i;
                break;
            }
        }
        if (selected >= 0) mc.player.getInventory().setSelectedSlot(selected);
    }

    @Override public String getInfoString() { return preferAxe.get() ? "rìu ưu tiên" : "kiếm ưu tiên"; }
}
