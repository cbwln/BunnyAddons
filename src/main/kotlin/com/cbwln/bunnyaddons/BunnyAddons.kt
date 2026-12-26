package com.cbwln.bunnyaddons

import net.fabricmc.api.ClientModInitializer
import org.slf4j.LoggerFactory

object BunnyAddons : ClientModInitializer {
	const val MOD_ID: String = "bunnyaddons"

	val LOGGER = LoggerFactory.getLogger(MOD_ID)

	override fun onInitializeClient() {}
}
