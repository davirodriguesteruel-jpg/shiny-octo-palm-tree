package net.mcreator.seulobatos.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.Entity;
import net.minecraft.network.chat.Component;
import net.minecraft.commands.arguments.EntityArgument;
import net.minecraft.commands.CommandSourceStack;

import net.mcreator.seulobatos.entity.FranjinhaFinalEntity;

import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.arguments.DoubleArgumentType;

public class SetBossLivesProcedureProcedure {
	public static void execute(LevelAccessor world, CommandContext<CommandSourceStack> arguments) {
		if ((commandParameterEntity(arguments, "name")) instanceof FranjinhaFinalEntity) {
			if ((commandParameterEntity(arguments, "name")) instanceof FranjinhaFinalEntity _datEntSetI)
				_datEntSetI.getEntityData().set(FranjinhaFinalEntity.DATA_Lifes, (int) DoubleArgumentType.getDouble(arguments, "Lifes"));
			if (!world.isClientSide() && world.getServer() != null)
				world.getServer().getPlayerList().broadcastSystemMessage(Component.literal(("Sucessfully Changed amount of Lives of " + (commandParameterEntity(arguments, "name")).getDisplayName().getString())), false);
		} else {
			if (!world.isClientSide() && world.getServer() != null)
				world.getServer().getPlayerList().broadcastSystemMessage(Component.literal(("\u00A7c" + ((commandParameterEntity(arguments, "name")).getDisplayName().getString() + "" + " does not have \"Lifes\" parameter"))), false);
		}
	}

	private static Entity commandParameterEntity(CommandContext<CommandSourceStack> arguments, String parameter) {
		try {
			return EntityArgument.getEntity(arguments, parameter);
		} catch (CommandSyntaxException e) {
			e.printStackTrace();
			return null;
		}
	}
}