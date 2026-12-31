package com.sharkware.sharksmpv2.data;

import com.sharkware.sharksmpv2.SharkSMPv2;
import org.bukkit.Chunk;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class ClaimData {

    private final SharkSMPv2 plugin;
    private final File claimFile;
    private FileConfiguration claimConfig;

    public ClaimData(SharkSMPv2 plugin) {
        this.plugin = plugin;
        this.claimFile = new File(plugin.getDataFolder(), "claims.yml");
        if (!claimFile.exists()) {
            try {
                claimFile.createNewFile();
            } catch (IOException e) {
                plugin.getLogger().severe("Failed to create claims.yml!");
            }
        }
        this.claimConfig = YamlConfiguration.loadConfiguration(claimFile);
    }

    public void saveClaims() {
        try {
            claimConfig.save(claimFile);
        } catch (IOException e) {
            plugin.getLogger().severe("Failed to save claims!");
        }
    }

    public void saveAll() {
        saveClaims();
    }

    private String getChunkKey(Chunk chunk) {
        return chunk.getWorld().getName() + ";" + chunk.getX() + ";" + chunk.getZ();
    }

    public UUID getChunkOwner(Chunk chunk) {
        String key = getChunkKey(chunk);
        if (!claimConfig.contains(key + ".owner")) return null;
        return UUID.fromString(claimConfig.getString(key + ".owner"));
    }

    public List<UUID> getTrustedPlayers(Chunk chunk) {
        String key = getChunkKey(chunk);
        List<String> list = claimConfig.getStringList(key + ".trusted");
        List<UUID> uuids = new ArrayList<>();
        for (String s : list) uuids.add(UUID.fromString(s));
        return uuids;
    }

    public boolean claimChunk(Player player, Chunk chunk) {
        UUID owner = getChunkOwner(chunk);
        if (owner != null) return false;

        int claimed = countPlayerClaims(player);
        int max = plugin.getPlayerData().getMaxClaim(player);
        if (claimed >= max) return false;

        String key = getChunkKey(chunk);
        claimConfig.set(key + ".owner", player.getUniqueId().toString());
        claimConfig.set(key + ".trusted", new ArrayList<>());
        saveClaims();
        return true;
    }

    public boolean unclaimChunk(Player player, Chunk chunk) {
        UUID owner = getChunkOwner(chunk);
        if (owner == null || !owner.equals(player.getUniqueId())) return false;

        String key = getChunkKey(chunk);
        claimConfig.set(key, null);
        saveClaims();
        return true;
    }

    public boolean trustPlayer(Player owner, Chunk chunk, Player target) {
        UUID chunkOwner = getChunkOwner(chunk);
        if (chunkOwner == null || !chunkOwner.equals(owner.getUniqueId())) return false;

        List<UUID> trusted = getTrustedPlayers(chunk);
        if (trusted.contains(target.getUniqueId())) return false;

        trusted.add(target.getUniqueId());
        String key = getChunkKey(chunk);
        List<String> list = new ArrayList<>();
        for (UUID u : trusted) list.add(u.toString());
        claimConfig.set(key + ".trusted", list);
        saveClaims();
        return true;
    }

    public boolean untrustPlayer(Player owner, Chunk chunk, Player target) {
        UUID chunkOwner = getChunkOwner(chunk);
        if (chunkOwner == null || !chunkOwner.equals(owner.getUniqueId())) return false;

        List<UUID> trusted = getTrustedPlayers(chunk);
        if (!trusted.contains(target.getUniqueId())) return false;

        trusted.remove(target.getUniqueId());
        String key = getChunkKey(chunk);
        List<String> list = new ArrayList<>();
        for (UUID u : trusted) list.add(u.toString());
        claimConfig.set(key + ".trusted", list);
        saveClaims();
        return true;
    }

    public int countPlayerClaims(Player player) {
        int count = 0;
        for (String key : claimConfig.getKeys(false)) {
            String ownerStr = claimConfig.getString(key + ".owner");
            if (ownerStr != null && ownerStr.equals(player.getUniqueId().toString())) count++;
        }
        return count;
    }
}
