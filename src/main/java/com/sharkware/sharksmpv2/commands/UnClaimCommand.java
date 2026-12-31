package com.sharkware.sharksmpv2.commands;

import com.sharkware.sharksmpv2.SharkSMPv2;
import org.bukkit.Chunk;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class UnClaimCommand implements CommandExecutor {

    @Override
    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
        if (!(sender instanceof Player player)) {
            sender.sendMessage("§cOnly players can use this command!");
            return true;
        }

        Chunk chunk = player.getChunk();

        if (SharkSMPv2.getInstance().getClaimData().unclaimChunk(player, chunk)) {
            player.sendMessage("§aChunk has been unclaimed successfully!");
        } else {
            player.sendMessage("§cFailed! You don't own this chunk!");
        }

        return true;
    }
}
