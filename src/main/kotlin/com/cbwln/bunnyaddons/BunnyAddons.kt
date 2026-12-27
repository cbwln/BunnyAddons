package com.cbwln.bunnyaddons

import com.cbwln.bunnyaddons.command.MainCommand
import net.fabricmc.api.ClientModInitializer
import org.slf4j.LoggerFactory

object BunnyAddons : ClientModInitializer {
	const val MOD_ID: String = "bunnyaddons"

	private val LOGGER = LoggerFactory.getLogger(MOD_ID)

	override fun onInitializeClient() {
		MainCommand.register()
	}
}
