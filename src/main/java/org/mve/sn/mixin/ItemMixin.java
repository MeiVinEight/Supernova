package org.mve.sn.mixin;

import net.minecraft.world.item.Item;
import org.mve.sn.world.item.Stackable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(Item.class)
public abstract class ItemMixin implements Stackable
{
	@Unique
	private Integer stackable;

	@Override
	public void stack(Integer size)
	{
		this.stackable = size;
	}

	@Override
	public Integer stack()
	{
		return this.stackable;
	}
}
