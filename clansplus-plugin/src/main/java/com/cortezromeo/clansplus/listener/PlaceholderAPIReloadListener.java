package com.cortezromeo.clansplus.listener;

import com.cortezromeo.clansplus.ClansPlus;
import com.cortezromeo.clansplus.support.PlaceholderAPISupport;
import me.clip.placeholderapi.PlaceholderAPI;
import me.clip.placeholderapi.events.ExpansionRegisterEvent;
import me.clip.placeholderapi.events.ExpansionsLoadedEvent;
import org.bukkit.Bukkit;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;

public class PlaceholderAPIReloadListener implements Listener {

    public PlaceholderAPIReloadListener() {
        Bukkit.getPluginManager().registerEvents(this, ClansPlus.plugin);
    }

    @EventHandler(priority = EventPriority.MONITOR)
    public void onExpansionsLoaded(ExpansionsLoadedEvent event) {
        if (!PlaceholderAPI.isRegistered("clanplus")) {
            new PlaceholderAPISupport().register();
        }
    }

    @EventHandler(priority = EventPriority.MONITOR)
    public void onExpansionRegister(ExpansionRegisterEvent event) {
        if (!PlaceholderAPI.isRegistered("clanplus")) {
            new PlaceholderAPISupport().register();
        }
    }
}
