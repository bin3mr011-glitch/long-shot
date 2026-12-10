package com.example.longshot.mixin;

import com.example.longshot.LongShot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.projectile.PersistentProjectileEntity;
import net.minecraft.entity.projectile.ProjectileEntity;
import net.minecraft.item.BowItem;
import net.minecraft.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(ProjectileEntity.class)
public abstract class ProjectileEntityMixin {

    /**
     * Boosts launch speed of arrows fired from a bow with Long Shot.
     *   Level I   -> x1.20 speed
     *   Level II  -> x1.40 speed
     *   Level III -> x1.60 speed
     * ordinal 3 = the 4th float argument = "speed".
     */
    @ModifyVariable(
            method = "setVelocity(Lnet/minecraft/entity/Entity;FFFFF)V",
            at = @At("HEAD"),
            argsOnly = true,
            ordinal = 3)
    private float longshot$boostSpeed(float speed) {
        ProjectileEntity self = (ProjectileEntity) (Object) this;
        if (!(self instanceof PersistentProjectileEntity)) return speed;
        if (!(self.getOwner() instanceof LivingEntity owner)) return speed;

        ItemStack bow = owner.getActiveItem();
        if (!(bow.getItem() instanceof BowItem)) return speed;

        int level = LongShot.getLevel(bow);
        if (level <= 0) return speed;

        return speed * (1.0F + 0.2F * level);
    }
}
