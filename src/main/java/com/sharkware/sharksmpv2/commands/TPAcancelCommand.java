package com.sharkware.sharksmpv2.commands;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class TPAcancelCommand implements CommandExecutor {

    @Override
    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
        if (!(sender instanceof Player player)) {
            sender.sendMessage("§cOnly players can use this command!");
            return true;
        }

        boolean removed = false;

        // Check TPA requests
        for (var entry : TPACommand.tpaRequests.entrySet()) {
            if (entry.getValue().equals(player)) {
                TPACommand.tpaRequests.remove(entry.getKey());
                removed = true;
                break;
            }
        }

        // Check TPAHere requests
        if (!removed) {
            for (var entry : TPAHereCommand.tpahereRequests.entrySet()) {
                if (entry.getValue().equals(player)) {
                    TPAHereCommand.tpahereRequests.remove(entry.getKey());
                    removed = true;
                    break;
                }
            }
        }

        if (removed) {
            player.sendMessage("§aYour teleport request has been cancelled!");
        } else {
            player.sendMessage("§cYou have no active teleport requests to cancel!");
        }

        return true;
    }
}
