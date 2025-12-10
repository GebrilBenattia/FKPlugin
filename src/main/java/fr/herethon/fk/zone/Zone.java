package fr.herethon.fk.zone;

import org.bukkit.Location;
import org.bukkit.Particle;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.scheduler.BukkitTask;

public abstract class Zone {
    protected Location center;
    protected double radius;
    protected String name;

    protected BukkitTask borderTask;

    public Zone(String zoneName, Location zoneCenter, double zoneRadius) {
        this.name = zoneName;
        this.center = zoneCenter;
        this.radius = zoneRadius;
    }

    public Location getCenter() { return this.center; }

    public double getRadius() { return this.radius; }

    public String getName() { return this.name; }

    public abstract boolean contains(Location location);

    public abstract void showBorders(Particle particle);

    public void startBorderTask(JavaPlugin plugin, Particle particle) {
        // Prevent starting if already running
        if (borderTask != null) return;

        borderTask = new BukkitRunnable() {
            @Override
            public void run() {
                showBorders(particle);
            }
        }.runTaskTimer(plugin, 0L, 20L);
    }

    public boolean stopBorderTask() {
        if (borderTask != null) {
            borderTask.cancel();
            borderTask = null;
            return true;
        }
        return false;
    }

    public boolean isBorderShowing() {
        return borderTask != null;
    }
}
