package me.k1r4.plus.utils;

import org.bukkit.entity.Player;

public class ExperienceUtil {

    public static void removeLevels(Player player, int levels) {
        if (levels <= 0) {
            return;
        }

        if (levels > player.getLevel()) {
            player.setExp(0);
            player.setLevel(0);
            player.setTotalExperience(0);
            return;
        }

        int targetLevel = player.getLevel() - levels;

        int xpToKeep = getTotalExperienceForLevel(targetLevel) + Math.round(player.getExp() * player.getExpToLevel());

        player.setExp(0);
        player.setLevel(0);
        player.setTotalExperience(0);

        player.giveExp(Math.max(0, xpToKeep));
    }

    public static int getTotalExperience(Player player) {
        return getTotalExperienceForLevel(player.getLevel())
                + Math.round(player.getExp() * player.getExpToLevel());
    }

    public static int getTotalExperienceForLevel(int level) {

        if (level <= 16) {
            return level * level + 6 * level;
        }

        if (level <= 31) {
            return (int) (2.5 * level * level - 40.5 * level + 360);
        }

        return (int) (4.5 * level * level - 162.5 * level + 2220);
    }
}