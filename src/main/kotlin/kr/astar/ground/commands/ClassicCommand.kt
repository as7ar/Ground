package kr.astar.ground.commands

import org.bukkit.Bukkit
import org.bukkit.command.CommandMap
import org.bukkit.command.CommandSender
import org.bukkit.command.defaults.BukkitCommand

abstract class ClassicCommand(
    name: String,
    aliases: List<String>,
    description: String,
    permission: String
) : BukkitCommand(name) {
    init {
        this.aliases = aliases
        this.setDescription(description)
        this.permission=permission
    }

    final override fun execute(sender: CommandSender, label: String, args: Array<out String>): Boolean {
        return execute(sender, args)
    }
    abstract fun execute(sender: CommandSender, args: Array<out String>): Boolean

    final override fun tabComplete(sender: CommandSender, alias: String, args: Array<out String>): List<String?> {
        return tabComplete(sender, args)
    }
    abstract fun tabComplete(sender: CommandSender, args: Array<out String>): List<String?>

    fun register() {
        try {
            val server = Bukkit.getServer()
            val field = server.javaClass.getDeclaredField("commandMap")
            field.isAccessible = true
            val commandMap = field.get(server) as CommandMap
            commandMap.register(name, this)
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }
}