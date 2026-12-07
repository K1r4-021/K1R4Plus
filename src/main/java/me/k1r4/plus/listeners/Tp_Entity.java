package me.k1r4.plus.listeners;

import me.k1r4.plus.K1R4Plus;
import org.bukkit.*;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Horse;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;

import java.util.HashMap;
import java.util.Objects;
import java.util.UUID;

public class Tp_Entity implements Listener {
    private final NamespacedKey hornKey;
    private final K1R4Plus plugin;
    private final HashMap<UUID, Long> lastHornUse = new HashMap<>();

    public Tp_Entity(K1R4Plus plugin) {
        this.hornKey = new NamespacedKey(plugin, "store_horn");
        this.plugin = plugin;
    }

    @EventHandler
    public void onPlayerUse(PlayerInteractEvent event) {
        Action action = event.getAction();

        if (action != Action.RIGHT_CLICK_AIR && action != Action.RIGHT_CLICK_BLOCK)
            return;

        Player player = event.getPlayer();
        ItemStack item = event.getItem();

        if (item == null || item.getType() != Material.GOAT_HORN)
            return;

        if (item.hasItemMeta() && Objects.requireNonNull(item.getItemMeta()).getPersistentDataContainer().has(hornKey, PersistentDataType.STRING)) {
            InventoryCheck(player);
            if (!cooldownCheck(player))
                return;
            String itemName = item.getItemMeta().getDisplayName();
            String owner = plugin.getConfig().getString("horns." + itemName + ".owner");

            if (!player.getName().equals(owner))
            {
                player.sendMessage(ChatColor.RED + "You cannot use this horn, it is not yours.");
                player.getInventory().removeItem(item);
                return;
            }

            //checks completed main code starts now
            UUID entityUUID = UUID.fromString(Objects.requireNonNull(plugin.getConfig().getString("horns." + itemName + ".UUID")));
            Entity entity = null;
            for (World world : Bukkit.getWorlds()) {
                for (Entity entities : world.getEntities()) {
                    if (entities.getUniqueId().equals(entityUUID)) {
                        entity = entities;
                        break;
                    }
                }
                if (entity != null) break;
            }
            if (entity == null) {
                player.sendMessage(ChatColor.RED + "The entity you are trying to teleport does not exist.");
                return;
            }
            if( entity instanceof Horse horse) {
                if (horse.isLeashed()){
                    Location loc = horse.getLocation();
                    player.sendMessage(ChatColor.AQUA+"Your " + horse.getCustomName() + " is leashed at " + ChatColor.GOLD +
                            loc.getBlockX() + ", " + (loc.getBlockY()) + ", " + loc.getBlockZ() +
                            ChatColor.AQUA);
                    return;
                }
                entity.teleport(player.getLocation());
                player.sendMessage(ChatColor.GREEN + "Your " + horse.getCustomName() + " has been teleported to you.");
            }
            else{
                entity.teleport(player.getLocation());
            }
            event.setCancelled(true);
        }
    }

    private void InventoryCheck(Player player) {
        Inventory inventory = player.getInventory();
        int j=0;
        for (int i = 0; i < inventory.getSize(); i++) {
            ItemStack item = inventory.getItem(i);
            if (isHorn(item)) {
                j++;
                if(j>1) {
                    inventory.setItem(i, null); // remove item
                    player.sendMessage(ChatColor.RED + "You have too many horns in your inventory. Only one is allowed.");
                }
            }
        }
    }

    private boolean isHorn(ItemStack item) {
        if (item == null || !item.hasItemMeta())
            return false;
        ItemMeta meta = item.getItemMeta();
        assert meta != null;
        return meta.getPersistentDataContainer().has(hornKey, PersistentDataType.STRING);
    }

    private boolean cooldownCheck(Player player) {
        int minutes = 5; // cooldown time in minutes
        long now = System.currentTimeMillis();
        UUID uuid = player.getUniqueId();

        if (!lastHornUse.containsKey(uuid) || (now - lastHornUse.getOrDefault(uuid, 0L)) >= minutes * 60 * 1000) {
            lastHornUse.put(uuid, now);
            return true;
        }
        int secondsLeft = (int)((minutes * 60 * 1000) - (now - lastHornUse.get(uuid))) / 1000;
        int minutesLeft = secondsLeft / 60;
        player.sendMessage(ChatColor.RED + "You must wait " + minutesLeft  + " minutes and " + (secondsLeft)%60 + " second using the horn again.");
        return false;
    }
}
