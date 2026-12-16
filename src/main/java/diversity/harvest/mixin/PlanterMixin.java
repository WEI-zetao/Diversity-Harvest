package diversity.harvest.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.misterd.agritechevolved.Config;
import com.misterd.agritechevolved.blockentity.custom.AdvancedPlanterBlockEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(AdvancedPlanterBlockEntity.class)
abstract class PlanterMixin {
    @Unique private double o5$passiveProgress;

    // 缺电时按两种种植盆的基础时长折算进度，避免供电切换导致进度跳变。
    @WrapOperation(method = "tick", at = @At(value = "INVOKE",
        target = "Lcom/misterd/agritechevolved/blockentity/custom/AdvancedPlanterBlockEntity;consumeEnergy()Z"))
    private static boolean o5$advance(AdvancedPlanterBlockEntity planter, Operation<Boolean> consume) {
        if (consume.call(planter)) return true;
        return ((PlanterMixin) (Object) planter).o5$passiveTick();
    }

    @Unique
    private boolean o5$passiveTick() {
        o5$passiveProgress += Math.min(1.0, (double) Config.getAdvancedPlanterBaseProcessingTime()
            / Config.getPlanterBaseProcessingTime());
        if (o5$passiveProgress < 1.0) return false;
        o5$passiveProgress -= 1.0;
        return true;
    }
}
