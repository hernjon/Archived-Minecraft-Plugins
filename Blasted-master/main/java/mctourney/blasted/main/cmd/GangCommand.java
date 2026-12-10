package mctourney.blasted.main.cmd;

import mctourney.blasted.main.gang.Gang;
import mctourney.blasted.main.gang.GangManager;
import mctourney.blasted.main.gang.GangUtil;
import mctourney.plugins.shared.Shared;
import mctourney.plugins.shared.utils.Chat;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Effect;
import org.bukkit.Material;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.ArmorStand;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.util.Vector;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class GangCommand implements CommandExecutor {

    private Entity GangUtils;

    public static ArrayList<Entity> e = new ArrayList<>();

    @Override
    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
        if(!(sender instanceof Player)) return true;
        Player player = (Player)sender;
        if(cmd.getName().equalsIgnoreCase("gang")) {
            if(args.length == 0) {
                Chat.sendCenter(player, ChatColor.YELLOW + "" + ChatColor.BOLD + "GANG COMMANDS");
                Chat.sendCenter(player, ChatColor.GRAY + "/" + label + ChatColor.GRAY+ " create <gangName>");
                Chat.sendCenter(player, ChatColor.GRAY + "/" + label + ChatColor.GRAY+ " leave");
                Chat.sendCenter(player, ChatColor.GRAY + "/" + label + ChatColor.GRAY+ " info <gangName>");
                Chat.sendCenter(player, ChatColor.GREEN  + "" + ChatColor.BOLD + "GANG LEADER COMMANDS");
                Chat.sendCenter(player, ChatColor.GRAY + "/" + label + ChatColor.GRAY+ " invite <playerName>");
                Chat.sendCenter(player, ChatColor.GRAY + "/" + label + ChatColor.GRAY+ " kick <playerName>");
                Chat.sendCenter(player, ChatColor.GRAY + "/" + label + ChatColor.GRAY+ " promote <playerName>");
                Chat.sendCenter(player, ChatColor.GRAY + "/" + label + ChatColor.GRAY+ " demote <playerName>");
                Chat.sendCenter(player, ChatColor.GRAY + "/" + label + ChatColor.GRAY+ " sethq");
                Chat.sendCenter(player, ChatColor.GRAY + "/" + label + ChatColor.GRAY+ " hq");
                return true;
            }


            /**
             * FINISHED
             */
            if(args[0].equalsIgnoreCase("create")) {
                if(GangUtil.isPlayerInGang(player)) {
                    Chat.sendCenter(player, Chat.error("You are already in a gang."));
                    return true;
                }
                if(args.length == 1) {
                    Chat.sendCenter(player, Chat.invalid());
                    Chat.sendCenter(player, ChatColor.GRAY + "/" + label + ChatColor.GRAY+ " create <gangName>");
                    return true;
                }
                String gangName = args[1];
                if(GangUtil.doesGangExist(gangName)) {
                    Chat.sendCenter(player, Chat.error("That gang already exists!"));
                    return true;
                }
                Gang created = new Gang(gangName);
                GangManager.getInstance().addGang(created);
                created.addLeader(player);
                Chat.sendCenter(player, Chat.success("Gang '" + gangName + "' has been created!"));
            }

            /**
             * FINISHED
             */
            if(args[0].equalsIgnoreCase("leave")) {
                if(!GangUtil.isPlayerInGang(player)) {
                    Chat.sendCenter(player, Chat.error("You are not in a gang!"));
                    return true;
                }
                Gang currentGang = GangManager.getInstance().getGangs(player);
                currentGang.removeFrom(player);
                Chat.sendCenter(player, Chat.success("You have left your gang!"));
            }

            /**
             * FINISHED
             */
            if(args[0].equalsIgnoreCase("info")) {
                if(args.length == 1) {
                    if(!GangUtil.isPlayerInGang(player)) {
                        Chat.sendCenter(player, Chat.invalid());
                        Chat.sendCenter(player, ChatColor.GRAY + "/" + label + ChatColor.GRAY+ " info <gangName>");
                        return true;
                    }
                    GangUtil.sendGangInfo(player, GangManager.getInstance().getGangs(player).getName());
                    return true;
                    }
                    String check = args[1];
                    if(Bukkit.getPlayer(check) != null) {
                       Player t =  Bukkit.getPlayer(args[1]);
                        if(GangUtil.isPlayerInGang(t)) {
                            check = GangManager.getInstance().getGangs(player).getName();
                        }else{
                            Chat.sendCenter(player, Chat.error("Player '" + t.getName() + "' is not in a gang!"));
                            check = args[1];
                        }
                    }
                    GangUtil.sendGangInfo(player, check);
            }

            if(args[0].equalsIgnoreCase("invite")) {
                if(!GangUtil.isPlayerInGang(player)) {
                    Chat.sendCenter(player, Chat.error("You are not in a gang!"));
                    return true;
                }
                if(!GangUtil.isLeader(player)) {
                    Chat.sendCenter(player, Chat.error("You are not a leader in this gang."));
                    return true;
                }
                if(args.length == 1) {
                    Chat.sendCenter(player, Chat.invalid());
                    Chat.sendCenter(player, ChatColor.GRAY + "/" + label + ChatColor.GRAY+ " invite <playerName>");
                    return true;
                }

            }

            /**
             * TO_DO
             */
            if(args[0].equalsIgnoreCase("kick")) {
                if(!GangUtil.isPlayerInGang(player)) {
                    Chat.sendCenter(player, Chat.error("You are not in a gang!"));
                    return true;
                }
                if(!GangUtil.isLeader(player)) {
                    Chat.sendCenter(player, Chat.error("You are not a leader in this gang."));
                    return true;
                }
                if(args.length == 1) {
                    Chat.sendCenter(player, Chat.invalid());
                    Chat.sendCenter(player, ChatColor.GRAY + "/" + label + ChatColor.GRAY+ " kick <playerName>");
                    return true;
                }
                if(Bukkit.getPlayer(args[1]) == null) {
                    Chat.playerNotFound(args[1]);
                    return true;
                }
                Player target = Bukkit.getPlayer(args[1]);
                if(!GangUtil.sameTeam(player, target)) {
                    Chat.sendCenter(player, Chat.error("This player is not in your gang!"));
                    return true;
                }
                GangManager.getInstance().getGangs(target).removeFrom(target);
                Chat.sendCenter(player, Chat.success("You kicked '" + target.getName() + "' from your gang!"));

            }

            if(args[0].equalsIgnoreCase("promote")) {
                if(!GangUtil.isPlayerInGang(player)) {
                    Chat.sendCenter(player, Chat.error("You are not in a gang!"));
                    return true;
                }
                if(!GangUtil.isLeader(player)) {
                    Chat.sendCenter(player, Chat.error("You are not a leader in this gang."));
                    return true;
                }
                if(args.length == 1) {
                    Chat.sendCenter(player, Chat.invalid());
                    Chat.sendCenter(player, ChatColor.GRAY + "/" + label + ChatColor.GRAY+ " promote <playerName>");
                    return true;
                }
                if(Bukkit.getPlayer(args[1]) == null) {
                    Chat.playerNotFound(args[1]);
                    return true;
                }
                Player target = Bukkit.getPlayer(args[1]);
                if(!GangUtil.sameTeam(player, target)) {
                    Chat.sendCenter(player, Chat.error("This player is not in your gang!"));
                    return true;
                }
                if(GangUtil.isLeader(target)) {
                    Chat.sendCenter(player, Chat.error("This player is already a leader!"));
                    return true;
                }
                GangManager.getInstance().getGangs(target).promote(target);
                Chat.sendCenter(player, Chat.success("You promoted '" + target.getName() + "' in your gang!"));
            }


            if(args[0].equalsIgnoreCase("demote")) {
                if(!GangUtil.isPlayerInGang(player)) {
                    Chat.sendCenter(player, Chat.error("You are not in a gang!"));
                    return true;
                }
                if(!GangUtil.isLeader(player)) {
                    Chat.sendCenter(player, Chat.error("You are not a leader in this gang."));
                    return true;
                }
                if(args.length == 1) {
                    Chat.sendCenter(player, Chat.invalid());
                    Chat.sendCenter(player, ChatColor.GRAY + "/" + label + ChatColor.GRAY+ " demote <playerName>");
                    return true;
                }
                if(Bukkit.getPlayer(args[1]) == null) {
                    Chat.playerNotFound(args[1]);
                    return true;
                }
                Player target = Bukkit.getPlayer(args[1]);
                if(!GangUtil.sameTeam(player, target)) {
                    Chat.sendCenter(player, Chat.error("This player is not in your gang!"));
                    return true;
                }
                if(!GangUtil.isLeader(target)) {
                    Chat.sendCenter(player, Chat.error("This player is not a leader!"));
                    return true;
                }
                GangManager.getInstance().getGangs(target).demote(player);
                Chat.sendCenter(player, Chat.success("You demoted '" + target.getName() + "' in your gang!"));

            }


            /**
             * FINISHED
             */
            if(args[0].equalsIgnoreCase("sethq")) {
                if(!GangUtil.isPlayerInGang(player)) {
                    Chat.sendCenter(player, Chat.error("You are not in a gang!"));
                    return true;
                }
                if(!GangUtil.isLeader(player)) {
                    Chat.sendCenter(player, Chat.error("You are not a leader in this gang."));
                    return true;
                }
                Gang gang = GangManager.getInstance().getGangs(player);
                gang.setHQ(player.getLocation());

            }
            if(args[0].equalsIgnoreCase("hq")) {
                if(!GangUtil.isPlayerInGang(player)) {
                    Chat.sendCenter(player, Chat.error("You are not in a gang!"));
                    return true;
                }
                Gang currentGang = GangManager.getInstance().getGangs(player);
                if(!currentGang.hasHQ()) {
                    Chat.sendCenter(player, Chat.error("Headquarters has not been set!"));
                    return true;
                }
                GangUtil.teleDelay(player, currentGang.HQ());
            }
        }
        return false;
    }
}
