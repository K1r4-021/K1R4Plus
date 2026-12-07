package me.k1r4.plus.listeners;


import me.k1r4.plus.K1R4Plus;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerCommandPreprocessEvent;
import org.bukkit.event.player.PlayerGameModeChangeEvent;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;

public class CommandListener implements Listener {

    private final K1R4Plus plugin;

    /*
     * VANILLA MINECRAFT COMMANDS
     *
     * Commands from your plugins are NOT included here.
     */
    private static final Set<String> VANILLA_COMMANDS = new HashSet<>(Arrays.asList(

            "advancement",
            "attribute",
            "ban",
            "ban-ip",
            "banlist",
            "bossbar",
            "clear",
            "clone",
            "damage",
            "data",
            "datapack",
            "defaultgamemode",
            "deop",
            "difficulty",
            "effect",
            "enchant",
            "execute",
            "experience",
            "fill",
            "forceload",
            "function",
            "gamemode",
            "gamerule",
            "give",
            "help",
            "item",
            "jfr",
            "kick",
            "kill",
            "list",
            "locate",
            "loot",
            "me",
            "msg",
            "op",
            "pardon",
            "pardon-ip",
            "particle",
            "perf",
            "place",
            "playsound",
            "publish",
            "recipe",
            "reload",
            "return",
            "ride",
            "save-all",
            "save-off",
            "save-on",
            "say",
            "schedule",
            "scoreboard",
            "seed",
            "setblock",
            "setidletimeout",
            "setworldspawn",
            "spawnpoint",
            "spectate",
            "spreadplayers",
            "stop",
            "stopsound",
            "summon",
            "tag",
            "team",
            "teammsg",
            "teleport",
            "tell",
            "tellraw",
            "time",
            "title",
            "trigger",
            "version",
            "weather",
            "whitelist",
            "worldborder",
            "xp"

    ));

    public CommandListener(K1R4Plus plugin) {
        this.plugin = plugin;
    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onCommand(PlayerCommandPreprocessEvent event) {

        Player player = event.getPlayer();

        /*
         * Only OP commands.
         */
        if (!player.isOp()) {
            return;
        }

        String message = event.getMessage();

        if (message == null || message.length() <= 1) {
            return;
        }

        /*
         * Remove /
         */
        String commandLine = message.substring(1).trim();

        if (commandLine.isEmpty()) {
            return;
        }

        String[] args = commandLine.split("\\s+");

        String command = args[0]
                .toLowerCase(Locale.ROOT);

        /*
         * IMPORTANT:
         *
         * If the command isn't in our vanilla list,
         * assume it belongs to a plugin and ignore it.
         */
        if (!VANILLA_COMMANDS.contains(command)) {
            return;
        }

        String announcement =
                createAnnouncement(player, command, args);

        if (announcement == null) {
            return;
        }

        broadcast(announcement);
    }

    private String createAnnouncement(
            Player player,
            String command,
            String[] args
    ) {

        String name = player.getName();

        switch (command) {

            case "gamemode":
                return gamemode(name, args);

            case "teleport":
                return teleport(name, args);

            case "give":
                return give(name, args);

            case "kill":
                return kill(name, args);

            case "time":
                return time(name, args);

            case "weather":
                return weather(name, args);

            case "difficulty":
                return difficulty(name, args);

            case "gamerule":
                return gamerule(name, args);

            case "effect":
                return effect(name, args);

            case "clear":
                return clear(name, args);

            case "summon":
                return summon(name, args);

            case "setblock":
                return setblock(name, args);

            case "fill":
                return fill(name, args);

            case "clone":
                return clone(name, args);

            case "locate":
                return locate(name, args);

            case "enchant":
                return enchant(name, args);

            case "damage":
                return damage(name, args);

            case "kick":
                return kick(name, args);

            case "ban":
                return ban(name, args);

            case "pardon":
                return pardon(name, args);

            case "op":
                return op(name, args);

            case "deop":
                return deop(name, args);

            case "setworldspawn":
                return name + " set the world spawn.";

            case "spawnpoint":
                return name + " changed a player's spawn point.";

            case "whitelist":
                return name + " changed the server whitelist.";

            case "save-all":
                return name + " saved the world.";

            case "save-off":
                return name + " disabled automatic world saving.";

            case "save-on":
                return name + " enabled automatic world saving.";

            case "reload":
                return name + " reloaded the server.";

            case "stop":
                return name + " attempted to stop the server.";

            case "say":
                return name + " used the /say command.";

            case "title":
                return name + " changed a player's title.";

            case "particle":
                return name + " spawned particles.";

            case "playsound":
                return name + " played a sound.";

            case "experience":
            case "xp":
                return name + " modified player experience.";

            case "scoreboard":
                return name + " modified the scoreboard.";

            case "bossbar":
                return name + " modified a bossbar.";

            case "worldborder":
                return name + " modified the world border.";

            case "execute":
                return name + " used /execute.";

            case "data":
                return name + " modified entity/block data.";

            case "attribute":
                return name + " modified an entity attribute.";

            case "advancement":
                return name + " modified an advancement.";

            case "item":
                return name + " modified a player's item.";

            case "loot":
                return name + " generated loot.";

            case "recipe":
                return name + " modified a player's recipes.";

            case "schedule":
                return name + " scheduled a function.";

            case "function":
                return name + " executed a function.";

            case "tag":
                return name + " modified entity tags.";

            case "team":
                return name + " modified a team.";

            case "spectate":
                return name + " changed a player's spectating target.";

            case "spreadplayers":
                return name + " spread players/entities.";

            case "forceload":
                return name + " modified forced chunks.";

            case "datapack":
                return name + " modified datapacks.";

            case "setidletimeout":
                return name + " changed the player idle timeout.";

            default:
                /*
                 * Vanilla command that we haven't given
                 * a custom translation yet.
                 */
                return name
                        + " ran "
                        + ChatColor.GRAY
                        + "/" + String.join(" ", args);
        }
    }
    // --------------------------------------------------
    // GAMEMODE
    // --------------------------------------------------

    private String gamemode(String name, String[] args) {

        if (args.length < 2) {
            return fallback(name, args);
        }

        String mode = args[1].toLowerCase(Locale.ROOT);

        String readable;

        switch (mode) {

            case "survival":
            case "0":
            case "s":
                readable = "Survival";
                break;

            case "creative":
            case "1":
            case "c":
                readable = "Creative";
                break;

            case "adventure":
            case "2":
            case "a":
                readable = "Adventure";
                break;

            case "spectator":
            case "3":
            case "sp":
                readable = "Spectator";
                break;

            default:
                return fallback(name, args);
        }

        if (args.length >= 3) {

            return name
                    + " set "
                    + args[2]
                    + "'s gamemode to "
                    + readable
                    + ".";
        }

        return name
                + " set their gamemode to "
                + readable
                + ".";
    }

    // --------------------------------------------------
    // TELEPORT
    // --------------------------------------------------

    private String teleport(String name, String[] args) {

        if (args.length >= 3) {

            return name
                    + " teleported "
                    + args[1]
                    + " to "
                    + args[2]
                    + ".";
        }

        if (args.length >= 2) {

            return name
                    + " teleported to "
                    + args[1]
                    + ".";
        }

        return fallback(name, args);
    }

    // --------------------------------------------------
    // GIVE
    // --------------------------------------------------

    private String give(String name, String[] args) {

        if (args.length < 3) {
            return fallback(name, args);
        }

        String target = args[1];

        String item = args[2]
                .replace("minecraft:", "")
                .replace("_", " ");

        String amount = "1";

        if (args.length >= 4) {
            amount = args[3];
        }

        return name
                + " gave "
                + target
                + " "
                + amount
                + " "
                + item
                + ".";
    }

    // --------------------------------------------------
    // KILL
    // --------------------------------------------------

    private String kill(String name, String[] args) {

        if (args.length >= 2) {

            return name
                    + " killed "
                    + args[1]
                    + ".";
        }

        return name + " killed themselves.";
    }

    // --------------------------------------------------
    // TIME
    // --------------------------------------------------

    private String time(String name, String[] args) {

        if (args.length >= 3) {

            if (args[1].equalsIgnoreCase("set")) {

                return name
                        + " set the time to "
                        + args[2]
                        + ".";
            }

            if (args[1].equalsIgnoreCase("add")) {

                return name
                        + " added "
                        + args[2]
                        + " ticks to the time.";
            }
        }

        return fallback(name, args);
    }

    // --------------------------------------------------
    // WEATHER
    // --------------------------------------------------

    private String weather(String name, String[] args) {

        if (args.length < 2) {
            return fallback(name, args);
        }

        switch (args[1].toLowerCase(Locale.ROOT)) {

            case "clear":
                return name + " cleared the weather.";

            case "rain":
                return name + " changed the weather to rain.";

            case "thunder":
                return name + " started a thunderstorm.";

            default:
                return fallback(name, args);
        }
    }

    // --------------------------------------------------
    // DIFFICULTY
    // --------------------------------------------------

    private String difficulty(String name, String[] args) {

        if (args.length < 2) {
            return fallback(name, args);
        }

        return name
                + " changed the difficulty to "
                + args[1]
                + ".";
    }

    // --------------------------------------------------
    // GAMERULE
    // --------------------------------------------------

    private String gamerule(String name, String[] args) {

        if (args.length >= 3) {

            return name
                    + " changed gamerule "
                    + args[1]
                    + " to "
                    + args[2]
                    + ".";
        }

        if (args.length >= 2) {

            return name
                    + " checked gamerule "
                    + args[1]
                    + ".";
        }

        return fallback(name, args);
    }

    // --------------------------------------------------
    // EFFECT
    // --------------------------------------------------

    private String effect(String name, String[] args) {

        if (args.length >= 3) {

            String target = args[1];

            String effect = args[2]
                    .replace("minecraft:", "")
                    .replace("_", " ");

            return name
                    + " gave "
                    + target
                    + " the "
                    + effect
                    + " effect.";
        }

        return fallback(name, args);
    }

    // --------------------------------------------------
    // CLEAR
    // --------------------------------------------------

    private String clear(String name, String[] args) {

        if (args.length >= 2) {

            return name
                    + " cleared "
                    + args[1]
                    + "'s inventory.";
        }

        return name + " cleared their inventory.";
    }

    // --------------------------------------------------
    // SUMMON
    // --------------------------------------------------

    private String summon(String name, String[] args) {

        if (args.length >= 2) {

            String entity = args[1]
                    .replace("minecraft:", "")
                    .replace("_", " ");

            return name
                    + " summoned "
                    + entity
                    + ".";
        }

        return fallback(name, args);
    }

    // --------------------------------------------------
    // SETBLOCK
    // --------------------------------------------------

    private String setblock(String name, String[] args) {

        if (args.length >= 4) {

            return name
                    + " placed "
                    + args[3]
                    + " using /setblock.";
        }

        return fallback(name, args);
    }

    // --------------------------------------------------
    // FILL
    // --------------------------------------------------

    private String fill(String name, String[] args) {

        if (args.length >= 8) {

            return name
                    + " used /fill to modify an area with "
                    + args[7]
                    + ".";
        }

        return fallback(name, args);
    }

    // --------------------------------------------------
    // CLONE
    // --------------------------------------------------

    private String clone(String name, String[] args) {

        return name + " cloned a region.";
    }

    // --------------------------------------------------
    // LOCATE
    // --------------------------------------------------

    private String locate(String name, String[] args) {

        if (args.length >= 3) {

            return name
                    + " searched for "
                    + args[2]
                    + ".";
        }

        if (args.length >= 2) {

            return name
                    + " searched for "
                    + args[1]
                    + ".";
        }

        return fallback(name, args);
    }

    // --------------------------------------------------
    // ENCHANT
    // --------------------------------------------------

    private String enchant(String name, String[] args) {

        if (args.length >= 3) {

            return name
                    + " enchanted "
                    + args[1]
                    + " with "
                    + args[2]
                    + ".";
        }

        return fallback(name, args);
    }

    // --------------------------------------------------
    // DAMAGE
    // --------------------------------------------------

    private String damage(String name, String[] args) {

        if (args.length >= 3) {

            return name
                    + " damaged "
                    + args[1]
                    + " for "
                    + args[2]
                    + " damage.";
        }

        return fallback(name, args);
    }

    // --------------------------------------------------
    // KICK
    // --------------------------------------------------

    private String kick(String name, String[] args) {

        if (args.length >= 2) {

            return name
                    + " kicked "
                    + args[1]
                    + ".";
        }

        return fallback(name, args);
    }

    // --------------------------------------------------
    // BAN
    // --------------------------------------------------

    private String ban(String name, String[] args) {

        if (args.length >= 2) {

            return name
                    + " banned "
                    + args[1]
                    + ".";
        }

        return fallback(name, args);
    }

    // --------------------------------------------------
    // PARDON
    // --------------------------------------------------

    private String pardon(String name, String[] args) {

        if (args.length >= 2) {

            return name
                    + " unbanned "
                    + args[1]
                    + ".";
        }

        return fallback(name, args);
    }

    // --------------------------------------------------
    // OP
    // --------------------------------------------------

    private String op(String name, String[] args) {

        if (args.length >= 2) {

            return name
                    + " made "
                    + args[1]
                    + " an operator.";
        }

        return fallback(name, args);
    }

    // --------------------------------------------------
    // DEOP
    // --------------------------------------------------

    private String deop(String name, String[] args) {

        if (args.length >= 2) {

            return name
                    + " removed operator status from "
                    + args[1]
                    + ".";
        }

        return fallback(name, args);
    }

    // --------------------------------------------------
    // FALLBACK
    // --------------------------------------------------

    private String fallback(String name, String[] args) {

        return name
                + " ran "
                + ChatColor.GRAY
                + "/"
                + String.join(" ", args);
    }

    // --------------------------------------------------
    // BROADCAST
    // --------------------------------------------------

    private void broadcast(String message) {

        String prefix =
                ChatColor.DARK_GRAY
                        + "["
                        + ChatColor.RED
                        + "ADMIN"
                        + ChatColor.DARK_GRAY
                        + "] "
                        + ChatColor.RESET;

        Bukkit.broadcastMessage(prefix + message);
    }
    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onGameModeChange(PlayerGameModeChangeEvent event) {

        Player player = event.getPlayer();

        // Only announce OPs
        if (!player.isOp()) {
            return;
        }

        broadcast(player.getName() + " changed gamemode to " + event.getNewGameMode().name().toLowerCase(Locale.ROOT) + ".");
    }
}