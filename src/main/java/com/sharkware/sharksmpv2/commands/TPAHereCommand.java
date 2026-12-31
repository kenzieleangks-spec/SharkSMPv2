package com.sharkware.sharksmpv2.commands;

import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import java.util.HashMap;
import java.util.Map;

public class TPAHereCommand implements CommandExecutor {

    public static final Map<Player, Player> tpahereRequests = new HashMap<>();

    @Override
    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
        if (!(sender instanceof Player player)) {
            sender.sendMessage("§cOnly players can use this command!");
            return true;
        }

        if (args.length != 1) {
            player.sendMessage("§cUsage: /tpahere <player>");
            return true;
        }

        Player target = Bukkit.getPlayer(args[0]);
        if (target == null) {
            player.sendMessage("§cPlayer not found!");
            return true;
        }

        if (target.equals(player)) {
            player.sendMessage("§cYou cannot send a teleport request to yourself!");
            return true;
        }

        tpahereRequests.put(target, player);
        player.sendMessage("§aTeleport here request sent to §b" + target.getName() + "§a!");
        target.sendMessage("§b" + player.getName() + " §awants you to teleport to them! Type §e/tpaccept §ato accept!");
        return true;
    }
}
