package org.mve.sn.world.level.block.state;

import net.minecraft.core.BlockPos;

public interface SupernovaBlockState
{
	long supernova$timestamp();
	BlockPos cachedExitPortalPos();
	void cachedExitPortalPos(long timestamp, BlockPos pos);
}
