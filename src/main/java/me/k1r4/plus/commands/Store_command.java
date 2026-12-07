package me.k1r4.plus.commands;

import me.k1r4.plus.K1R4Plus;
import org.bukkit.*;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;

import java.util.ArrayList;
import java.util.List;

public class Store_command implements CommandExecutor {
    private final NamespacedKey hornKey;
    private final K1R4Plus plugin;

    public Store_command(K1R4Plus plugin) {
        this.hornKey = new NamespacedKey(plugin, "store_horn");
        this.plugin = plugin;
    }


    @Override
    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
        if (!(sender instanceof Player player)) return false;
        if (args.length != 2) {
            sender.sendMessage("Usage: /store <entity_id> <entity_name>");
            return false;
        }

        if (player.getInventory().firstEmpty() == -1) {
            player.sendMessage(ChatColor.RED + "You need an empty inventory slot to store the horn.");
            return true;
        }
        removeOldHorns(player);
        EntityType Type;
        try {
            Type = EntityType.valueOf(args[0].toUpperCase());
        } catch (IllegalArgumentException e) {
            player.sendMessage("Invalid entity type.");
            return true;
        }
        if (!Type.isSpawnable() || !Type.isAlive()) {
            player.sendMessage(ChatColor.RED + "You can't store that type of entity.");
            return true;
        }
        if (Type == EntityType.PLAYER) {
            player.sendMessage(ChatColor.RED + "You can't store a player entity.");
            return true;
        }
        String entityName = args[1];
        String entityId = Type.name();
        Entity entity = getEntityData(entityId,entityName);
        if (entity != null) {
            plugin.getConfig().set("horns." + entityName  + ".UUID",entity.getUniqueId().toString());
        } else {
            player.sendMessage(ChatColor.RED + "No entity of type '" + Type + "' with name '" + entityName + "' found.");
        }

        ItemStack item = new ItemStack(Material.GOAT_HORN);
        ItemMeta itemMeta = item.getItemMeta();
        itemMeta.setDisplayName(entityName);

        // Tag the horn

        itemMeta.getPersistentDataContainer().set(hornKey, PersistentDataType.STRING, player.getUniqueId().toString());
        List<String> lore = new ArrayList<>();
        lore.add("You can call your ");
        lore.add(entityId + " : " + entityName);
        lore.add("with this horn");
        itemMeta.setLore(lore);
        item.setItemMeta(itemMeta);
        player.getInventory().addItem(item);
        player.sendMessage("You have been given the " + ChatColor.BOLD + "horn");
        if (plugin.getConfig().get("horns." + entityName + ".type") != null) {
            player.sendMessage(ChatColor.RED + "You already had a horn. It has been updated.");
        }
        plugin.getConfig().set("horns." + entityName + ".owner", player.getName());
        plugin.getConfig().set("horns." + entityName + ".type", entityId );
        plugin.saveConfig();

        return true;
    }


    private void removeOldHorns(Player player) {
        removeFromInventory(player.getInventory());
        removeFromInventory(player.getEnderChest());
    }

    private void removeFromInventory(Inventory inventory) {
        for (int i = 0; i < inventory.getSize(); i++) {
            ItemStack item = inventory.getItem(i);
            if (isHorn(item)) {
                inventory.setItem(i, null); // remove item
            }
        }
    }

    private boolean isHorn(ItemStack item) {
        if (item == null || !item.hasItemMeta()) return false;
        ItemMeta meta = item.getItemMeta();
        return meta.getPersistentDataContainer().has(hornKey, PersistentDataType.STRING);
    }

    public Entity getEntityData( String typeInput, String nameInput) {
        EntityType type;
        type = EntityType.valueOf(typeInput.toUpperCase());

        Entity data = null;
        for (World world : Bukkit.getWorlds()) {
            for (Entity entity : world.getEntities()) {
                if (entity.getType() == type && nameInput.equalsIgnoreCase(entity.getCustomName())) {
                    data = entity;
                    break;
                }
            }
            if (data != null) break;
        }
        return  data;


    }
}
