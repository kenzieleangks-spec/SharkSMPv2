package com.sharkware.sharksmpv2.chat;

import com.sharkware.sharksmpv2.SharkSMPv2;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.AsyncPlayerChatEvent;

import java.util.HashMap;
import java.util.Map;

public class ChatManager implements Listener {

    private final SharkSMPv2 plugin;
    private final Map<Player, Long> chatCooldown;
    private static final long COOLDOWN_TIME = 2000; // 2 seconds

    public ChatManager(SharkSMPv2 plugin) {
        this.plugin = plugin;
        this.chatCooldown = new HashMap<>();
    }

    @EventHandler
    public void onPlayerChat(AsyncPlayerChatEvent event) {
        Player player = event.getPlayer();
        long currentTime = System.currentTimeMillis();

        if (chatCooldown.containsKey(player)) {
            long lastChat = chatCooldown.get(player);
            if (currentTime - lastChat < COOLDOWN_TIME) {
                player.sendMessage("§cPlease wait 2 seconds before chatting again!");
                event.setCancelled(true);
                return;
            }
        }

        chatCooldown.put(player, currentTime);

        String rank = plugin.getPlayerData().getRank(player);
        String message = event.getMessage();

        String chatFormat = ChatColor.GRAY + "[" + ChatColor.WHITE + rank + ChatColor.GRAY + "] > " +
                            ChatColor.YELLOW + player.getName() + ChatColor.GRAY + " : " +
                            ChatColor.WHITE + message;

        event.setFormat(chatFormat);
    }
}
