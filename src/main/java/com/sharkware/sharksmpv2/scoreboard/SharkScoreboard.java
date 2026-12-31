package com.sharkware.sharksmpv2.scoreboard;

import com.sharkware.sharksmpv2.SharkSMPv2;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.scoreboard.*;

import java.text.SimpleDateFormat;
import java.util.Date;

public class SharkScoreboard {

    private final SharkSMPv2 plugin;

    public SharkScoreboard(SharkSMPv2 plugin) {
        this.plugin = plugin;
        startScoreboardTask();
    }

    private void startScoreboardTask() {
        Bukkit.getScheduler().runTaskTimer(plugin, () -> {
            for (Player player : Bukkit.getOnlinePlayers()) {
                updateScoreboard(player);
            }
        }, 0, 20);
    }

    public void updateScoreboard(Player player) {
        ScoreboardManager manager = Bukkit.getScoreboardManager();
        Scoreboard board = manager.getNewScoreboard();

        Objective objective = board.registerNewObjective("sharksmp", "dummy", ChatColor.BLUE + "🦈 Shark SMP");
        objective.setDisplaySlot(DisplaySlot.SIDEBAR);

        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM | HH:mm");
        String dateTime = sdf.format(new Date());

        String playerRank = plugin.getPlayerData().getRank(player);
        int playerKills = plugin.getPlayerData().getKills(player);
        int playerDeaths = plugin.getPlayerData().getDeaths(player);
        int maxClaim = plugin.getPlayerData().getMaxClaim(player);

        Score line1 = objective.getScore("§7Date  |  Jam: §f" + dateTime);
        Score line2 = objective.getScore("§7Nama: §f" + player.getName());
        Score line3 = objective.getScore("§7Rank: §f" + playerRank);
        Score line4 = objective.getScore("§7Kill: §f" + playerKills);
        Score line5 = objective.getScore("§7Deaths: §f" + playerDeaths);
        Score line6 = objective.getScore("§7Max Claim: §f[" + maxClaim + "]");
        Score line7 = objective.getScore("§7IP: §fsharksmp.playwithbao.com");

        line1.setScore(7);
        line2.setScore(6);
        line3.setScore(5);
        line4.setScore(4);
        line5.setScore(3);
        line6.setScore(2);
        line7.setScore(1);

        player.setScoreboard(board);
    }
}
