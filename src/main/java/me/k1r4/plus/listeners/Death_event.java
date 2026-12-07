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
        int levelsToLose = plugin.getConfig().getBoolean("death_xp_penalty.enabled", true)
                ? calculateDeathXpPenalty(player)
                : 0;
        plugin.getConfig().set(path + "xp_levels_lost", levelsToLose);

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
            int levelsToLose = plugin.getConfig().getInt(path + "xp_levels_lost", 0);

            plugin.getConfig().set(path + "experience", null);
            plugin.getConfig().set(path + "xp_levels_lost", null);
            plugin.saveConfig();

            new BukkitRunnable() {
                @Override
                public void run() {

                    // Restore total XP
                    player.setTotalExperience(0);

                    player.giveExp(totalXP);

                    int currentLevel = player.getLevel();
                    int levelsToApply = levelsToLose;
                    if (levelsToApply > currentLevel) {
                        levelsToApply = currentLevel - Math.min(7, currentLevel);
                    }

                    if (levelsToApply > 0) {
                        ExperienceUtil.removeLevels(player, levelsToApply);
                        player.sendMessage(ChatColor.GREEN + "You lost "
                                + levelsToApply + " XP level"
                                + (levelsToApply == 1 ? "" : "s") + " on death.");
                    }
                }
            }.runTaskLater(plugin, 1L);
        }
    }

    private int calculateDeathXpPenalty(Player player) {
        int maxLevels = Math.max(0, plugin.getConfig().getInt("death_xp_penalty.max_levels", 100));
        if (maxLevels == 0) {
            return 0;
        }

        double deathsPerUnit = positiveConfig("deaths_per_unit", 10.0);
        double daysPerUnit = positiveConfig("days_per_unit", 30.0);
        double deaths = player.getStatistic(org.bukkit.Statistic.DEATHS) / deathsPerUnit;
        double playtimeDays = player.getStatistic(org.bukkit.Statistic.PLAY_ONE_MINUTE)
                / 20.0 / 60.0 / 60.0 / 24.0;
        double days = playtimeDays / daysPerUnit;

        double levels = nonNegativeConfig("base", 1.0)
                + nonNegativeConfig("deaths_linear", 1.0) * deaths
                + nonNegativeConfig("days_linear", 1.0) * days
                + nonNegativeConfig("deaths_squared", 0.25) * deaths * deaths
                + nonNegativeConfig("days_squared", 0.25) * days * days
                + nonNegativeConfig("interaction", 0.25) * deaths * days;

        if (Double.isNaN(levels)) {
            plugin.getLogger().warning("Invalid death_xp_penalty polynomial; no XP levels will be removed.");
            return 0;
        }
        if (!Double.isFinite(levels) || levels >= maxLevels) {
            return maxLevels;
        }
        return Math.max(0, (int) Math.floor(levels));
    }

    private double positiveConfig(String key, double defaultValue) {
        double value = plugin.getConfig().getDouble("death_xp_penalty." + key, defaultValue);
        if (!Double.isFinite(value) || value <= 0.0) {
            plugin.getLogger().warning("death_xp_penalty." + key
                    + " must be greater than zero; using " + defaultValue + ".");
            return defaultValue;
        }
        return value;
    }

    private double nonNegativeConfig(String key, double defaultValue) {
        double value = plugin.getConfig().getDouble("death_xp_penalty." + key, defaultValue);
        if (!Double.isFinite(value) || value < 0.0) {
            plugin.getLogger().warning("death_xp_penalty." + key
                    + " must be zero or greater; using " + defaultValue + ".");
            return defaultValue;
        }
        return value;
    }
}