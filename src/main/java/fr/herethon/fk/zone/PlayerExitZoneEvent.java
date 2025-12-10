package fr.herethon.fk.zone;

import org.bukkit.entity.Player;
import org.bukkit.event.HandlerList;
import org.bukkit.event.player.PlayerEvent;
import org.jetbrains.annotations.NotNull;

public class PlayerExitZoneEvent extends PlayerEvent {
    private static final HandlerList handlers = new HandlerList();
    private final Zone zone;

    public PlayerExitZoneEvent(@NotNull Player who, Zone quittedZone) {
        super(who);
        this.zone = quittedZone;
    }

    public @NotNull Zone getZone() {
        return zone;
    }

    @NotNull
    public HandlerList getHandlers() { return handlers; }

    @NotNull
    public static HandlerList getHandlerList() { return handlers; }
}
