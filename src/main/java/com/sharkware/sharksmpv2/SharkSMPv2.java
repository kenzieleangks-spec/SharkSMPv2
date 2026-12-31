package com.sharkware.sharksmpv2;

import com.sharkware.sharksmpv2.chat.ChatManager;
import com.sharkware.sharksmpv2.commands.*;
import com.sharkware.sharksmpv2.data.ClaimData;
import com.sharkware.sharksmpv2.data.PlayerData;
import com.sharkware.sharksmpv2.data.RankManager;
import com.sharkware.sharksmpv2.listeners.*;
import com.sharkware.sharksmpv2.scoreboard.SharkScoreboard;
import com.sharkware.sharksmpv2.tab.TabPrefixManager;
import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;

public class SharkSMPv2 extends JavaPlugin {

    private static SharkSMPv2 instance;

    private PlayerData playerData;
    private ClaimData claimData;
    private RankManager rankManager;
    private SharkScoreboard scoreboard;
    private TabPrefixManager tabManager;
    private ChatManager chatManager;

    @Override
    public void onEnable() {
        instance = this;
        saveDefaultConfig();

        playerData = new PlayerData(this);
        claimData = new ClaimData(this);
        rankManager = new RankManager(this);
        scoreboard = new SharkScoreboard(this);
        tabManager = new TabPrefixManager(this);
        chatManager = new ChatManager(this);

        registerCommands();
        registerListeners();

        getLogger().info("🦈 SharkSMPv2 has been successfully enabled!");
    }

    @Override
    public void onDisable() {
        playerData.saveAll();
        claimData.saveAll();
        getLogger().info("🦈 SharkSMPv2 has been disabled!");
    }

    private void registerCommands() {
        getCommand("back").setExecutor(new BackCommand());
        getCommand("tpa").setExecutor(new TPACommand());
        getCommand("tpahere").setExecutor(new TPAHereCommand());
        getCommand("tpaccept").setExecutor(new TPAcceptCommand());
        getCommand("tpacancel").setExecutor(new TPAcancelCommand());
        getCommand("home").setExecutor(new HomeCommand());
        getCommand("claim").setExecutor(new ClaimCommand());
        getCommand("landtrust").setExecutor(new LandTrustCommand());
        getCommand("landuntrust").setExecutor(new LandUnTrustCommand());
        getCommand("unclaim").setExecutor(new UnClaimCommand());
    }

    private void registerListeners() {
        Bukkit.getPluginManager().registerEvents(new DeathListener(), this);
        Bukkit.getPluginManager().registerEvents(new BlockBreakListener(), this);
        Bukkit.getPluginManager().registerEvents(new BlockPlaceListener(), this);
        Bukkit.getPluginManager().registerEvents(new MobKillListener(), this);
        Bukkit.getPluginManager().registerEvents(new PlayerKillListener(), this);
        Bukkit.getPluginManager().registerEvents(new PlayerJoinListener(), this);
        Bukkit.getPluginManager().registerEvents(chatManager, this);
    }

    public static SharkSMPv2 getInstance() {
        return instance;
    }

    public PlayerData getPlayerData() {
        return playerData;
    }

    public ClaimData getClaimData() {
        return claimData;
    }

    public RankManager getRankManager() {
        return rankManager;
    }

    public SharkScoreboard getScoreboard() {
        return scoreboard;
    }

    public TabPrefixManager getTabManager() {
        return tabManager;
    }

    public ChatManager getChatManager() {
        return chatManager;
    }
}
