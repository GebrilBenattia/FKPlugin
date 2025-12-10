package fr.herethon.fk.zone;

import org.bukkit.Location;
import org.bukkit.Particle;
import org.bukkit.World;

public class SphereZone extends Zone {
    public SphereZone(String zoneName, Location zoneCenter, double zoneRadius) {
        super(zoneName, zoneCenter, zoneRadius);
    }

    @Override
    public boolean contains(Location location) {
        double dx = (location.getX() - center.getX());
        double dy = (location.getY() - center.getY());
        double dz = (location.getZ() - center.getZ());
        return (dx * dx + dy * dy + dz * dz) <= radius * radius;
    }

    @Override
    public void showBorders(Particle particle) {
        World world = center.getWorld();

        int startX = (int) Math.floor(center.getX() - radius);
        int endX = (int) Math.ceil(center.getX() + radius);
        int startY = (int) Math.floor(center.getY() - radius);
        int endY = (int) Math.ceil(center.getY() + radius);
        int startZ = (int) Math.floor(center.getZ() - radius);
        int endZ = (int) Math.ceil(center.getZ() + radius);

        for (int x = startX; x <= endX; x++) {
            for (int y = startY; y <= endY; y++) {
                for (int z = startZ; z <= endZ; z++) {
                    Location blockCenter = new Location(world, x + 0.5, y + 0.5, z + 0.5);

                    if (contains(blockCenter)) {
                        // Check 6 adjacent neighbors in 3D
                        boolean isBorder = false;
                        int[][] neighbors = { {1,0,0}, {-1,0,0}, {0,1,0}, {0,-1,0}, {0,0,1}, {0,0,-1} };
                        for (int[] n : neighbors) {
                            Location neighborLoc = new Location(world, x + n[0] + 0.5, y + n[1] + 0.5, z + n[2] + 0.5);
                            if (!contains(neighborLoc)) {
                                isBorder = true;
                                break;
                            }
                        }
                        if (isBorder) {
                            world.spawnParticle(particle, blockCenter, 5, 0.2, 0.2, 0.2, 0);
                        }
                    }
                }
            }
        }
    }
}
