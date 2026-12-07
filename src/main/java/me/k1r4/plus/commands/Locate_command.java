package me.k1r4.plus.commands;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import java.util.Objects;

public class Locate_command implements CommandExecutor {
    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
        Player player = (Player) sender;
        if (args.length != 1)
            return false;
        Player target_player=Bukkit.getPlayer(args[0]);
        if (target_player == null){
            sender.sendMessage("Player not found");
            return true;
        }
        Location loc = target_player.getLocation();
        World.Environment env = Objects.requireNonNull(loc.getWorld()).getEnvironment();
        String Dimension = switch (env) {
            case NORMAL -> "Overworld";
            case NETHER -> "Nether";
            case THE_END -> "End";
            default -> "Unknown";
        };

        player.sendMessage(ChatColor.AQUA + target_player.getName() + "is at " + ChatColor.GOLD +
                loc.getBlockX() + ", " + (loc.getBlockY()) + ", " + loc.getBlockZ() +
                ChatColor.AQUA + " in " + Dimension);
        return true;
    }
}
