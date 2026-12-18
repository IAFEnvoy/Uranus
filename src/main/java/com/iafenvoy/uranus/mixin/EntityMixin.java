package com.iafenvoy.uranus.mixin;

import com.iafenvoy.uranus.object.entity.collision.ICustomCollisions;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Entity.class)
public abstract class EntityMixin {
    @Inject(method = "collide", at = @At("HEAD"), cancellable = true)
    private void uranus$applyCustomCollisions(Vec3 movement, CallbackInfoReturnable<Vec3> cir) {
        if ((Object) this instanceof ICustomCollisions)
            cir.setReturnValue(ICustomCollisions.getAllowedMovementForEntity((Entity) (Object) this, movement));
    }
}
