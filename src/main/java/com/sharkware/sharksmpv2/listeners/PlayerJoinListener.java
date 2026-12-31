package com.sharkware.sharksmpv2.listeners;

import com.sharkware.sharksmpv2.SharkSMPv2;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;

public class PlayerJoinListener implements Listener {

    @EventHandler
    public void onPlayerJoin(PlayerJoinEvent event) {
        event.getPlayer().sendMessage("§b🦈 §aWelcome to §bSharkSMPv2 §a!");
    }
}
