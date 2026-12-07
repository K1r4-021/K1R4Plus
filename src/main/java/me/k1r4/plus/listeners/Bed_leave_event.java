package me.k1r4.plus.listeners;

import org.bukkit.ChatColor;
import org.bukkit.Statistic;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerBedEnterEvent;
import org.bukkit.event.player.PlayerBedLeaveEvent;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class Bed_leave_event implements Listener {

    private final Map<UUID, Integer> ticksSinceRest = new HashMap<>();

    @EventHandler
    public void onPlayerBedEnter(PlayerBedEnterEvent event) {
        Player player = event.getPlayer();

        ticksSinceRest.put(
                player.getUniqueId(),
                player.getStatistic(Statistic.TIME_SINCE_REST)
        );
    }

    @EventHandler
    public void onBedLeave(PlayerBedLeaveEvent event) {

        Player player = event.getPlayer();
        long time = player.getWorld().getTime();

        if (time >= 13000 && time <= 23000 && player.getRespawnLocation() != null) {

            int ticks = ticksSinceRest.getOrDefault(player.getUniqueId(), 0);
            int penalty = ticks / 24000;

            player.sendMessage(ChatColor.RED +
                    "OHH so you haven't slept for " + penalty + " days!");
            player.sendMessage(ChatColor.GREEN +
                    "Fine !!! I will make it day for you :)");
            player.sendMessage(ChatColor.YELLOW +
                    "But it comes with a cost of " + penalty + " XP levels!");

            player.setLevel(Math.max(0, player.getLevel() - penalty));
            player.setExp(0);

            player.getWorld().setTime(0);
        }

        // Clean up memory
        ticksSinceRest.clear();
    }
}