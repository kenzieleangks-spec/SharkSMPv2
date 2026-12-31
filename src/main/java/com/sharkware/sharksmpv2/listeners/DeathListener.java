package com.sharkware.sharksmpv2.listeners;

import com.sharkware.sharksmpv2.SharkSMPv2;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.PlayerDeathEvent;

public class DeathListener implements Listener {

    @EventHandler
    public void onPlayerDeath(PlayerDeathEvent event) {
        SharkSMPv2.getInstance().getPlayerData().addDeath(event.getEntity());
    }
}
