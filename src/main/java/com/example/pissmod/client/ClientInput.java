package com.example.pissmod.client;

import com.example.pissmod.PissMod;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import org.lwjgl.glfw.GLFW;
import com.mojang.blaze3d.platform.InputConstants;

@EventBusSubscriber(modid = PissMod.MOD_ID, value = Dist.CLIENT, bus = EventBusSubscriber.Bus.MOD)
public final class ClientInput {
    private static final KeyMapping TOGGLE = new KeyMapping(
            "key.pissmod.toggle", InputConstants.Type.KEYSYM,
            GLFW.GLFW_KEY_G, "key.categories.pissmod");

    private static boolean opened = false;
    private static int sprayTicks = 0;

    private ClientInput() {}

    @SubscribeEvent
    public static void registerKeys(RegisterKeyMappingsEvent event) {
        event.register(TOGGLE);
    }

    @EventBusSubscriber(modid = PissMod.MOD_ID, value = Dist.CLIENT)
    public static class ClientEvents {
        @SubscribeEvent
        public static void onClientTick(ClientTickEvent.Post event) {
            Minecraft mc = Minecraft.getInstance();
            if (mc.player == null || mc.level == null) return;

            while (TOGGLE.consumeClick()) {
                opened = !opened;
                mc.player.displayClientMessage(Component.translatable(opened
                        ? "message.pissmod.opened" : "message.pissmod.closed"), true);
                mc.level.playLocalSound(mc.player.getX(), mc.player.getY(), mc.player.getZ(),
                        opened ? SoundEvents.ITEM_ARMOR_EQUIP_LEATHER : SoundEvents.ITEM_ARMOR_EQUIP_GENERIC,
                        SoundSource.PLAYERS, 1.8F, opened ? 0.75F : 0.9F, false);
            }

            boolean spraying = opened && mc.options.keyUse.isDown();
            if (!spraying) {
                sprayTicks = 0;
                return;
            }

            sprayTicks++;
            if (sprayTicks % 2 == 0) {
                var player = mc.player;
                var look = player.getLookAngle();
                double startX = player.getX() + look.x * 0.55;
                double startY = player.getEyeY() - 0.28 + look.y * 0.55;
                double startZ = player.getZ() + look.z * 0.55;
                for (int i = 0; i < 7; i++) {
                    double spread = 0.045;
                    mc.level.addParticle(ParticleTypes.FALLING_WATER,
                            startX, startY, startZ,
                            look.x * 0.65 + (player.getRandom().nextDouble() - 0.5) * spread,
                            look.y * 0.65 + (player.getRandom().nextDouble() - 0.5) * spread,
                            look.z * 0.65 + (player.getRandom().nextDouble() - 0.5) * spread);
                }
            }
        }
    }
}
