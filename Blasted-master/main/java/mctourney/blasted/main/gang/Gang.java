package mctourney.blasted.main.gang;

import mctourney.plugins.shared.utils.Chat;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.configuration.serialization.ConfigurationSerializable;
import org.bukkit.entity.Player;
import org.bukkit.event.player.PlayerTeleportEvent;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Gang implements ConfigurationSerializable {
    private String name;
    private ArrayList<String> members;
    private ArrayList<String> leaders;
    private String hq;
    private boolean friendlyFire;

    public Gang(String name) {
        this.name = name;
        this.members = new ArrayList<String>();
        this.leaders = new ArrayList<String>();
    }

    public Gang(String name, Map<String, Object> map) {
        this.name = name;
        this.members = new ArrayList<String>((List<String>) map.get("members"));
        this.leaders =  new ArrayList<String>((List<String>) map.get("leaders"));
        this.friendlyFire = (Boolean) map.get("friendlyFire");
        this.hq = (String)map.get("hq");
    }

    public String getName() {
        return name;
    }

    public boolean allowFriendlyFire() {
        return friendlyFire;
    }

    public void setFriendlyFireAllowed(boolean friendlyFire) {
        this.friendlyFire = friendlyFire;
    }

    public boolean hasMember(Player member) {
        return members.contains(member.getUniqueId().toString());
    }

    public void addMember(Player member) {
        members.add(member.getUniqueId().toString());
        save();
        msgGang(ChatColor.GREEN + "Gang member '" + member.getName() + " has joined the gang");
    }

    public String[] getLeaders() {
        return leaders.toArray(new String[leaders.size()]);
    }


    public String[] getMembers() {
        return members.toArray(new String[members.size()]);
    }

    @Override
    public Map<String, Object> serialize() {
        HashMap<String, Object> map = new HashMap<String, Object>();
        map.put("members", members);
        map.put("leaders", leaders);
        map.put("friendlyFire", friendlyFire);
        map.put("hq", hq);
        return map;
    }

    public void save() {
        GangFile.getInstance().set("gangs." + getName(), serialize());
    }

    public void addLeader(Player leader) {
        leaders.add(leader.getUniqueId().toString());
        save();

    }

    public boolean hasLeader(Player player) {
        return leaders.contains(player.getUniqueId().toString());
    }

    public void removeFrom(Player player) {
        if(hasLeader(player)) {
            leaders.remove(player.getUniqueId().toString());
        }
        if(hasMember(player)) {
            members.remove(player.getUniqueId().toString());
        }
        save();
        msgGang(ChatColor.DARK_RED + "Gang member '" + player.getName() + " has left the gang");
        if(getMembers().length == 0 && getLeaders().length == 0) {
            GangManager.getInstance().removeGang(this);
        }
    }

    public void demote(Player player) {
        leaders.remove(player.getUniqueId().toString());
        members.add(player.getUniqueId().toString());
        save();
        msgGang(ChatColor.RED + "Gang member '" + player.getName() + " has been demoted.");
    }

    public void promote(Player player) {
        members.remove(player.getUniqueId().toString());
        leaders.add(player.getUniqueId().toString());
        save();
        msgGang(ChatColor.GREEN + "Gang member '" + player.getName() + " has been promoted!");
    }

    public boolean hasHQ() {
       if(this.hq == null) return false;
        return true;
    }


    public void msgGang(String message) {
        Bukkit.getOnlinePlayers().stream().forEach(p -> {
            if(hasMember(p) || hasLeader(p)) {
                Chat.sendCenter(p, message);
            }
        });
    }

    public Location HQ() {
        final String[] parts = this.hq.split(":");
        World w = Bukkit.getServer().getWorld(parts[0]);
        double x = Double.parseDouble(parts[1]);
        double y = Double.parseDouble(parts[2]);
        double z = Double.parseDouble(parts[3]);
        float yaw = Float.parseFloat(parts[4]);
        float pitch = Float.parseFloat(parts[5]);
        return new Location(w, x, y, z, yaw, pitch);
    }

    public void setHQ(Location location) {
        this.hq = location.getWorld().getName() + ":" + location.getX() + ":" + location.getY() + ":" + location.getZ() + ":" + location.getYaw() + ":" + location.getPitch() ;
        save();
        msgGang(Chat.success("Gang 'HQ' has been updated."));
    }

}