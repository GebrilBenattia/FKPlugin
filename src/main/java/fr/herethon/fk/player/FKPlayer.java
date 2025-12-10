package fr.herethon.fk.player;

import fr.herethon.fk.team.FKTeam;
import org.bukkit.entity.Player;

/**
 * FallenKingdom-specific player.
 *
 * <p>Concrete implementation of {@link GamePlayer} for the FallenKingdom mini-game.
 * Each FKPlayer is associated with a Bukkit {@link Player}, has a unique UUID,
 * and can belong to an {@link FKTeam}. This class allows mini-game specific
 * behavior and runtime interactions with the Bukkit API.
 */
public class FKPlayer extends GamePlayer<FKPlayer, FKTeam> {

    /**
     * Constructs a FKPlayer linked to a Bukkit Player.
     *
     * @param player the Bukkit Player
     */
    public FKPlayer(Player player) {
        super(player);
    }

    /**
     * Copy constructor.
     *
     * <p>Creates a new FKPlayer instance copying the base GamePlayer data.
     * The new instance receives a fresh UUID but retains the same Bukkit Player reference.
     *
     * @param fkPlayer the FKPlayer to copy
     */
    public FKPlayer(FKPlayer fkPlayer) {
        super(fkPlayer);
    }
}