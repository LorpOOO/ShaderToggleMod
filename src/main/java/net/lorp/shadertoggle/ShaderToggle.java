package net.lorp.shadertoggle;

import org.slf4j.Logger;
import com.mojang.logging.LogUtils;

import net.minecraft.client.Minecraft;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.common.NeoForge;

/**
 * Основний клас моду Shader Toggle
 */
@Mod(ShaderToggle.MOD_ID)
public class ShaderToggle {

    public static final String MOD_ID = "shadertoggle";
    public static final Logger LOGGER = LogUtils.getLogger();

    public ShaderToggle(IEventBus modEventBus) {
        // Реєструємо метод для common setup
        modEventBus.addListener(this::commonSetup);

        // Реєструємо ClientEvents для UI
        NeoForge.EVENT_BUS.addListener(ClientEvents::onScreenInit);
    }

    private void commonSetup(FMLCommonSetupEvent event) {
        LOGGER.info("ShaderToggle: common setup complete");
    }

    // Внутрішній клас для client-only подій
    @Mod.EventBusSubscriber(modid = ShaderToggle.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
    static class ClientModEvents {

        @SubscribeEvent
        static void onClientSetup(FMLClientSetupEvent event) {
            LOGGER.info("ShaderToggle: client setup complete");
            LOGGER.info("Minecraft User: {}", Minecraft.getInstance().getUser().getName());
        }
    }
}