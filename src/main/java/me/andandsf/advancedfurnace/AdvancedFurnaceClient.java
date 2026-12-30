package me.andandsf.advancedfurnace;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.registries.DependentDeferredRegister;

@Mod(value = AdvancedFurnace.MOD_ID, dist = Dist.CLIENT)
@EventBusSubscriber(modid = AdvancedFurnace.MOD_ID, value = Dist.CLIENT)
public class AdvancedFurnaceClient {

    private static final DependentDeferredRegister.MenuScreen MENU_SCREENS = DependentDeferredRegister.createMenuScreens(AdvancedFurnace.MOD_ID);

    static {
        MENU_SCREENS.registerScreen(AdvancedFurnace.ADVANCED_FURNACE_SCREEN_HANDLER, AdvancedFurnaceScreen::new);
    }

    public AdvancedFurnaceClient(IEventBus modEventBus) {
        MENU_SCREENS.register(modEventBus);
    }
}
