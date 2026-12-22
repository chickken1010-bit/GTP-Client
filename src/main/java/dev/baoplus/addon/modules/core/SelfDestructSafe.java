package dev.baoplus.addon.modules.core;

import dev.baoplus.addon.BaoPlusAddon;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.systems.modules.Modules;

/** Tắt nhanh các module BaoPlus và xóa dữ liệu tạm trong bộ nhớ mà không xóa cấu hình hay tệp người dùng. */
public final class SelfDestructSafe extends Module {
    private String status = "sẵn sàng";

    public SelfDestructSafe() {
        super(BaoPlusAddon.CORE, "self-destruct-safe",
            "Tắt các module BaoPlus khác và xóa bộ đệm packet đang chờ; không xóa tệp cấu hình, thế giới hay dữ liệu người dùng.");
    }

    @Override
    public void onActivate() {
        for (Module module : Modules.get().getGroup(BaoPlusAddon.CORE)) {
            if (module == this || !module.isActive()) continue;
            if (module instanceof PacketLogger logger) logger.clearPending();
            module.disable();
        }
        status = "đã tắt module BaoPlus";
        info("Đã tắt các module BaoPlus khác; không xóa tệp người dùng.");
    }

    @Override
    public String getInfoString() {
        return status;
    }
}
