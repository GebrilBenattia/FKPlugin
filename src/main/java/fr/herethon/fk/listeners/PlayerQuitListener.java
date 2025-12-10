package fr.herethon.fk.listeners;

import fr.herethon.fk.core.FKPlugin;
import fr.herethon.fk.player.FKPlayer;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerQuitEvent;

public record PlayerQuitListener(FKPlugin plugin) implements Listener {

    @EventHandler
    public void onJoin(PlayerQuitEvent event) {
        plugin.getGameManager().removePlayer(event.getPlayer().getName());
    }
}
