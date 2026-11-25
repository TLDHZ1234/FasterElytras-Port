package com.avicario.fasterelytras.mixin;

import com.avicario.fasterelytras.config.FlightConfig;
import com.avicario.fasterelytras.utility.MathUtil;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.FireworkRocketEntity;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

/**
 * Replaces the constant 1.5 boost of vanilla fireworks with an altitude driven speed.
 * Works on 1.20.1 and 1.21.1 (both use {@code attachedToEntity} and a single
 * {@code LivingEntity#setDeltaMovement(Vec3)} call inside {@code tick()}).
 */
@Mixin(FireworkRocketEntity.class)
public class FireworkRocketEntityMixin {

    @Shadow
    private LivingEntity attachedToEntity;

    @ModifyArg(
            method = "tick",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/entity/LivingEntity;setDeltaMovement(Lnet/minecraft/world/phys/Vec3;)V",
                    ordinal = 0
            )
    )
    private Vec3 fasterelytras$modifyRocketBoost(Vec3 originalVelocity) {
        LivingEntity shooter = this.attachedToEntity;
        if (shooter == null || !shooter.isFallFlying()) {
            return originalVelocity;
        }

        FlightConfig config = FlightConfig.getOrCreateInstance();

        Vec3 rotation = shooter.getLookAngle();
        Vec3 velocity = shooter.getDeltaMovement();

        double speed;
        if (config.isAltitudeDeterminesSpeed()) {
            speed = Mth.clamp(
                    MathUtil.getLinealValue(
                            config.getMinHeight(), config.getMinSpeed(),
                            config.getMaxHeight(), config.getMaxSpeed(),
                            shooter.getY()),
                    config.getMinSpeed(),
                    config.getMaxSpeed());
        } else {
            speed = config.getMaxSpeed();
        }

        double speedMultiplier = 0.0000006453840919839 * speed * speed
                + 0.0508467 * speed
                - 0.202377;

        return velocity.add(
                rotation.x * 0.1 + (rotation.x * speedMultiplier - velocity.x) * 0.5,
                rotation.y * 0.1 + (rotation.y * speedMultiplier - velocity.y) * 0.5,
                rotation.z * 0.1 + (rotation.z * speedMultiplier - velocity.z) * 0.5);
    }
}
