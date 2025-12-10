package fr.herethon.fk.core;

import fr.herethon.fk.commands.FKTeamCommand;
import fr.herethon.fk.listeners.PlayerJoinListener;
import fr.herethon.fk.listeners.PlayerSendMessage;
import fr.herethon.fk.player.FKPlayer;
import fr.herethon.fk.team.FKTeam;
import fr.herethon.fk.team.FKTeamManager;
import org.bukkit.Bukkit;

import java.util.Objects;

/**
 * Primary plugin class for the FK (Fallen Kingdoms) game mode.
 *
 * <p>This class connects the FK-specific logic with the generic plugin
 * infrastructure provided by {@link GamePlugin}. It binds the framework's
 * generic game components—managers, players, and teams—to their
 * FK-specific implementations:
 *
 * <ul>
 *     <li>{@link FKManager} — main FK game manager</li>
 *     <li>{@link FKTeamManager} — FK team manager</li>
 *     <li>{@link FKPlayer} — FK player model</li>
 *     <li>{@link FKTeam} — FK team model</li>
 * </ul>
 *
 * <p>Unless additional behavior is added, lifecycle processing (startup,
 * shutdown, configuration handling, etc.) is entirely delegated to
 * {@link GamePlugin}.
 */
public class FKPlugin extends GamePlugin<FKManager, FKTeamManager, FKPlayer, FKTeam> {

    /**
     * Called when the plugin is enabled.
     *
     * <p>This implementation currently relies on the default behavior
     * defined in {@link GamePlugin}, which includes:
     * <ul>
     *     <li>Saving the default configuration</li>
     *     <li>Printing a formatted startup message</li>
     * </ul>
     *
     * <p>Additional FK-specific initialization may be added here later.
     */
    @Override
    public void onEnable() {
        super.onEnable();

        this.gameManager = new FKManager(new FKTeamManager());

        Objects.requireNonNull(getCommand("fkteam")).setExecutor(new FKTeamCommand(this));

        Bukkit.getPluginManager().registerEvents(new PlayerJoinListener(this), this);
        Bukkit.getPluginManager().registerEvents(new PlayerSendMessage(this), this);
    }

    /**
     * Called when the plugin is disabled.
     *
     * <p>This implementation delegates shutdown handling to the superclass,
     * which prints a formatted shutdown message. FK-specific cleanup may be
     * added here if needed in the future.
     */
    @Override
    public void onDisable() {
        super.onDisable();
    }
}
