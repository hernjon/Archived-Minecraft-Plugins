package mctourney.blasted.main.events;

import mctourney.blasted.main.Blasted;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerCommandPreprocessEvent;

public class PlayerListener implements Listener {
    private Blasted plugin;

    public PlayerListener(Blasted plugin) {
        this.plugin = plugin;
    }
}