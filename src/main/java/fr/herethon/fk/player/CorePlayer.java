package fr.herethon.fk.player;

import fr.herethon.fk.team.CoreTeam;

import java.util.Objects;
import java.util.UUID;

/**
 * Base class representing a player in a game.
 *
 * <p>This abstract class uses a recursive generic pattern to link a player
 * with its specific team type. Each player has a unique UUID for identification,
 * equality, and hashing. A player can optionally belong to a team of type {@code T}.
 *
 * @param <P> the concrete subclass of CorePlayer
 * @param <T> the concrete subclass of CoreTeam associated with this player
 */
public abstract class CorePlayer<P extends CorePlayer<P, T>, T extends CoreTeam<P, T>> {
    /** Unique identifier for the player. */
    protected final UUID uuid;

    /** The team this player belongs to; can be null. */
    protected T team;

    /**
     * Default constructor generates a new random UUID for the player and sets team to null.
     */
    public CorePlayer() {
        this.uuid = UUID.randomUUID();
        this.team = null;
    }

    /**
     * Constructs a player with the given UUID and no team.
     *
     * @param uuid the UUID of the player
     */
    public CorePlayer(UUID uuid) {
        this.uuid = uuid;
        this.team = null;
    }

    /**
     * Constructs a player with the given UUID and associated team.
     *
     * @param uuid the UUID of the player
     * @param team the team this player belongs to; can be null
     */
    public CorePlayer(UUID uuid, T team) {
        this.uuid = uuid;
        this.team = team;
    }

    /**
     * Copy constructor creates a new player with a fresh UUID.
     *
     * <p>The team reference is copied from the given player, but the UUID is unique.
     *
     * @param player the player to copy
     */
    public CorePlayer(CorePlayer<P,T> player) {
        this.uuid = player.uuid;
        this.team = player.team;
    }

    /**
     * Returns the UUID of the player.
     *
     * @return the UUID
     */
    public UUID getID() {
        return uuid;
    }

    /**
     * Returns the team this player belongs to.
     *
     * @return the team, or null if the player has no team
     */
    public T getTeam() {
        return team;
    }

    /**
     * Sets the team of this player.
     *
     * @param team the team to assign; can be null
     */
    public void setTeam(T team) {
        this.team = team;
    }

    /**
     * Compares this player with another object for equality.
     *
     * <p>Two players are considered equal if they share the same UUID.
     *
     * @param obj the object to compare with
     * @return true if the given object is a BasePlayer with the same UUID, false otherwise
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof CorePlayer<?,?> other)) return false;
        return uuid.equals(other.uuid);
    }

    /**
     * Returns a hash code value for the player.
     *
     * <p>The hash code is computed based on the UUID.
     *
     * @return the hash code
     */
    @Override
    public int hashCode() {
        return Objects.hash(uuid);
    }

    /**
     * Returns a string representation of the player.
     *
     * <p>Includes the UUID and does not print the team to avoid cyclic references.
     *
     * @return a string describing this player
     */
    @Override
    public String toString() {
        return "BasePlayer{" +
                "uuid=" + uuid +
                '}';
    }
}