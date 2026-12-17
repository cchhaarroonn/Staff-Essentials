package me.charon.staffessentials.commands;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import java.util.ArrayList;
import java.util.List;

public class staff implements CommandExecutor {

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!command.getName().equalsIgnoreCase("staff")) {
            return false;
        }
        if (!(sender instanceof Player)) {
            sender.sendMessage("Only players can use this command.");
            return true;
        }

        Player viewer = (Player) sender;
        if (!viewer.isOp() && !viewer.hasPermission("se.seestaff")) {
            viewer.sendMessage(ChatColor.RED + "You do not have permission to view online staff.");
            return true;
        }

        List<String> names = new ArrayList<>();
        for (Player online : Bukkit.getOnlinePlayers()) {
            if (online.hasPermission("se.staff") && viewer.canSee(online)) {
                names.add(online.getName());
            }
        }

        String roster = names.isEmpty() ? "None" : String.join(", ", names);
        viewer.sendMessage(ChatColor.DARK_PURPLE + "Online staff (" + names.size() + ") "
                + ChatColor.WHITE + roster);
        return true;
    }
}
