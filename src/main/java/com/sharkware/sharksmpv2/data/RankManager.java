package com.sharkware.sharksmpv2.data;

import com.sharkware.sharksmpv2.SharkSMPv2;
import org.bukkit.entity.Player;

public class RankManager {

    private final SharkSMPv2 plugin;

    public RankManager(SharkSMPv2 plugin) {
        this.plugin = plugin;
    }

    public String[] RANKS = {
            "NEWBIE", "BEGINNER", "ADVENTURER", "EXPLORER", "HUNTER",
            "COLLECTOR", "WORKER", "STUDENT", "PUPIL", "TRAINEE",
            "EMPLOYEE", "GUARDIAN", "CLIMBER", "DISCOVERER", "LEARNER",
            "EXPERT", "MASTER", "INSTRUCTOR", "TRAINER", "TEACHER",
            "MENTOR", "COMMANDER", "CAPTAIN", "GENERAL", "PRINCE",
            "HEIR", "NOBLE", "TITAN", "LEGEND", "MYTH",
            "GOD", "DEMI-GOD", "PROTECTOR", "EARTH GUARDIAN", "SKY GUARDIAN",
            "OCEAN GUARDIAN", "RULER", "GOVERNOR", "LEADER", "MAGNATE",
            "ARCHON", "NOBEL", "SULTAN", "YOUNG KING", "GREAT PRINCE",
            "MAHARAJA", "CAESAR", "EMPEROR", "KINGDOM", "King Of Server"
    };

    public int getLevelRequired(int rankIndex) {
        return (rankIndex + 1) * 100;
    }

    public String getRankName(int index) {
        if (index < 0 || index >= RANKS.length) return "NEWBIE";
        return RANKS[index];
    }

    public void checkRankUp(Player player) {
        int playerLevel = plugin.getPlayerData().getLevel(player);
        int currentRankIndex = getRankIndex(plugin.getPlayerData().getRank(player));

        if (playerLevel >= getLevelRequired(currentRankIndex + 1) && currentRankIndex < 49) {
            String newRank = getRankName(currentRankIndex + 1);
            plugin.getPlayerData().setRank(player, newRank);
            player.sendMessage("§a🎉 CONGRATULATIONS! You have ranked up to §b" + newRank + "§a!");
        }
    }

    public int getRankIndex(String rankName) {
        for (int i = 0; i < RANKS.length; i++) {
            if (RANKS[i].equals(rankName)) return i;
        }
        return 0;
    }
}
