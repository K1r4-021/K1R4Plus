package me.k1r4.plus.listeners;

import me.k1r4.plus.K1R4Plus;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;

import static org.bukkit.Bukkit.getServer;

public class Server_join_event implements Listener {
    private final K1R4Plus plugin;

    public Server_join_event(K1R4Plus plugin){
        this.plugin = plugin;
    }
    @EventHandler
    public void onPlayerJoin(PlayerJoinEvent event) {
        Player player = event.getPlayer();
        event.setJoinMessage(ChatColor.AQUA + "Server joined by " + ChatColor.RED + player.getDisplayName());
        if (player.hasPlayedBefore()) {
            player.sendTitle(
                    ChatColor.GOLD + "Welcome Back!",
                    ChatColor.AQUA + player.getDisplayName(),
                    10,   // fade in (ticks)
                    50,   // stay
                    20    // fade out
            );
        } else {
            player.sendTitle(
                    ChatColor.GOLD + "Welcome to!",
                    ChatColor.AQUA + getServer().getMotd(),
                    10,
                    50,
                    20
            );
        }
        for (int i = 2; i < 12; i++) {
            Bukkit.getScheduler().runTaskLater(plugin, () -> {
                float pitch = 0.8f + (float) (Math.random() * 0.8f);

                player.playSound(
                        player.getLocation(),
                        Sound.ENTITY_EXPERIENCE_ORB_PICKUP,
                        0.8f,
                        pitch
                );
            }, i * 2L); // every 2 ticks
        }
    }
}