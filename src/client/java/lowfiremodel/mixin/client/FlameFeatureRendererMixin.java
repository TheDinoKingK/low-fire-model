package lowfiremodel.mixin.client;

import lowfiremodel.config.LowFireModelConfig;
import me.shedaniel.autoconfig.AutoConfig;
import net.minecraft.client.renderer.feature.FlameFeatureRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

@Mixin(FlameFeatureRenderer.class)
public class FlameFeatureRendererMixin {
    LowFireModelConfig config = AutoConfig.getConfigHolder(LowFireModelConfig.class).getConfig();;

    @Unique
    private float fTransform(float f, long mult) {
        return f * (float) mult / 100; // multiplies percentage by original transform value
    }

    // modifies fire scale matrix
    @ModifyArgs(method = "renderFlame", at = @At(value = "INVOKE", target = "Lcom/mojang/blaze3d/vertex/PoseStack$Pose;scale(FFF)V"))
    private void adjustFlameTransform(Args args) {
        if(config.FIRE_ADJUSTMENTS) {
            float f = args.get(0);
            args.set(1,fTransform(f,config.FIRE_HEIGHT)); // replaces y inside matricesEntry.scale(f, f, f) with the new value
            args.set(0,fTransform(f,config.FIRE_WIDTH)); // replaces x
            args.set(2, fTransform(f,config.FIRE_DEPTH)); // replaces z
        }
    }
}
