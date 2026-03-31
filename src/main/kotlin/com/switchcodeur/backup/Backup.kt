package com.switchcodeur.backup

import net.fabricmc.api.ModInitializer
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback
import net.minecraft.commands.Commands
import net.minecraft.network.chat.Component
import org.slf4j.LoggerFactory

object Backup : ModInitializer {
    private val logger = LoggerFactory.getLogger("backup")

	override fun onInitialize() {
		logger.info("Mod initialised")
		CommandRegistrationCallback.EVENT.register { dispatcher, _, _ ->
			dispatcher.register(
				Commands.literal("greet")
					.executes { ctx ->
						ctx.source.sendSuccess(
							{ Component.literal("Hello world!") },
							false
						)
						1
					}
			)
		}
	}
}
