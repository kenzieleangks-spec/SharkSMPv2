package com.sharkware.sharksmpv2.commands;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class TPAcceptCommand implements CommandExecutor {

    @Override
    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
        if (!(sender instanceof Player player)) {
            sender.sendMessage("§cOnly players can use this command!");
            return true;
        }

        if (TPACommand.tpaRequests.containsKey(player)) {
            Player requester = TPACommand.tpaRequests.get(player);
            requester.teleport(player.getLocation());
            requester.sendMessage("§aTeleport successful!");
            player.sendMessage("§aYou have accepted the teleport request!");
            TPACommand.tpaRequests.remove(player);
            return true;
        }

        if (TPAHereCommand.tpahereRequests.containsKey(player)) {
            Player requester = TPAHereCommand.tpahereRequests.get(player);
            player.teleport(requester.getLocation());
            requester.sendMessage("§aTeleport successful!");
            player.sendMessage("§aYou have accepted the teleport here request!");
            TPAHereCommand.tpahereRequests.remove(player);
            return true;
        }

        player.sendMessage("§cYou have no pending teleport requests!");
        return true;
    }
}
