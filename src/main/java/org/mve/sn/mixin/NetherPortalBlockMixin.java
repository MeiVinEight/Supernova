package org.mve.sn.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.block.NetherPortalBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.border.WorldBorder;
import net.minecraft.world.level.portal.PortalForcer;
import org.mve.sn.world.level.block.state.SupernovaBlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

import java.util.Optional;

@Mixin(NetherPortalBlock.class)
public class NetherPortalBlockMixin
{
	@Redirect(
		method = "getExitPortal",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/world/level/portal/PortalForcer;findClosestPortalPosition(Lnet/minecraft/core/BlockPos;ZLnet/minecraft/world/level/border/WorldBorder;)Ljava/util/Optional;",
			ordinal = 0
		)
	)
	private static Optional<BlockPos> getExitPortal$findClosestPortalPosition(
		PortalForcer instance,
		BlockPos approximateExitPos,
		boolean toNether,
		WorldBorder worldBorder,
		@Local(ordinal = 0, argsOnly = true) ServerLevel newLevel,
		@Local(ordinal = 0, argsOnly = true) Entity entity
	)
	{
		if (entity == null)
			return instance.findClosestPortalPosition(approximateExitPos, toNether, worldBorder);
		if (entity.level().isClientSide())
			return instance.findClosestPortalPosition(approximateExitPos, toNether, worldBorder);
		ServerLevel level = (ServerLevel) entity.level();
		BlockState state0 = newLevel.getBlockState(approximateExitPos);
		SupernovaBlockState sstate = (SupernovaBlockState) state0;
		long ticking = level.getGameTime();
		if (sstate.supernova$timestamp() != ticking)
		{
			Optional<BlockPos> optPos = instance.findClosestPortalPosition(approximateExitPos, toNether, worldBorder);
			BlockPos pos = optPos.orElse(null);
			sstate.cachedExitPortalPos(ticking, pos);
		}
		BlockPos pos = sstate.cachedExitPortalPos();
		if (pos == null)
			return Optional.empty();
		if (newLevel.getBlockState(pos).isAir())
			pos = instance.findClosestPortalPosition(approximateExitPos, toNether, worldBorder).orElse(null);
		sstate.cachedExitPortalPos(ticking, pos);
		return pos == null ? Optional.empty() : Optional.of(pos);
	}
}
