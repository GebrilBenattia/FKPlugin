package fr.herethon.fk.core;

import fr.herethon.fk.player.GamePlayer;
import fr.herethon.fk.team.GameTeam;
import fr.herethon.fk.team.GameTeamManager;
import org.bukkit.plugin.java.JavaPlugin;
import org.jetbrains.annotations.NotNull;

/**
 * Base class for all game-mode plugins.
 *
 * <p>This abstract plugin binds the Bukkit {@link JavaPlugin} lifecycle
 * to a generic game management system built around customizable managers,
 * players, and teams. Concrete game plugins should extend this class and
 * specify their own implementations of {@link GameManager},
 * {@link GameTeamManager}, {@link GamePlayer}, and {@link GameTeam}.
 *
 * <p>The plugin automatically handles:
 * <ul>
 *   <li>Saving the default configuration on startup</li>
 *   <li>Printing startup and shutdown debug messages</li>
 * </ul>
 *
 * @param <GM> the type of game manager used by the plugin
 * @param <TM> the type of team manager used by the game manager
 * @param <P>  the type of player implementation used in the game
 * @param <T>  the type of team implementation used in the game
 */
public abstract class GamePlugin<GM extends GameManager<TM, P, T>, TM extends GameTeamManager<P, T>, P extends GamePlayer<P, T>, T extends GameTeam<P, T>> extends JavaPlugin {

    /**
     * The main game manager instance used by the plugin.
     *
     * <p>Concrete implementations are responsible for instantiating
     * and assigning this field during plugin initialization.
     */
    protected GM gameManager;

    /**
     * Called when the plugin is enabled.
     *
     * <p>This implementation saves the default configuration and prints
     * a formatted startup message. Subclasses overriding this method
     * should call {@code super.onEnable()} to preserve this behavior.
     */
    @Override
    public void onEnable() {
        super.onEnable();

        // Save plugin's default configuration.
        saveDefaultConfig();
        // Print debug message on server initialization.
        System.out.println("\u001B[32m" + "[START] Game Plugin Started !" + "\u001B[0m");
    }

    /**
     * Called when the plugin is disabled.
     *
     * <p>This implementation prints a formatted shutdown message.
     * Subclasses overriding this method should call
     * {@code super.onDisable()} to preserve this behavior.
     */
    @Override
    public void onDisable() {
        // Print debug message on server shutdown.
        System.out.println("\u001B[31m" + "[STOP] Game Plugin Shut down!" + "\u001B[0m");
    }

    @NotNull
    public GM getGameManager() { return this.gameManager; }
}
