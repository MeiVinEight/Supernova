package org.mve.sn.mixin;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.state.BlockBehaviour;
import org.mve.sn.world.level.block.state.SupernovaBlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(BlockBehaviour.BlockStateBase.class)
public abstract class BlockBehavior$BlockStateBaseMixin implements SupernovaBlockState
{
	@Unique
	public long supernova$timestamp = 0;

	@Unique
	public BlockPos supernova$cachedExitPortalPos = null;

	@Override
	public long supernova$timestamp()
	{
		return this.supernova$timestamp;
	}

	@Override
	public BlockPos cachedExitPortalPos()
	{
		return this.supernova$cachedExitPortalPos;
	}

	@Override
	public void cachedExitPortalPos(long timestamp, BlockPos pos)
	{
		this.supernova$timestamp = timestamp;
		this.supernova$cachedExitPortalPos = pos;
	}
}
