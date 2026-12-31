package com.sharkware.sharksmpv2.tab;

import com.sharkware.sharksmpv2.SharkSMPv2;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;

public class TabPrefixManager {

    private final SharkSMPv2 plugin;

    public TabPrefixManager(SharkSMPv2 plugin) {
        this.plugin = plugin;
        startTabTask();
    }

    private void startTabTask() {
        new BukkitRunnable() {
            @Override
            public void run() {
                for (Player player : Bukkit.getOnlinePlayers()) {
                    updateTab(player);
                }
            }
        }.runTaskTimer(plugin, 0, 20);
    }

    public void updateTab(Player player) {
        String rank = plugin.getPlayerData().getRank(player);
        int ping = player.getPing();
        double tps = Bukkit.getServer().getTPS()[0];

        String prefix = ChatColor.GRAY + "[" + ChatColor.WHITE + rank + ChatColor.GRAY + "] " + ChatColor.RESET;
        player.setPlayerListName(prefix + player.getName() + "        " + ChatColor.GRAY + "(ping: " + ping + ")");

        String footer = ChatColor.AQUA + "TPS  : [" + String.format("%.1f", tps) + "]  " +
                        ChatColor.AQUA + "PING : [" + ping + "]  " +
                        ChatColor.AQUA + "RANK : [" + rank + "]";

        player.setPlayerListFooter(footer);
    }
}
