package fr.herethon.fk.core;

import fr.herethon.fk.player.FKPlayer;
import fr.herethon.fk.team.GameTeamManager;
import fr.herethon.fk.player.GamePlayer;
import fr.herethon.fk.team.GameTeam;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Objects;
import java.util.UUID;

/**
 * Base class for any game mode manager.
 *
 * <p>This class provides access to a {@link GameTeamManager} that handles
 * all team-related logic (creation, membership, visuals, communication, ...).
 *
 * <p>It is generic so that each game mode may supply its own concrete
 * TeamManager, GamePlayer, and GameTeam implementations.
 *
 * @param <TM> the type of team manager used by this game mode
 * @param <P>  the type of player used by this game mode
 * @param <T>  the type of team used by this game mode
 */
public abstract class GameManager<TM extends GameTeamManager<P, T>, P extends GamePlayer<P, T>, T extends GameTeam<P, T>> {

    /** The team manager used for handling all team-related operations. */
    protected final TM teamManager;
    protected final HashMap<UUID, P> playersByID =  new HashMap<>();
    protected final HashMap<String, P> playersByName =  new HashMap<>();

    /**
     * Creates a new GameManager using the provided team manager instance.
     *
     * @param teamManager the team manager to use; must not be null
     */
    public GameManager(TM teamManager) {
        Objects.requireNonNull(teamManager, "teamManager must not be null");
        this.teamManager = teamManager;
    }

    public TM getTeamManager() { return teamManager; }

    public void addPlayer(P player) {
        playersByID.put(player.getBukkitPlayer().getUniqueId(), player);
        playersByName.put(player.getBukkitPlayer().getName(), player);
    }

    public P getPlayer(String name) {
        return playersByName.get(name);
    }

    public void removePlayer(String name) {
        P player = playersByName.get(name);
        playersByID.remove(player.getBukkitPlayer().getUniqueId());
        playersByName.remove(name);
    }
}
