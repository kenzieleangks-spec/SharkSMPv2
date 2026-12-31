package com.sharkware.sharksmpv2.listeners;

import com.sharkware.sharksmpv2.SharkSMPv2;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.PlayerDeathEvent;

public class PlayerKillListener implements Listener {

    @EventHandler
    public void onPlayerKill(PlayerDeathEvent event) {
        if (event.getEntity().getKiller() != null) {
            SharkSMPv2.getInstance().getPlayerData().addKill(event.getEntity().getKiller());
            SharkSMPv2.getInstance().getPlayerData().addLevel(event.getEntity().getKiller(), 25);
        }
    }
}
