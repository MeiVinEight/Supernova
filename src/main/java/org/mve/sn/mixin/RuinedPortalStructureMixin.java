package org.mve.sn.mixin;

import net.minecraft.world.level.NoiseColumn;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.structure.structures.RuinedPortalStructure;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(RuinedPortalStructure.class)
public class RuinedPortalStructureMixin
{
	@Redirect(
		method = "findSuitableY",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/world/level/NoiseColumn;getBlock(I)Lnet/minecraft/world/level/block/state/BlockState;",
			ordinal = 0
		)
	)
	private static BlockState findSuitableY$getBlock$0(NoiseColumn instance, int blockY)
	{
		if (instance == null)
			return Blocks.AIR.defaultBlockState();
		return instance.getBlock(blockY);
	}
}
