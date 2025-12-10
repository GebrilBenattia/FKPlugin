package fr.herethon.fk.listeners;

import fr.herethon.fk.core.FKPlugin;
import fr.herethon.fk.player.FKPlayer;
import fr.herethon.fk.team.FKTeam;
import fr.herethon.fk.utils.ColorMapper;
import org.bukkit.ChatColor;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.AsyncPlayerChatEvent;

public class PlayerSendMessage implements Listener {
    protected FKPlugin fkPlugin;

    public PlayerSendMessage(FKPlugin fkPlugin) {
        this.fkPlugin = fkPlugin;
    }

    @EventHandler
    public void onChat(AsyncPlayerChatEvent event) {
        FKPlayer fkPlayer = fkPlugin.getGameManager().getPlayer(event.getPlayer().getName());
        FKTeam team = fkPlayer.getTeam();

        // Team color + symbol
        String color = ColorMapper.toChatColor(team.getColor()).toString();
        String symbol = team.getSymbol();  // Already Unicode
        String playerName = event.getPlayer().getName();

        // Build your custom format
        String format = color + symbol + " " + playerName + " %2$s";

        System.out.println("Chat event fired!");

    /*
       IMPORTANT:
       setFormat expects a printf-style format:
           %1$s = player name
           %2$s = message
    */

        event.setFormat(format);
    }
}
