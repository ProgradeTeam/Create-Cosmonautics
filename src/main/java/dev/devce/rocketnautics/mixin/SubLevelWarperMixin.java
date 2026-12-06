package dev.devce.rocketnautics.mixin;

import dev.devce.rocketnautics.content.physics.SpaceTransitionHandler;
import dev.egg.dimensionalsable.SubLevelWarper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(value = SubLevelWarper.class, remap = false)
public class SubLevelWarperMixin {
    
    @ModifyArg(
    method = "warpConnectedSubLevels(Ldev/ryanhcode/sable/sublevel/ServerSubLevel;Ljava/util/List;Lnet/minecraft/server/level/ServerLevel;Lorg/joml/Vector3d;Lorg/joml/Quaterniond;)I",
    at = @At(value = "INVOKE", target = "Lnet/minecraft/world/phys/AABB;inflate(D)Lnet/minecraft/world/phys/AABB;"),
    index = 0
    )
    private static double entityDetectionTolerance(double original) {
        return SpaceTransitionHandler.WARP_ENTITY_DETECTION_TOLERANCE;
    }
}