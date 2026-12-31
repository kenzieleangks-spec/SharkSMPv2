package com.sharkware.sharksmpv2.commands;

import com.sharkware.sharksmpv2.SharkSMPv2;
import org.bukkit.Chunk;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class ClaimCommand implements CommandExecutor {

    @Override
    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
        if (!(sender instanceof Player player)) {
            sender.sendMessage("§cOnly players can use this command!");
            return true;
        }

        Chunk chunk = player.getChunk();

        if (SharkSMPv2.getInstance().getClaimData().claimChunk(player, chunk)) {
            player.sendMessage("§aChunk claimed successfully!");
        } else {
            player.sendMessage("§cThis chunk is already claimed or you have reached your claim limit!");
        }

        return true;
    }
}
