package com.nodelay7ar8.mixin;

import com.nodelay7ar8.Settings;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.Mouse;
import net.minecraft.util.hit.HitResult;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Mouse.class)
public class MouseMixin {
    @Shadow @Final private MinecraftClient client;

    // Sends an entity hit the moment you click instead of waiting for the next tick.
    @Inject(method = "onMouseButton", at = @At("TAIL"))
    private void sevenar8$instantHit(long window, int button, int action, int mods, CallbackInfo ci) {
        if (!Settings.INSTANT_HIT || action != 1) return;
        if (client.player == null || client.interactionManager == null) return;
        if (client.currentScreen != null || client.getOverlay() != null) return;
        if (!client.options.attackKey.matchesMouse(button)) return;
        if (client.player.isUsingItem() || client.player.isSpectator() || client.player.isCreative()) return;
        if (client.crosshairTarget == null || client.crosshairTarget.getType() != HitResult.Type.ENTITY) return;

        // Apply a pending hotbar switch first so the hit uses the right item.
        for (int i = 0; i < 9; i++) {
            while (client.options.hotbarKeys[i].wasPressed()) {
                client.player.getInventory().selectedSlot = i;
            }
        }
        while (client.options.attackKey.wasPressed()) {
            ((MinecraftClientInvoker) client).sevenar8$doAttack();
        }
    }
}
