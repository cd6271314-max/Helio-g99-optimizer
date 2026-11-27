package com.heliog99.optimizer.mixin;

import com.heliog99.optimizer.RenderUtils;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.texture.Sprite;
import net.minecraft.client.texture.SpriteAtlasTexture;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import java.util.List;

@Mixin(SpriteAtlasTexture.class)
public class BlockAnimationCullMixin {
    @Shadow
    private List<Sprite.TickableAnimation> animatedSprites;

    @Inject(method = "tickAnimatedSprites", at = @At("HEAD"), cancellable = true)
    private void onTickAnimatedSprites(CallbackInfo ci) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.world == null || client.player == null) return;
        if (RenderUtils.shouldSkipBlockAnimation(client.player.getX(), client.player.getY(), client.player.getZ())) {
            ci.cancel();
        }
    }
}
