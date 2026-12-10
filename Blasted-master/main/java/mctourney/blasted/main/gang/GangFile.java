package mctourney.blasted.main.gang;

import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.plugin.Plugin;

import java.io.File;

public class GangFile {
    private GangFile() { }

    private static GangFile instance = new GangFile();

    public static GangFile getInstance() {
        return instance;
    }

    public void setup(Plugin p) {
        if (!p.getDataFolder().exists()) p.getDataFolder().mkdir();

        file = new File(p.getDataFolder(), "gangs.yml");

        if (!file.exists()) {
            try { file.createNewFile(); }
            catch (Exception e) { e.printStackTrace(); }
        }

        config = YamlConfiguration.loadConfiguration(file);
    }

    private File file;
    private FileConfiguration config;

    public void set(String path, Object value) {
        config.set(path, value);
        save();
    }

    public ConfigurationSection createConfigurationSection(String path) {
        ConfigurationSection cs = config.createSection(path);
        save();
        return cs;
    }

    @SuppressWarnings("unchecked")
    public <T> T get(String path) {
        return (T) config.get(path);
    }

    public boolean contains(String path) {
        return config.contains(path);
    }

    public void save() {
        try { config.save(file); }
        catch (Exception e) { e.printStackTrace(); }
    }
}