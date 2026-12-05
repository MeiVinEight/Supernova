package org.mve.sn.mixin.yes_steve_model;

import com.elfmcys.yesstevemodel.command.subcommands.ModelCommand;
import com.elfmcys.yesstevemodel.util.YSMMessageFormatter;
import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

import java.util.function.Predicate;

@Mixin(ModelCommand.class)
public class ModelCommandMixin
{
	@Redirect(
		method = "register",
		at = @At(
			value = "INVOKE",
			target = "Lcom/mojang/brigadier/builder/LiteralArgumentBuilder;requires(Ljava/util/function/Predicate;)Lcom/mojang/brigadier/builder/ArgumentBuilder;",
			ordinal = 0
		)
	)
	private static ArgumentBuilder<CommandSourceStack, LiteralArgumentBuilder<CommandSourceStack>> register$requires(
		LiteralArgumentBuilder<CommandSourceStack> instance,
		Predicate<CommandSourceStack> predicate
	)
	{
		return instance.requires(s -> true);
	}

	@Redirect(
		method = "register",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/commands/Commands;literal(Ljava/lang/String;)Lcom/mojang/brigadier/builder/LiteralArgumentBuilder;",
			ordinal = 1
		)
	)
	private static LiteralArgumentBuilder<CommandSourceStack> register$literal(String literal)
	{
		return Commands.literal(literal)
			.requires(s -> YSMMessageFormatter.hasCommandPermission(s, 4));
	}
}
