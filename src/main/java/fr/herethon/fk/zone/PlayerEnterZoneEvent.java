package fr.herethon.fk.zone;

import org.bukkit.entity.Player;
import org.bukkit.event.HandlerList;
import org.bukkit.event.player.PlayerEvent;
import org.jetbrains.annotations.NotNull;

public class PlayerEnterZoneEvent extends PlayerEvent {
    private static final HandlerList handlers = new HandlerList();
    private final Zone zone;

    public PlayerEnterZoneEvent(@NotNull Player who, Zone enteredZone) {
        super(who);
        this.zone = enteredZone;
    }

    public @NotNull Zone getZone() {
        return zone;
    }

    @NotNull
    public HandlerList getHandlers() { return handlers; }

    @NotNull
    public static HandlerList getHandlerList() { return handlers; }
}
