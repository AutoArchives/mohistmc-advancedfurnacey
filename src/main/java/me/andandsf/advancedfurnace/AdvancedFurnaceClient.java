package me.andandsf.advancedfurnace;

import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.core.WritableRegistry;

public class AdvancedFurnaceClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        MenuScreens.register(
                (WritableRegistry<MenuScreens.ScreenConstructor<?, ?>>) BuiltInClientRegistries.MENU_SCREEN,
                AdvancedFurnace.ADVANCED_FURNACE_SCREEN_HANDLER,
                AdvancedFurnaceScreen::new
        );
    }
}
