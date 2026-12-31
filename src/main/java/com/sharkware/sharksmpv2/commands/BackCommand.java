package com.sharkware.sharksmpv2.commands;

import com.sharkware.sharksmpv2.SharkSMPv2;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.Location;

public class BackCommand implements CommandExecutor {

    @Override
    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
        if (!(sender instanceof Player player)) {
            sender.sendMessage("§cOnly players can use this command!");
            return true;
        }
        
        Location deathLoc = SharkSMPv2.getInstance().getPlayerData().getDeathLocation(player);
        if (deathLoc == null) {
            player.sendMessage("§cYou have never died!");
            return true;
        }
        
        player.teleport(deathLoc);
        player.sendMessage("§aYou have teleported back to your death location!");
        return true;
    }
}
