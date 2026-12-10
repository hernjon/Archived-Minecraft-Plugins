package mctourney.blasted.main.gang;

import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Player;

import java.util.ArrayList;

public class GangManager {


    private GangManager() { }

    private static GangManager instance = new GangManager();

    public static GangManager getInstance() {
        return instance;
    }

    private ArrayList<Gang> gangs;


    public void setup() {
        gangs = new ArrayList<Gang>();
        if (!GangFile.getInstance().contains("gangs")) {
            GangFile.getInstance().createConfigurationSection("gangs");
        }
        for (String teamName : GangFile.getInstance().<ConfigurationSection>get("gangs").getKeys(false)) {
            gangs.add(new Gang(teamName, GangFile.getInstance().<ConfigurationSection>get("gangs." + teamName).getValues(true)));
        }
    }

    public Gang[] getGangs() {
        return gangs.toArray(new Gang[gangs.size()]);
    }

    public void addGang(Gang team) {
        gangs.add(team);
        team.save();
    }

    public void removeGang(Gang team) {
        gangs.remove(team);
        GangFile.getInstance().set("gangs." + team.getName(), null);
    }

    public Gang getGangs(String name) {
        for (Gang team : gangs) {
            if (team.getName().equals(name)) {
                return team;
            }
        }

        return null;
    }

    public Gang getGangs(Player player) {
        for (Gang team : gangs) {
            if (team.hasMember(player)) {
                return team;
            }
            if(team.hasLeader(player)) {
                return team;
            }
        }

        return null;
    }
}
