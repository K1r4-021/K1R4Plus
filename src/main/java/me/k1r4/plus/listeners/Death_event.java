package me.k1r4.plus.listeners;

import me.k1r4.plus.utils.ExperienceUtil;
import me.k1r4.plus.K1R4Plus;
import org.bukkit.ChatColor;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.event.player.PlayerRespawnEvent;
import org.bukkit.scheduler.BukkitRunnable;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;

public class Death_event implements Listener {

    private final K1R4Plus plugin = K1R4Plus.getInstance();

    private static int LEVEL_DECREASE;

    private final Set<UUID> deadPlayers = new HashSet<>();

    @EventHandler
    public void onDeath(PlayerDeathEvent event) {

        event.setKeepInventory(false);

        Player player = event.getEntity();

        deadPlayers.add(player.getUniqueId());

        Location loc = player.getLocation();

        World.Environment env = Objects.requireNonNull(loc.getWorld()).getEnvironment();

        String dimension = switch (env) {
            case NORMAL -> "Overworld";
            case NETHER -> "Nether";
            case THE_END -> "End";
            default -> "Unknown";
        };

        String path = "Death." + player.getUniqueId() + ".";

        plugin.getConfig().set(path + "last_death_location", loc);

        // Save TOTAL XP instead of just the level
        plugin.getConfig().set(path + "experience", player.getTotalExperience());

        plugin.saveConfig();

        event.setDroppedExp(0);

        player.sendMessage(
                ChatColor.AQUA + "You died at "
                        + ChatColor.GOLD
                        + loc.getBlockX() + ", "
                        + (loc.getBlockY() + 1) + ", "
                        + loc.getBlockZ()
                        + ChatColor.AQUA
                        + " in "
                        + dimension
        );
    }

    @EventHandler
    public void onRespawn(PlayerRespawnEvent event) {

        Player player = event.getPlayer();

        // Ignore End portal respawns
        if (!deadPlayers.remove(player.getUniqueId())) {
            return;
        }
        else{

            String path = "Death." + player.getUniqueId() + ".";

            int totalXP = plugin.getConfig().getInt(path + "experience", 0);

            plugin.getConfig().set(path + "experience", null);
            plugin.saveConfig();
            LEVEL_DECREASE = 1;

            new BukkitRunnable() {
                @Override
                public void run() {

                    // Restore total XP
                    player.setTotalExperience(0);

                    player.giveExp(totalXP);

                    // Remove one level while preserving the XP bar
                    ExperienceUtil.removeLevels(player, LEVEL_DECREASE);

                    player.sendMessage(
                            ChatColor.GREEN +
                                    "Feeling a pity on you, I decided to reduce only "
                                    + LEVEL_DECREASE +
                                    " XP level."
                    );
                }
            }.runTaskLater(plugin, 1L);
        }
    }
}