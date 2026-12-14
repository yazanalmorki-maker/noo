package com.nodelay7ar8.mixin;

import com.nodelay7ar8.Settings;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LivingEntity.class)
public class LivingEntityMixin {
    @Shadow private int jumpingCooldown;

    @Inject(method = "tickMovement", at = @At("HEAD"))
    private void sevenar8$noJumpDelay(CallbackInfo ci) {
        if (Settings.NO_JUMP_DELAY && (Object) this == MinecraftClient.getInstance().player) {
            jumpingCooldown = 0;
        }
    }
}
