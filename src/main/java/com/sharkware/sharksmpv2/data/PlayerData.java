package com.sharkware.sharksmpv2.data;

import com.sharkware.sharksmpv2.SharkSMPv2;
import org.bukkit.Location;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;

import java.io.File;
import java.io.IOException;
import java.util.UUID;

public class PlayerData {

    private final SharkSMPv2 plugin;
    private final File dataFolder;

    public PlayerData(SharkSMPv2 plugin) {
        this.plugin = plugin;
        this.dataFolder = new File(plugin.getDataFolder(), "playerdata");
        if (!dataFolder.exists()) dataFolder.mkdirs();
    }

    private File getPlayerFile(UUID uuid) {
        return new File(dataFolder, uuid + ".yml");
    }

    private FileConfiguration getPlayerConfig(UUID uuid) {
        File file = getPlayerFile(uuid);
        if (!file.exists()) {
            try {
                file.createNewFile();
            } catch (IOException e) {
                plugin.getLogger().severe("Failed to create player file!");
            }
        }
        return YamlConfiguration.loadConfiguration(file);
    }

    public void savePlayer(Player player) {
        try {
            getPlayerConfig(player.getUniqueId()).save(getPlayerFile(player.getUniqueId()));
        } catch (IOException e) {
            plugin.getLogger().severe("Failed to save player data!");
        }
    }

    public void saveAll() {
        // Save all online players on disable
        for (Player player : plugin.getServer().getOnlinePlayers()) {
            savePlayer(player);
        }
    }

    // ========== RANK & LEVEL ==========
    public String getRank(Player player) {
        return getPlayerConfig(player.getUniqueId()).getString("rank", "NEWBIE");
    }

    public void setRank(Player player, String rank) {
        getPlayerConfig(player.getUniqueId()).set("rank", rank);
        savePlayer(player);
    }

    public int getLevel(Player player) {
        return getPlayerConfig(player.getUniqueId()).getInt("level", 1);
    }

    public void addLevel(Player player, int amount) {
        getPlayerConfig(player.getUniqueId()).set("level", getLevel(player) + amount);
        savePlayer(player);
        plugin.getRankManager().checkRankUp(player);
    }

    // ========== KILL & DEATHS ==========
    public int getKills(Player player) {
        return getPlayerConfig(player.getUniqueId()).getInt("kills", 0);
    }

    public void addKill(Player player) {
        getPlayerConfig(player.getUniqueId()).set("kills", getKills(player) + 1);
        savePlayer(player);
    }

    public int getDeaths(Player player) {
        return getPlayerConfig(player.getUniqueId()).getInt("deaths", 0);
    }

    public void addDeath(Player player) {
        getPlayerConfig(player.getUniqueId()).set("deaths", getDeaths(player) + 1);
        setDeathLocation(player, player.getLocation());
        savePlayer(player);
    }

    // ========== DEATH LOCATION (BACK) ==========
    public Location getDeathLocation(Player player) {
        return getPlayerConfig(player.getUniqueId()).getLocation("death-loc");
    }

    public void setDeathLocation(Player player, Location loc) {
        getPlayerConfig(player.getUniqueId()).set("death-loc", loc);
        savePlayer(player);
    }

    // ========== MAX CLAIM CHUNK ==========
    public int getMaxClaim(Player player) {
        return getPlayerConfig(player.getUniqueId()).getInt("max-claim", 40);
    }

    public void setMaxClaim(Player player, int amount) {
        getPlayerConfig(player.getUniqueId()).set("max-claim", amount);
        savePlayer(player);
    }
}
