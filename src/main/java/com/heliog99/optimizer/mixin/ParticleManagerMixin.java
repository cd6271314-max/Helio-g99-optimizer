package com.heliog99.optimizer.mixin;

import com.heliog99.optimizer.RenderUtils;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ParticleManager.class)
public class ParticleManagerMixin {
    @Inject(method = "addParticle(Lnet/minecraft/client/particle/Particle;)V", at = @At("HEAD"), cancellable = true)
    private void onAddParticle(Particle particle, CallbackInfo ci) {
        if (RenderUtils.shouldCull(particle.getBoundingBox().getCenter().x, particle.getBoundingBox().getCenter().y, particle.getBoundingBox().getCenter().z, true)) {
            ci.cancel();
        }
    }
}
