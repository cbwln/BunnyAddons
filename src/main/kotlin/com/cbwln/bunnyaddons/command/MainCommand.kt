package com.cbwln.bunnyaddons.command

import com.cbwln.bunnyaddons.module.ModuleManager
import com.mojang.brigadier.arguments.StringArgumentType
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback
import net.fabricmc.fabric.api.client.command.v2.ClientCommands
import net.minecraft.commands.SharedSuggestionProvider
import net.minecraft.network.chat.Component

object MainCommand {
    fun register() {
        ClientCommandRegistrationCallback.EVENT.register { dispatcher, _ ->
            val main = dispatcher.register(
                ClientCommands.literal("bunnyaddons").then(
                    ClientCommands.literal("toggle").then(
                        ClientCommands.argument("module", StringArgumentType.greedyString())
                            .suggests { _, builder ->
                                SharedSuggestionProvider.suggest(ModuleManager.modules.map { it.name }, builder)
                            }
                            .executes { context ->
                                val name = StringArgumentType.getString(context, "module")
                                val module = ModuleManager.modules.find { it.name.equals(name, ignoreCase = true) }

                                if (module == null) {
                                    context.source.sendError(Component.literal("Module not found"))
                                    return@executes 0
                                }

                                module.toggle()
                                val state = if (module.enabled) "enabled" else "disabled"
                                context.source.sendFeedback(Component.literal("${module.name} has been $state"))
                                1
                            }
                    )
                )
            )

            dispatcher.register(ClientCommands.literal("bunny").redirect(main))
            dispatcher.register(ClientCommands.literal("ba").redirect(main))
        }
    }
}
