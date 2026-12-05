package org.mve.sn.mixin;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.CollisionGetter;
import net.minecraft.world.phys.AABB;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(CollisionGetter.class)
public interface CollisionGetterMixin
{
	@Inject(
		method = "noEntityCollision",
		at = @At("HEAD"),
		cancellable = true
	)
	private void noEntityCollision$HEAD(Entity entity, AABB aabb, CallbackInfoReturnable<Boolean> cir)
	{
		if (entity != null && entity.is(EntityType.ITEM))
			cir.setReturnValue(true);
	}
}
