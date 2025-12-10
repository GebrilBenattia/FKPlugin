package fr.herethon.fk.player;

import fr.herethon.fk.team.GameTeam;
import org.bukkit.entity.Player;

/**
 * Base class representing a game-specific player linked to a Bukkit {@link Player}.
 *
 * <p>This class extends {@link CorePlayer} and maintains a transient reference
 * to the Bukkit Player for runtime use (not serialized). Each GamePlayer has a
 * UUID for identification and can belong to a {@link GameTeam}.
 *
 * @param <P> the concrete subclass of GamePlayer
 * @param <T> the concrete subclass of GameTeam associated with this player
 */
public abstract class GamePlayer<P extends GamePlayer<P, T>, T extends GameTeam<P, T>> extends CorePlayer<P, T> {
    /** Transient reference to the Bukkit Player (not serialized). */
    protected final transient Player bukkitPlayer;

    /**
     * Constructs a GamePlayer linked to a Bukkit Player.
     *
     * @param player the Bukkit Player
     */
    public GamePlayer(Player player) {
        super(player.getUniqueId());
        this.bukkitPlayer = player;
    }

    /**
     * Copy constructor.
     *
     * <p>Copies base player data. The UUID is regenerated, but the Bukkit Player
     * reference is copied (transient).
     *
     * @param gamePlayer the GamePlayer to copy
     */
    public GamePlayer(GamePlayer<P, T> gamePlayer) {
        super(gamePlayer);
        this.bukkitPlayer = gamePlayer.bukkitPlayer;
    }

    /** @return the Bukkit Player associated with this GamePlayer */
    public Player getBukkitPlayer() {
        return bukkitPlayer;
    }

    /** {@inheritDoc} */
    @Override
    public String toString() {
        return "GamePlayer{" +
                "uuid=" + uuid +
                ", bukkitPlayer=" + (bukkitPlayer != null ? bukkitPlayer.getName() : "null") +
                '}';
    }
}