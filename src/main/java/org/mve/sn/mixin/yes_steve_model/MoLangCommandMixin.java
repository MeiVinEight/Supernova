package org.mve.sn.mixin.yes_steve_model;

import com.elfmcys.yesstevemodel.command.subcommands.MoLangCommand;
import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import net.minecraft.commands.CommandSourceStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

import java.util.function.Predicate;

@Mixin(MoLangCommand.class)
public class MoLangCommandMixin
{
	@Redirect(
		method = "register",
		at = @At(
			value = "INVOKE",
			target = "Lcom/mojang/brigadier/builder/LiteralArgumentBuilder;requires(Ljava/util/function/Predicate;)Lcom/mojang/brigadier/builder/ArgumentBuilder;",
			ordinal = 0
		)
	)
	private static ArgumentBuilder<CommandSourceStack, LiteralArgumentBuilder<CommandSourceStack>> register$requires(LiteralArgumentBuilder<CommandSourceStack> instance, Predicate<CommandSourceStack> predicate)
	{
		return instance.requires(_ -> true);
	}
}
