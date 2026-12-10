package mctourney.blasted.main.gang;


import mctourney.plugins.shared.utils.Chat;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Location;
import org.bukkit.OfflinePlayer;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;

import java.util.Arrays;
import java.util.List;
import java.util.UUID;

public class GangUtil {

    public static boolean isPlayerInGang(Player player) {
        if (GangManager.getInstance().getGangs(player) != null) return true;
        return false;
    }

    public static boolean doesGangExist(String gangName) {
        if (GangManager.getInstance().getGangs(gangName) != null) return true;
        return false;
    }

    public static boolean isLeader(Player player) {
        return GangManager.getInstance().getGangs(player).hasLeader(player);
    }

    public static boolean sameGang(Player player, Player opponent) {
        Gang pGang = GangManager.getInstance().getGangs(player);
        Gang oGang = GangManager.getInstance().getGangs(opponent);
        boolean var = pGang == oGang;
        return var;
    }





    public static boolean hasHQ(Gang gang) {
        return gang.hasHQ();
    }

    public static void sendGangInfo(Player player, String check) {
        Gang gang = GangManager.getInstance().getGangs(check);
        if(gang == null) {
            Chat.sendCenter(player, Chat.error("That gang does not exist!"));
            return;
        }
        Chat.sendCenter(player, ChatColor.GOLD + "" + ChatColor.BOLD + "" + gang.getName() +"'s INFO");
        player.sendMessage();
        Chat.sendCenter(player, ChatColor.YELLOW + "" + ChatColor.ITALIC + "MEMBERS");
        Arrays.stream(gang.getMembers()).forEach(member ->{
            OfflinePlayer offline = Bukkit.getOfflinePlayer(UUID.fromString(member));
            Chat.sendCenter(player, ChatColor.GRAY + offline.getName());
        });
        player.sendMessage();
        Chat.sendCenter(player, ChatColor.YELLOW + "" + ChatColor.ITALIC + "LEADERS");
        Arrays.stream(gang.getLeaders()).forEach(leader ->{
            OfflinePlayer offline = Bukkit.getOfflinePlayer(UUID.fromString(leader));
            Chat.sendCenter(player, ChatColor.GRAY + offline.getName());
        });
}

    public static void teleDelay(Player player, Location teleTO) {
        List<Entity> e = (List<Entity>) player.getNearbyEntities(10,15,10);
        if(e.size() < 0) return;
        e.stream().forEach(entity->{
            if(entity instanceof Player) {
                Player target = (Player)entity;
                if(!sameGang(target, player)) {
                   //SCHEDULE DELAY
                }
            }
        });

    }
}

