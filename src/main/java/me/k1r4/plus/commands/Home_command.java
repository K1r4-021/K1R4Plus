package me.k1r4.plus.commands;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Location;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import java.util.Objects;

public class Home_command implements CommandExecutor {
    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
        if (!(sender instanceof Player player)) {
            sender.sendMessage("Players only.");
            return true;
        }
        if( args.length != 0 )
            return false;
        Location Home= player.getRespawnLocation();
        if(Home==null)
            Home= Objects.requireNonNull(player.getWorld()).getSpawnLocation();
        player.teleport(Home);
        player.sendMessage(ChatColor.GREEN+"Teleported to Respawn Point");
        return true;
    }
}
