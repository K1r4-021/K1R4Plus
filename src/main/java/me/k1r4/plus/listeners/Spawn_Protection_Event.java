package me.k1r4.plus.listeners;

import me.k1r4.plus.K1R4Plus;
import org.bukkit.Location;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.block.BlockPlaceEvent;

import java.util.Objects;


public class Spawn_Protection_Event implements Listener {
    private final K1R4Plus plugin;

    public Spawn_Protection_Event(K1R4Plus plugin) {
        this.plugin = plugin;
    }


    @EventHandler
    public void Block_place(BlockPlaceEvent e) {
        Player player = e.getPlayer();
        if(isInSpawnProtectionArea(e.getBlock()) && !player.isOp()) {
            e.setCancelled(true);
        }
    }

    @EventHandler
    public void onPlayerInteract(BlockBreakEvent event) {
        Player player = event.getPlayer();
        Block block = event.getBlock();
        if (isInSpawnProtectionArea(block) && !player.isOp()) {
            event.setCancelled(true);
        }
    }

    private boolean isInSpawnProtectionArea(Block block) {
        double spawn_procX = plugin.getConfig().getDouble("spawn_proc.pvp_arena.x");
        double spawn_procY = plugin.getConfig().getDouble("spawn_proc.pvp_arena.y");
        double spawn_procZ = plugin.getConfig().getDouble("spawn_proc.pvp_arena.z");
        double radius = plugin.getConfig().getDouble("spawn_proc.pvp_arena.radius");

        Location loc = block.getLocation();
        double dx = loc.getX() - spawn_procX;
        double dz = loc.getZ() - spawn_procZ;
        double distance = dx * dx + dz * dz;
        return (((distance <= radius * radius) && (loc.getY() >= spawn_procY - radius/2)) && (loc.getY() <= spawn_procY + radius/2))&&(Objects.requireNonNull(loc.getWorld()).getName().equals("world"));
    }
}
