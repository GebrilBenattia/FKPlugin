package fr.herethon.fk;

import fr.herethon.fk.zone.*;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.ArrayList;
import java.util.Objects;

public class Main extends JavaPlugin {

    private final ArrayList<Zone> m_Zones = new ArrayList<>();

    public ArrayList<Zone> getZones() { return m_Zones; }

    public Zone getZoneByName(String name){
        for (Zone zone : m_Zones) {
            if (zone.getName() != null && zone.getName().equalsIgnoreCase(name)) {
                return zone;
            }
        }

        return null;
    }

    public void printZone(Player player){
        for (Zone zone : m_Zones){
            player.sendMessage(zone.getName());
        }
    }

    //public Scoreboard scoreboard;
    //public Objective boardObjective;

    @Override
    public void onEnable() {
        // Save plugin's default configuration.
        saveDefaultConfig();
        // Print debug message on server initialization.
        System.out.println("\u001B[32m" + "[START] Plugin Started !" + "\u001B[0m");

        // For each commands set an executor of type CommandTest
        Objects.requireNonNull(getCommand("test")).setExecutor(new CommandTest(this));
        Objects.requireNonNull(getCommand("alert")).setExecutor(new CommandTest(this));
        Objects.requireNonNull(getCommand("spawn")).setExecutor(new CommandSpawn());
        Objects.requireNonNull(getCommand("createzone")).setExecutor(new CommandCreateZone(this));
        Objects.requireNonNull(getCommand("deletezone")).setExecutor(new CommandDeleteZone(this));
        Objects.requireNonNull(getCommand("showZone")).setExecutor(new CommandShowZone(this));
        Objects.requireNonNull(getCommand("hideZone")).setExecutor(new CommandHideZone(this));

        m_Zones.add(new SphereZone("Base", new Location(Bukkit.getWorld("world"), 0, -60.0, 0), 10));

//        new BukkitRunnable() {
//            @Override
//            public void run() {
//                ((SphereZone)m_Zones.getFirst()).showBorders(Particle.FLAME);
//            }
//        }.runTaskTimer(this, 0L, 20L);

//        scoreboard = Bukkit.getScoreboardManager().getNewScoreboard();
//
//        // Create FK objective
//        boardObjective = scoreboard.getObjective("FK");
//        if (boardObjective == null) {
//            boardObjective = scoreboard.registerNewObjective("FK", "dummy", "\uD83C\uDFF0 Plugin \uD83C\uDFF0");
//        }
//        boardObjective.setDisplaySlot(DisplaySlot.SIDEBAR);

        // Register a new event listener for PlayerJoinEvent
        getServer().getPluginManager().registerEvents(new EventListener(this), this);
    }

    @Override
    public void onDisable() {
        // Print debug message on server shutdown.
        System.out.println("\u001B[31m" + "[STOP] Plugin Shut down!" + "\u001B[0m");
    }
}