package com.sharkware.sharksmpv2.commands;

import com.sharkware.sharksmpv2.SharkSMPv2;
import org.bukkit.Bukkit;
import org.bukkit.Chunk;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class LandUnTrustCommand implements CommandExecutor {

    @Override
    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
        if (!(sender instanceof Player player)) {
            sender.sendMessage("§cOnly players can use this command!");
            return true;
        }

        if (args.length != 1) {
            player.sendMessage("§cUsage: /landuntrust <player>");
            return true;
        }

        Player target = Bukkit.getPlayer(args[0]);
        if (target == null) {
            player.sendMessage("§cPlayer not found!");
            return true;
        }

        Chunk chunk = player.getChunk();

        if (SharkSMPv2.getInstance().getClaimData().untrustPlayer(player, chunk, target)) {
            player.sendMessage("§aSuccessfully untrusted §b" + target.getName() + "§a from this chunk!");
        } else {
            player.sendMessage("§cFailed! Either you don't own this chunk or the player is not trusted!");
        }

        return true;
    }
}
