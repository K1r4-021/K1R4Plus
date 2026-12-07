package me.k1r4.plus.listeners;

import org.bukkit.ChatColor;
import org.bukkit.entity.Horse;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityMountEvent;

public class Mount_event implements Listener {
    @EventHandler
    public void onMount(EntityMountEvent event) {
        if (event.getEntity() instanceof Player player) {
            if (event.getMount() instanceof Horse horse) {
                if( horse.getOwner() == null) {
                    return;
                }
                if (horse.getOwner().equals(player)) {
                    player.sendMessage( ChatColor.GREEN +  "You have mounted your own Horse");
                }
                else{
                    player.sendMessage(ChatColor.RED + "You cannot mount other's Horse");
                    event.setCancelled(true);
                }
            }
        }
    }
}
