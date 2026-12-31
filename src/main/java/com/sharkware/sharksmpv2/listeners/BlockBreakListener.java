package com.sharkware.sharksmpv2.listeners;

import com.sharkware.sharksmpv2.SharkSMPv2;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;

public class BlockBreakListener implements Listener {

    @EventHandler
    public void onBlockBreak(BlockBreakEvent event) {
        SharkSMPv2.getInstance().getPlayerData().addLevel(event.getPlayer(), 5);
    }
}
