package fr.herethon.fk.team;

import fr.herethon.fk.player.CorePlayer;
import org.jetbrains.annotations.Nullable;

import java.awt.*;
import java.nio.charset.StandardCharsets;
import java.util.*;

/**
 * Abstract base manager for teams in any game.
 *
 * @param <P> CorePlayer type
 * @param <T> CoreTeam type
 */
public abstract class CoreTeamManager<P extends CorePlayer<P, T>, T extends CoreTeam<P, T>> {

    /** Map of teams by UUID */
    protected final HashMap<UUID, T> teamsById = new HashMap<>();

    /**
     * Creates a new CoreTeamManager with empty team registries.
     *
     * <p>This constructor initializes the internal maps used to store teams
     * by their UUID and by name.
     */
    public CoreTeamManager() {
    }

    /**
     * Adds a team to the manager.
     *
     * @param team the team to add
     * @return true if the team was added, false if a team with the same UUID already exists
     */
    public boolean addTeam(T team) {
        Objects.requireNonNull(team, "Team cannot be null");
        if (teamsById.containsKey(team.getID())) return false;

        teamsById.put(team.getID(), team);
        return true;
    }

    /**
     * Removes a team from the manager.
     *
     * @param team the team to remove
     * @return true if removed
     */
    public boolean removeTeam(T team) {
        Objects.requireNonNull(team, "Team cannot be null");
        if (!teamsById.containsKey(team.getID())) return false;
        team.clearMembers();
        return teamsById.remove(team.getID()) != null;
    }

    /**
     * Adds a player to a team.
     *
     * @param player the player to add
     * @param team   the team to join
     * @return true if added
     */
    public boolean addPlayerToTeam(P player, T team) {
        Objects.requireNonNull(player, "Player cannot be null");
        Objects.requireNonNull(team, "Team cannot be null");

        if (player.getTeam() != null) {
            removePlayerFromTeam(player);
        }

        boolean added = team.addMember(player);
        if (added) {
            player.setTeam(team);
        }
        return added;
    }

    /**
     * Removes a player from their team.
     *
     * @param player the player to remove
     * @return true if removed
     */
    public boolean removePlayerFromTeam(P player) {
        Objects.requireNonNull(player, "Player cannot be null");
        T team = player.getTeam();
        if (team == null) return false;

        boolean removed = team.removeMember(player);
        if (removed) {
            player.setTeam(null);
        }
        return removed;
    }

    /**
     * Moves a player to a new team.
     *
     * <p>If the player is already in a different team, they are first removed from that team.
     * The player is then added to the specified new team and the team visuals are applied automatically.
     *
     * @param player  the player to move; must not be null
     * @param newTeam the team the player will join; must not be null
     * @return true if the player was successfully added to the new team
     */
    public boolean changePlayerTeam(P player, T newTeam) {
        Objects.requireNonNull(player, "Player cannot be null");
        Objects.requireNonNull(newTeam, "Team cannot be null");
        return addPlayerToTeam(player, newTeam);
    }

    /** Finds a team by UUID */
    public @Nullable T getTeam(UUID id) {
        return teamsById.get(id);
    }

    /** Finds a team by name */
    public @Nullable T getTeam(String name) {
        return teamsById.get(UUID.nameUUIDFromBytes(name.toLowerCase(Locale.ROOT).getBytes(StandardCharsets.UTF_8)));
    }

    /** @return all managed teams */
    public Collection<T> getTeams() {
        return Collections.unmodifiableCollection(teamsById.values());
    }

    /** Clears all teams */
    public void clear() {
        for (T team : teamsById.values()){
            team.clearMembers();
        }

        teamsById.clear();
    }
}
