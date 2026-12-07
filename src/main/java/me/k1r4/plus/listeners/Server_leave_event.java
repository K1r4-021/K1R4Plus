package me.k1r4.plus.listeners;

import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerQuitEvent;

public class Server_leave_event implements Listener {
    @EventHandler
    public void onServerLeave(PlayerQuitEvent event) {
        Player player = event.getPlayer();
        event.setQuitMessage(ChatColor.RED +player.getName() + ChatColor.GREEN + " has left the server");
    }
}
