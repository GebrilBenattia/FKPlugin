package fr.herethon.fk.team;

import fr.herethon.fk.player.GamePlayer;

import java.util.Objects;

/**
 * Abstract manager for GameTeams, adding runtime logic for visuals.
 *
 * @param <P> GamePlayer type
 * @param <T> GameTeam type
 */
public abstract class GameTeamManager<P extends GamePlayer<P, T>, T extends GameTeam<P, T>> extends CoreTeamManager<P, T> {

    /**
     * Creates a new GameTeamManager.
     *
     * <p>This simply calls the CoreTeamManager constructor and performs
     * no additional initialization.
     */
    public GameTeamManager() {
        super();
    }

    @Override
    public boolean removeTeam(T team) {
        Objects.requireNonNull(team, "Team cannot be null");
        if (!teamsById.containsKey(team.getID())) return false;

        team.clearMembers();

        team.scoreboardTeam.unregister();
        return teamsById.remove(team.getID()) != null;
    }

    /**
     * Adds a player to a team.
     * Applies team visuals automatically.
     *
     * @param player the player to add
     * @param team   the team to join
     * @return true if added
     */
    @Override
    public boolean addPlayerToTeam(P player, T team) {
        Objects.requireNonNull(player, "Player cannot be null");
        Objects.requireNonNull(team, "Team cannot be null");

        if (player.getTeam() != null) {
            removePlayerFromTeam(player);
        }

        boolean added = team.addMember(player);
        if (added) {
            player.setTeam(team);
            team.applyVisuals(player);
        }
        return added;
    }

    /**
     * Removes a player from their team.
     * Resets visuals.
     *
     * @param player the player to remove
     * @return true if removed
     */
    @Override
    public boolean removePlayerFromTeam(P player) {
        Objects.requireNonNull(player, "Player cannot be null");
        T team = player.getTeam();
        if (team == null) return false;

        boolean removed = team.removeMember(player);
        if (removed) {
            team.resetVisuals(player);
            player.setTeam(null);
        }
        return removed;
    }

    /**
     * Sends a message to all players in all teams managed by this manager.
     *
     * <p>This method iterates over every team and every member, sending the message
     * to their Bukkit Player instance.
     *
     * @param message the message to broadcast; must not be null
     */
    public void broadcast(String message) {
        for (T team : getTeams()) {
            for (P player : team.getMembers()) {
                player.getBukkitPlayer().sendMessage(message);
            }
        }
    }

    /**
     * Sends a message to all players in the specified team.
     *
     * <p>This method iterates over the members of the given team, sending the message
     * to their Bukkit Player instance.
     *
     * @param team    the team whose members will receive the message; must not be null
     * @param message the message to broadcast; must not be null
     */
    public void broadcastToTeam(T team, String message) {
        Objects.requireNonNull(team, "Team cannot be null");

        for (P player : team.getMembers()) {
            player.getBukkitPlayer().sendMessage(message);
        }
    }
}