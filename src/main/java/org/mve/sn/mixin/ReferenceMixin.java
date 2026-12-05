package org.mve.sn.mixin;

import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponentMap;
import net.minecraft.core.component.DataComponents;
import net.minecraft.resources.ResourceKey;
import org.jspecify.annotations.Nullable;
import org.mve.sn.world.item.Stackable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Holder.Reference.class)
public abstract class ReferenceMixin
{
	@Shadow
	public abstract ResourceKey<?> key();

	@Shadow
	@Nullable
	private Object value;

	@Inject(
		method = "components",
		at = @At("RETURN"),
		cancellable = true
	)
	private void components$RETURN(CallbackInfoReturnable<DataComponentMap> cir)
	{
		Integer stack;
		if (this.value instanceof Stackable stackable && ((stack = stackable.stack()) != null))
			cir.setReturnValue(DataComponentMap.builder().addAll(cir.getReturnValue()).set(DataComponents.MAX_STACK_SIZE, stack).build());
	}
}
