package fr.herethon.fk.team;

import fr.herethon.fk.player.FKPlayer;

import java.util.Objects;

/**
 * Team manager dedicated to the FK game mode.
 *
 * <p>This class extends the generic {@link GameTeamManager} by binding it
 * to FK-specific player and team types. It provides team-related logic
 * for FK but currently relies entirely on the superclass for behavior.
 */
public class FKTeamManager extends GameTeamManager<FKPlayer, FKTeam> {

    /**
     * Creates a new FKTeamManager instance.
     *
     * <p>This constructor performs no additional configuration beyond
     * the initialization handled by {@link GameTeamManager}.
     */
    public FKTeamManager() {
        super();
    }

    public boolean renameTeam(FKTeam team,  String newName) {
        Objects.requireNonNull(team, "team cannot be null");
        Objects.requireNonNull(newName, "newName cannot be null");

        FKTeam newTeam = new FKTeam(team, newName);

        addTeam(newTeam);
        removeTeam(team);

        return true;
    }
}
