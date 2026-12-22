package dev.baoplus.addon;

import dev.baoplus.addon.modules.core.AutoSprint;
import dev.baoplus.addon.modules.core.GuiScaleGuard;
import dev.baoplus.addon.modules.core.LagMeter;
import meteordevelopment.meteorclient.addons.MeteorAddon;
import meteordevelopment.meteorclient.systems.modules.Category;
import meteordevelopment.meteorclient.systems.modules.Modules;

public final class BaoPlusAddon extends MeteorAddon {
    public static final Category CORE = new Category("BaoPlus");

    @Override
    public void onInitialize() {
        Modules.get().add(new GuiScaleGuard());
        Modules.get().add(new LagMeter());
        Modules.get().add(new AutoSprint());
        info("BaoPlus Addon initialized. Core wave: 3 modules registered.");
    }

    @Override
    public void onRegisterCategories() {
        Modules.registerCategory(CORE);
    }

    @Override
    public String getPackage() {
        return "dev.baoplus.addon";
    }

    @Override
    public String getName() {
        return "BaoPlus Addon";
    }
}
