package me.k1r4.plus.commands;

import me.k1r4.plus.K1R4Plus;
import org.bukkit.*;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class pvp_command implements CommandExecutor {
    private final K1R4Plus plugin;

    public pvp_command(K1R4Plus plugin) {
        this.plugin = plugin;
    }

    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
        if (!(sender instanceof Player player)) return false;
        if (args.length!=0)
            return false;
        double pvpArenaX = plugin.getConfig().getDouble("spawn_proc.pvp_arena.x");
        double pvpArenaY = plugin.getConfig().getDouble("spawn_proc.pvp_arena.y");
        double pvpArenaZ = plugin.getConfig().getDouble("spawn_proc.pvp_arena.z");
        World world = Bukkit.getWorld("world");
        player.teleport(new Location(world, pvpArenaX, pvpArenaY, pvpArenaZ));
        player.sendMessage(ChatColor.GOLD + "Welcome to the PvP Arena!");
        return true;
    }
}
