package com.greymerk.roguelike.commands;

import com.greymerk.roguelike.Roguelike;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;

import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.commands.CommandPermissionLevels;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;

public class RoguelikeCommand {
	
	public static CommandRegistrationCallback getListener() {
		return (dispatcher, _, _) -> dispatcher.register(getCommand());
	}
	
	public static LiteralArgumentBuilder<CommandSourceStack> getCommand(){
		return Commands.literal(Roguelike.MODID)
			.requires(Commands.hasPermission(CommandPermissionLevels.LEVEL_ADMINS))
			.then(RoguelikeCommandDungeon.getDungeon())
			.then(RoguelikeCommandConfig.getConfig());
	}


	
	
}
