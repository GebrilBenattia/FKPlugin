package fr.herethon.fk.zone;

import org.bukkit.Location;
import org.bukkit.Particle;
import org.bukkit.World;

public class CircleZone extends Zone {
    public CircleZone(String zoneName, Location zoneCenter, double zoneRadius) {
        super(zoneName, zoneCenter, zoneRadius);
    }

    @Override
    public boolean contains(Location location) {
        int locX = location.getBlockX();
        int locZ = location.getBlockZ();

        int centerX = center.getBlockX();
        int centerZ = center.getBlockZ();

        int dx = locX - centerX;
        int dz = locZ - centerZ;

        return (dx * dx + dz * dz) <= radius * radius;
    }

    @Override
    public void showBorders(Particle particle) {
        World world = center.getWorld();

        int startX = (int) Math.floor(center.getX() - radius);
        int endX = (int) Math.ceil(center.getX() + radius);
        int startZ = (int) Math.floor(center.getZ() - radius);
        int endZ = (int) Math.ceil(center.getZ() + radius);
        int y = center.getBlockY();

        for (int x = startX; x <= endX; x++) {
            for (int z = startZ; z <= endZ; z++) {
                Location blockCenter = new Location(world, x + 0.5, y + 0.5, z + 0.5);

                if (contains(blockCenter)) {
                    // Check neighbors to find border blocks
                    boolean isBorder = false;
                    int[][] neighbors = { {1,0}, {-1,0}, {0,1}, {0,-1} };
                    for (int[] n : neighbors) {
                        Location neighborLoc = new Location(world, x + n[0] + 0.5, y + 0.5, z + n[1] + 0.5);
                        if (!contains(neighborLoc)) {
                            isBorder = true;
                            break;
                        }
                    }
                    if (isBorder) {
                        world.spawnParticle(particle, blockCenter, 5, 0.2, 0.5, 0.2, 0);
                    }
                }
            }
        }
    }
}
