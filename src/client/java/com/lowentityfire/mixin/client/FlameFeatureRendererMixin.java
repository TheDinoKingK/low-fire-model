package com.lowentityfire.mixin.client;

import com.lowentityfire.config.Config;
import net.minecraft.client.renderer.feature.FlameFeatureRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(FlameFeatureRenderer.class)
public class FlameFeatureRendererMixin {
    // modifies fire scale matrix
    @ModifyArg(method = "prepare", at = @At(value = "INVOKE", target = "Lcom/mojang/blaze3d/vertex/PoseStack$Pose;scale(FFF)V"), index=1)
    private float adjustFlameTransform(float s) {
        return Config.ENABLED ?  s * Config.HEIGHT / 100 : s; // replaces y inside pose.scale(s,s,s) with the new value
    }
}
