package me.k1r4.plus.commands;

import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class Die_command implements CommandExecutor {
    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
        Player senderPlayer = (Player) sender;
        if(args.length != 0)
            return false;
        if(sender instanceof Player player) {
            player.setHealth(0);
            player.sendMessage(ChatColor.DARK_PURPLE + "You wished to die for the betterment of the server\n"+ChatColor.GOLD+"What a fool 😂");
        }
        return true;
    }
}
