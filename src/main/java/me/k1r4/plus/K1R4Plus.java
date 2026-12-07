package me.k1r4.plus;

import me.k1r4.plus.commands.*;
import me.k1r4.plus.listeners.*;
import org.bukkit.event.HandlerList;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.Objects;

public final class K1R4Plus extends JavaPlugin {
    private static K1R4Plus instance;
    /**
     * K1R4Plus
     * Created by K1R4_021
     * Version 1.0.0
     * Date: 2023-10-01
     * This plugin is licensed under the GNU General Public License v3.0.
     * You can redistribute it and/or modify it under the terms of the GPLv3.
     */

    @Override
    public void onEnable() {
        instance = this;
        saveDefaultConfig();
        getConfig().options().copyDefaults(true);
        getConfig().options().parseComments(true);
        saveConfig();

        if (isFeatureEnabled("bed_leave")) {
            getServer().getPluginManager().registerEvents(new Bed_leave_event(), this);
        }
        if (isFeatureEnabled("server_join")) {
            getServer().getPluginManager().registerEvents(new Server_join_event(instance), this);
        }
        if (isFeatureEnabled("death")) {
            getServer().getPluginManager().registerEvents(new Death_event(), this);
        }
        if (isFeatureEnabled("server_leave")) {
            getServer().getPluginManager().registerEvents(new Server_leave_event(), this);
        }
        if (isFeatureEnabled("entity_transport")) {
            getServer().getPluginManager().registerEvents(new Tp_Entity(instance), this);
        }
        if (isFeatureEnabled("mount")) {
            getServer().getPluginManager().registerEvents(new Mount_event(), this);
        }
        if (isFeatureEnabled("command_listener")) {
            getServer().getPluginManager().registerEvents(new CommandListener(instance), this);
        }
        if (isFeatureEnabled("spawn_protection")) {
            getServer().getPluginManager().registerEvents(new Spawn_Protection_Event(instance), this);
        }
        if (isFeatureEnabled("pvp_arena") && getConfig().getBoolean("pvp_arena.enabled", true)) {
            getServer().getPluginManager().registerEvents(new pvp_arena_event(instance), this);
        }
        if (isCommandEnabled("return")) {
            Objects.requireNonNull(getCommand("return")).setExecutor(new Return_command());
        }
        if (isCommandEnabled("die")) {
            Objects.requireNonNull(getCommand("die")).setExecutor(new Die_command());
        }
        if (isCommandEnabled("home")) {
            Objects.requireNonNull(getCommand("home")).setExecutor(new Home_command());
        }
        if (isCommandEnabled("loc")) {
            Objects.requireNonNull(getCommand("loc")).setExecutor(new Locate_command());
        }
        if (isCommandEnabled("store")) {
            Objects.requireNonNull(getCommand("store")).setExecutor(new Store_command(instance));
        }
        if (isCommandEnabled("pvp")) {
            Objects.requireNonNull(getCommand("pvp")).setExecutor(new pvp_command(instance));
        }
    }

    private boolean isFeatureEnabled(String feature) {
        return getConfig().getBoolean("features." + feature, true);
    }

    private boolean isCommandEnabled(String command) {
        return getConfig().getBoolean("commands." + command, true);
    }
    public static K1R4Plus getInstance() {
        return instance;
    }

    @Override
    public void onDisable() {
        HandlerList.unregisterAll(this);
    }


}
