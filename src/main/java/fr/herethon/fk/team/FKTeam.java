package fr.herethon.fk.team;

import fr.herethon.fk.player.FKPlayer;
import org.bukkit.scoreboard.Scoreboard;

import java.awt.Color;

/**
 * FallenKingdom-specific team.
 *
 * <p>Concrete implementation of {@link GameTeam} for the FallenKingdom mini-game.
 * This team stores {@link FKPlayer} members and is linked to a Bukkit {@link Scoreboard} team.
 */
public class FKTeam extends GameTeam<FKPlayer, FKTeam> {

    /**
     * Constructs a new FallenKingdom team.
     *
     * @param name       the name of the team; must not be null
     * @param color      the color of the team; must not be null
     * @param symbol     the symbol representing the team; must not be null
     * @param scoreboard the Bukkit {@link Scoreboard} used to register this team; must not be null
     * @throws NullPointerException if any argument is null
     */
    public FKTeam(String name, Color color, String symbol, Scoreboard scoreboard) {
        super(name, color, symbol, scoreboard);
    }

    public FKTeam(FKTeam fkTeam) {
        super(fkTeam);
    }

    public FKTeam(FKTeam fkTeam, String newName) {
        super(fkTeam, newName);
    }
}