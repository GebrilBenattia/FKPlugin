package fr.herethon.fk.team;

import fr.herethon.fk.player.GamePlayer;
import fr.herethon.fk.utils.ColorMapper;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.scoreboard.Scoreboard;
import org.bukkit.scoreboard.Team;

import java.awt.Color;
import java.util.Collection;

/**
 * Base class representing a game-specific team containing {@link GamePlayer} members.
 *
 * <p>This class extends {@link CoreTeam} and maintains a transient reference
 * to a Bukkit {@link Team} on a {@link Scoreboard} (not serialized). Each team
 * has a UUID for identification and a set of members of type {@code P}.
 *
 * @param <P> the concrete subclass of GamePlayer associated with this team
 * @param <T> the concrete subclass of GameTeam
 */
public abstract class GameTeam<P extends GamePlayer<P, T>, T extends GameTeam<P, T>> extends CoreTeam<P, T> {
    /** Transient reference to the Bukkit scoreboard Team (not serialized). */
    protected transient Team scoreboardTeam;

    /**
     * Constructs a GameTeam and registers it on the given scoreboard if absent.
     *
     * @param name       the team name
     * @param color      the team color
     * @param symbol     the team symbol
     * @param scoreboard the Bukkit scoreboard
     */
    public GameTeam(String name, Color color, String symbol, Scoreboard scoreboard) {
        super(name, color, symbol);

        this.scoreboardTeam = scoreboard.getTeam(name);
        if (this.scoreboardTeam == null) {
            this.scoreboardTeam = scoreboard.registerNewTeam(name);
        }
    }

    /**
     * Copy constructor.
     *
     * <p>Copies base team data. Registers the team on the scoreboard if absent.
     *
     * @param gameTeam the GameTeam to copy
     */
    public GameTeam(GameTeam<P, T> gameTeam) {
        super(gameTeam);

        Scoreboard scoreboard = gameTeam.scoreboardTeam != null ? gameTeam.scoreboardTeam.getScoreboard() : null;
        if (scoreboard != null) {
            this.scoreboardTeam = scoreboard.getTeam(rawName);
            if (this.scoreboardTeam == null) {
                this.scoreboardTeam = scoreboard.registerNewTeam(rawName);
            }
        }
    }

    public GameTeam(GameTeam<P, T> gameTeam, String newName) {
        super(gameTeam, newName);

        Scoreboard scoreboard = gameTeam.scoreboardTeam != null ? gameTeam.scoreboardTeam.getScoreboard() : null;
        if (scoreboard != null) {
            this.scoreboardTeam = scoreboard.getTeam(rawName);
            if (this.scoreboardTeam == null) {
                this.scoreboardTeam = scoreboard.registerNewTeam(rawName);
            }
        }
    }

    @Override
    public boolean addMember(P player) {
        boolean added = super.addMember(player);
        if (added) {
            applyVisuals(player);
            if (scoreboardTeam != null) {
                scoreboardTeam.addEntry(player.getBukkitPlayer().getName());
            }
        }
        return added;
    }

    @Override
    public boolean removeMember(P player) {
        boolean removed = super.removeMember(player);
        if (removed && scoreboardTeam != null) {
            scoreboardTeam.removeEntry(player.getBukkitPlayer().getName());
            resetVisuals(player);
        }
        return removed;
    }

    @Override
    public void addMembers(Collection<P> players) {
        super.addMembers(players);
        for (P player : players) {
            if (scoreboardTeam != null && player != null) {
                scoreboardTeam.addEntry(player.getBukkitPlayer().getName());
                applyVisuals(player);
            }
        }
    }

    @Override
    public void removeMembers(Collection<P> players) {
        super.removeMembers(players);
        for (P player : players) {
            if (scoreboardTeam != null && player != null) {
                scoreboardTeam.removeEntry(player.getBukkitPlayer().getName());
                resetVisuals(player);
            }
        }
    }

    @Override
    public void setMembers(Collection<P> members) {
        super.setMembers(members);

        if (scoreboardTeam == null) return;

        scoreboardTeam.getEntries().forEach(scoreboardTeam::removeEntry);

        for (P player : members) {
            if (player != null) {
                scoreboardTeam.addEntry(player.getBukkitPlayer().getName());
                applyVisuals(player);
            }
        }
    }

    @Override
    public void clearMembers() {
        for (P player : members) {
            if (scoreboardTeam != null) {
                scoreboardTeam.removeEntry(player.getBukkitPlayer().getName());
            }
            resetVisuals(player);
        }
        super.clearMembers();
    }

    /** @return the Bukkit Team associated with this GameTeam */
    public Team getScoreboardTeam() {
        return scoreboardTeam;
    }

    public String getFormattedName(P player) {
        return ColorMapper.toChatColor(getColor()) + getSymbol() + " " + player.getBukkitPlayer().getName();
    }

    public String getUnFormattedName(P player) {
        return ChatColor.WHITE + player.getBukkitPlayer().getName();
    }

    public void applyVisuals(P player) {
        Player bp = player.getBukkitPlayer();

        if (scoreboardTeam != null) {
            scoreboardTeam.addEntry(bp.getName());
            scoreboardTeam.setColor(ColorMapper.toChatColor(getColor()));
            scoreboardTeam.setPrefix(ColorMapper.toChatColor(getColor()) + getSymbol() + " ");
        }

        String formatted = getFormattedName(player);
        bp.setDisplayName(formatted);
        bp.setPlayerListName(formatted);
    }

    public void resetVisuals(P player) {
        Player bp = player.getBukkitPlayer();

        if (scoreboardTeam != null) {
            scoreboardTeam.removeEntry(bp.getName());
        }

        String formatted = getUnFormattedName(player);
        bp.setDisplayName(formatted);
        bp.setPlayerListName(formatted);
    }

    /**
     * Sets the Bukkit {@link Team} instance associated with this {@code GameTeam}.
     *
     * <p>This method allows reassigning or injecting a scoreboard team reference,
     * for example when restoring teams from a saved state or synchronizing with
     * a different {@link org.bukkit.scoreboard.Scoreboard}.
     *
     * @param scoreboardTeam the Bukkit {@link Team} to associate with this GameTeam; can be null
     */
    public void setScoreboardTeam(Team scoreboardTeam) {
        this.scoreboardTeam = scoreboardTeam;
    }

    public void setFriendlyFire(boolean friendlyFire) {
        scoreboardTeam.setAllowFriendlyFire(friendlyFire);
    }

    public void setCanSeeFriendlyInvisible(boolean visible) {
        scoreboardTeam.setCanSeeFriendlyInvisibles(visible);
    }

    public void setColor(ChatColor color) {
        setColor(ColorMapper.toColor(color));
        scoreboardTeam.setColor(color);
    }

    /** {@inheritDoc} */
    @Override
    public String toString() {
        return "GameTeam{" +
                "uuid=" + uuid +
                ", name='" + rawName + '\'' +
                ", color=" + color +
                ", symbol=" + symbol +
                ", members=" + members.size() +
                ", scoreboardTeam=" + (scoreboardTeam != null ? scoreboardTeam.getName() : "null") +
                '}';
    }
}