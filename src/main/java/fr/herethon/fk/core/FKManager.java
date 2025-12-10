package fr.herethon.fk.core;

import fr.herethon.fk.player.FKPlayer;
import fr.herethon.fk.team.FKTeam;
import fr.herethon.fk.team.FKTeamManager;

/**
 * Central manager for the FK game mode.
 *
 * <p>This class extends the generic {@link GameManager} to bind it to
 * FK-specific team, player, and team manager types. It provides the
 * core logical container used by the FK plugin to coordinate teams,
 * players, and game state.
 */
public class FKManager extends GameManager<FKTeamManager, FKPlayer, FKTeam> {

    /**
     * Creates a new FKManager with the specified FK team manager.
     *
     * @param teamManager the FK-specific team manager instance; must not be null
     */
    public FKManager(FKTeamManager teamManager) {
        super(teamManager);
    }
}
