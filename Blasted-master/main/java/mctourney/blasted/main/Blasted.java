package mctourney.blasted.main;

import mctourney.blasted.main.cmd.GangCommand;
import mctourney.blasted.main.events.PlayerListener;
import mctourney.blasted.main.gang.GangFile;
import mctourney.blasted.main.gang.GangManager;
import mctourney.plugins.shared.game.Settings;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.block.Block;
import org.bukkit.entity.Entity;
import org.bukkit.event.Listener;
import org.bukkit.plugin.PluginManager;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.logging.Logger;

public class Blasted extends JavaPlugin implements  Listener {
    private Blasted plugin;
    private Logger log;
    public void onEnable() {
        plugin = this;
        log = Bukkit.getLogger();
        Settings.setServerType("Blasted");
        loadListeners();
        loadCommands();
        loadFiles();
        log.warning("Blasted enabled.");
    }

    public void loadFiles() {
        GangFile.getInstance().setup(this);
        GangManager.getInstance().setup();
    }

    public void loadListeners() {
        PluginManager pm = Bukkit.getPluginManager();
        pm.registerEvents(new PlayerListener(this), this);
    }


    public void loadCommands() {
        getDescription().getCommands().keySet().stream().forEach(c -> {
            getCommand(c).setExecutor(new GangCommand());
        });
    }

    public void onDisable() {

    }
}
