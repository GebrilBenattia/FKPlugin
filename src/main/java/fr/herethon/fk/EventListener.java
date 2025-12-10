package fr.herethon.fk;

import fr.herethon.fk.zone.PlayerEnterZoneEvent;
import fr.herethon.fk.zone.PlayerExitZoneEvent;
import fr.herethon.fk.zone.Zone;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Location;
import org.bukkit.Statistic;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDeathEvent;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerMoveEvent;

import net.md_5.bungee.api.ChatMessageType;
import net.md_5.bungee.api.chat.TextComponent;
import org.bukkit.util.Vector;

public class EventListener implements Listener {
    // Instance of the main class.
    private Main m_Instance;

    public EventListener(Main _PluginInstance) {
        this.m_Instance = _PluginInstance;
    }

    public String getDirectionArrow(Location from, Location to) {
        Vector directionToBase = to.toVector().subtract(from.toVector()).normalize();

        float playerYaw = from.getYaw();
        // Convert player's yaw to radians (Minecraft yaw is degrees, 0 = south, clockwise positive)
        double playerRad = Math.toRadians(playerYaw);

        // Get player's facing vector on XZ plane
        Vector playerDir = new Vector(-Math.sin(playerRad), 0, Math.cos(playerRad));

        // Calculate angle between player's facing vector and vector to base
        double angle = Math.acos(playerDir.dot(directionToBase));

        // Get the sign (cross product) to know left/right
        double cross = playerDir.getX() * directionToBase.getZ() - playerDir.getZ() * directionToBase.getX();

        if (cross < 0) angle = -angle; // negative means base is to the left

        // Map angle to arrow:
        // We'll divide the circle into 8 parts:
        // -135° to -90°: ↙
        // -90° to -45°: ←
        // -45° to 0°: ↖
        // 0° to 45°: ↗
        // 45° to 90°: →
        // 90° to 135°: ↘
        // else ↓
        // ☠ this was just to test the utf-8 Unicode symbols were showing correctly on the viewport in Minecraft. Which is showing.

        double degrees = Math.toDegrees(angle);

        if (degrees >= -22.5 && degrees < 22.5) return "⬆";   // forward
        else if (degrees >= 22.5 && degrees < 67.5) return "⬈";
        else if (degrees >= 67.5 && degrees < 112.5) return "➡";
        else if (degrees >= 112.5 && degrees < 157.5) return "⬊";
        else if (degrees >= -67.5 && degrees < -22.5) return "⬉";
        else if (degrees >= -112.5 && degrees < -67.5) return "⬅";
        else if (degrees >= -157.5 && degrees < -112.5) return "⬋";
        else return "⬇"; // back
    }

    @EventHandler
    public void onMove(PlayerMoveEvent _Event) // This function is called everytime the event is calling its deletage (obvious) so the isInBase boolean is reset each time -> printing multiple times instead of once.
    {
        Player player = _Event.getPlayer();
        //player.spigot().sendMessage(ChatMessageType.ACTION_BAR, new TextComponent("You're entering the zone"));

        boolean isInBase = false;

        Location playerLoc = player.getLocation();
        Location baseLoc = new Location(Bukkit.getWorld("world"), 0.0, -60.0, 0.0);

        double distance = playerLoc.distance(m_Instance.getZones().get(0).getCenter());
        int distanceBlocks = (int) (Math.round(distance) - m_Instance.getZones().get(0).getRadius());

        String arrow = getDirectionArrow(playerLoc, baseLoc);
        String msg = ChatColor.GREEN + "Base : " + distanceBlocks + " " + arrow;

        for (Zone zone : m_Instance.getZones()){
            if (zone.contains(player.getLocation())) {
                if (!isInBase) {
                    Bukkit.getPluginManager().callEvent(new PlayerEnterZoneEvent(player, zone));
                    isInBase = true;
                }
            }
            else {
                isInBase = false;
            }
        }

        if (!isInBase){
            player.spigot().sendMessage(ChatMessageType.ACTION_BAR, new TextComponent(msg));
        }
        else {
            player.spigot().sendMessage(ChatMessageType.ACTION_BAR, new TextComponent(""));
        }
    }

    @EventHandler
    public void onEnterZone(PlayerEnterZoneEvent _Event)
    {
        Player player = _Event.getPlayer();

        //player.sendMessage(ChatColor.GREEN + "You're entering " + _Event.getZone().getName() + " zone.");
    }

    @EventHandler
    public void onExitZone(PlayerExitZoneEvent _Event)
    {
        Player player = _Event.getPlayer();

        //player.sendMessage(ChatColor.RED + "You're quitting " + _Event.getZone().getName() + " zone.");
    }

    @EventHandler
    public void onJoin(PlayerJoinEvent _Event)
    {
        Player player = _Event.getPlayer();

        /*Scoreboard board = Bukkit.getScoreboardManager().getNewScoreboard();

        Objective objective = board.registerNewObjective("scoreboardTitle", "dummy", ChatColor.GREEN + "Fallen Kingdoms");
        objective.setDisplaySlot(DisplaySlot.SIDEBAR);
        objective.getScore(ChatColor.DARK_GRAY + "by Herethon").setScore(70);
        objective.getScore(ChatColor.WHITE + "Day - 0").setScore(9);

        player.setScoreboard(board);*/


        //boardObjective.getScore("§a⚔ §r§l" + kills).setScore(1);
        //boardObjective.getScore("§c☠ §r§l" + death).setScore(0);


        /*int kills = player.getStatistic(Statistic.PLAYER_KILLS);
        int deaths = player.getStatistic(Statistic.DEATHS);
        m_Instance.boardObjective.getScore("§a⚔ §r§l" + kills).setScore(1);
        m_Instance.boardObjective.getScore("§c☠ §r§l" + deaths).setScore(0);*/

        int kills = player.getStatistic(Statistic.PLAYER_KILLS);
        int deaths = player.getStatistic(Statistic.DEATHS);

        //m_Instance.boardObjective.getScore("§a⚔ Kills:").setScore(kills);
        //m_Instance.boardObjective.getScore("§c☠ Deaths:").setScore(deaths);
        //player.setScoreboard(m_Instance.scoreboard);
    }

    @EventHandler
    public void onEntityDeath(EntityDeathEvent event) {
        if (!(event.getEntity() instanceof Player)) return; // Optional: only care if victim is a mob

        Player killer = event.getEntity().getKiller();
        if (killer == null) return; // No player killer

        int kills = killer.getStatistic(Statistic.PLAYER_KILLS);

        //m_Instance.boardObjective.getScore("§a⚔ Kills:").setScore(kills);
    }

    @EventHandler
    public void onDeath(PlayerDeathEvent _Event)
    {
        Player player = _Event.getEntity().getPlayer();

        // Update the shared scoreboard below name
        //m_Instance.boardObjective.getScore(player.getName()).setScore(deaths);

        int deaths = player.getStatistic(Statistic.DEATHS);

        //m_Instance.boardObjective.getScore("§c☠ Deaths:").setScore(deaths);
    }
}
