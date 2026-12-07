package me.k1r4.plus.commands;

import me.k1r4.plus.K1R4Plus;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Location;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class Return_command implements CommandExecutor {
    private final K1R4Plus Plugin = K1R4Plus.getInstance();

    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
        Player senderPlayer = (Player) sender;

        if (args.length == 0) {
            String path = "Death." + senderPlayer.getUniqueId() + "." + "last_death_location";
            Location lastDeath = Plugin.getConfig().getLocation(path);
            Plugin.getConfig().set(path, null);
            if (lastDeath != null) {
                senderPlayer.teleport(lastDeath);
                senderPlayer.sendMessage(ChatColor.GREEN + "Teleported to your last death location.");
            } else {
                senderPlayer.sendMessage(ChatColor.RED + "No last death location found.");
            }
            return true;
        }
        if (args.length != 1)
            return false;
        Player target = Bukkit.getPlayer(args[0]);
        if (senderPlayer.equals(target)){
            String path = "Death." + target.getUniqueId() + "."+ "last_death_location";
            Location lastDeath = Plugin.getConfig().getLocation(path);
            Plugin.getConfig().set(path, null);
            if (lastDeath != null) {
                senderPlayer.teleport(lastDeath);
                senderPlayer.sendMessage(ChatColor.GREEN + "Teleported to your last death location.");
            } else {
                senderPlayer.sendMessage(ChatColor.RED + "No last death location found.");
            }
            return true;
        }
        if (!senderPlayer.isOp()) {
            senderPlayer.sendMessage(ChatColor.RED + "You do not have permission to teleport others.");
            return true;
        }
        if (target == null || !target.isOnline()) {
            senderPlayer.sendMessage(ChatColor.RED + "That player is not online.");
            return true;
        }
        String path = "Death." + target.getUniqueId() + "."+ "last_death_location";
        Location targetDeath = Plugin.getConfig().getLocation(path);
        Plugin.getConfig().set(path, null);
        if (targetDeath != null) {
            target.teleport(targetDeath);
            senderPlayer.sendMessage(ChatColor.GREEN + "Teleported " + target.getName() + " to their last death location.");
        } else {
            senderPlayer.sendMessage(ChatColor.RED + "No last death location found for that player.");
        }
        return true;
    }
}
