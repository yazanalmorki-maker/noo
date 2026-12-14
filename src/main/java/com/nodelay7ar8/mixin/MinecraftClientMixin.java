package com.nodelay7ar8.mixin;

import com.nodelay7ar8.Settings;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.item.BlockItem;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(MinecraftClient.class)
public class MinecraftClientMixin {
    @Shadow protected int attackCooldown;
    @Shadow private int itemUseCooldown;
    @Shadow public ClientPlayerEntity player;

    // Stops clicks being swallowed after a missed swing.
    // The <= 10 check keeps vanilla's lock used right after closing a menu.
    @Inject(method = "doAttack", at = @At("HEAD"))
    private void sevenar8$noHitDelay(CallbackInfoReturnable<Boolean> cir) {
        if (Settings.NO_HIT_DELAY && attackCooldown > 0 && attackCooldown <= 10) {
            attackCooldown = 0;
        }
    }

    // Blocks only, so held fireworks are not spammed.
    @Inject(method = "handleInputEvents", at = @At("HEAD"))
    private void sevenar8$fastPlace(CallbackInfo ci) {
        if (Settings.FAST_PLACE && player != null
                && player.getMainHandStack().getItem() instanceof BlockItem) {
            itemUseCooldown = 0;
        }
    }
}
