package me.k1r4.plus.listeners;

import me.k1r4.plus.K1R4Plus;
import org.bukkit.entity.Player;
import org.bukkit.entity.Projectile;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.event.player.PlayerItemConsumeEvent;
import org.bukkit.event.player.PlayerItemDamageEvent;

import java.util.Objects;


public class pvp_arena_event implements Listener {
    private final K1R4Plus plugin;

    public pvp_arena_event(K1R4Plus plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onPlayerPvP(EntityDamageByEntityEvent event) {
        if (event.getEntity() instanceof Player victim){
            if(event.getDamager() instanceof Player attacker) {
                if (attacker.equals(victim))
                    return;
                boolean attackerInArena = checkPvPArenaDistance(attacker);
                boolean victimInArena = checkPvPArenaDistance(victim);
                if (!(attackerInArena && victimInArena)) {
                    event.setCancelled(true);
                }
            }
            else if(event.getDamager() instanceof Projectile projectile && projectile.getShooter() instanceof Player attacker) {
                if (attacker.equals(victim))
                    return;
                boolean attackerInArena = checkPvPArenaDistance(attacker);
                boolean victimInArena = checkPvPArenaDistance(victim);
                if (!(attackerInArena && victimInArena)) {
                    event.setCancelled(true);
                }
            }
        }
    }
    @EventHandler
    public void onitemdamage(PlayerItemDamageEvent event) {
        if(checkPvPArenaDistance(event.getPlayer())){
            event.setCancelled(true);
        }
    }
    @EventHandler
    public void onPVPItem(PlayerItemConsumeEvent event) {
        if(checkPvPArenaDistance(event.getPlayer())){
            event.setCancelled(true);
        }
    }

    @EventHandler
    public void ondeathPvP(PlayerDeathEvent event) {
        Player victim = event.getEntity();
        if (checkPvPArenaDistance(victim)) {
            event.setKeepInventory(true);
            event.getDrops().clear();
            Objects.requireNonNull(victim.getKiller()).setHealth(20.0);
            victim.getKiller().setFoodLevel(20);
            victim.getKiller().setSaturation(20);
        }
        else
            event.setKeepInventory(false);
    }

    private boolean checkPvPArenaDistance(Player player) {
        double pvp_arenaX = plugin.getConfig().getDouble("pvp_arena.spawn.x");
        double pvp_arenaY = plugin.getConfig().getDouble("pvp_arena.spawn.y");
        double pvp_arenaZ = plugin.getConfig().getDouble("pvp_arena.spawn.z");
        double radius = plugin.getConfig().getDouble("pvp_arena.radius");
        double player_dx = player.getLocation().getX() - pvp_arenaX;
        double player_dz = player.getLocation().getZ() - pvp_arenaZ;
        double player_distance = player_dx * player_dx + player_dz * player_dz;
        return ((player_distance <= radius * radius) && ((player.getLocation().getY() >= pvp_arenaY - radius / 2) && (player.getLocation().getY() <= pvp_arenaY + radius / 2)))&&(Objects.requireNonNull(player.getWorld()).getName().equals(plugin.getConfig().getString("pvp_arena.world")));
    }
}
