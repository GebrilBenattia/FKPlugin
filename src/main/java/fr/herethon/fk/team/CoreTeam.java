package fr.herethon.fk.team;

import fr.herethon.fk.player.CorePlayer;

import java.awt.Color;
import java.nio.charset.StandardCharsets;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Base class representing a team in any game.
 *
 * <p>This abstract class uses a recursive generic pattern to link a team
 * with its specific player type. Each team has a unique UUID for identification,
 * equality, and hashing. A team maintains a set of members of type {@code P}.
 *
 * @param <P> the concrete subclass of CorePlayer associated with this team
 * @param <T> the concrete subclass of CoreTeam
 */
public abstract class CoreTeam<P extends CorePlayer<P, T>, T extends CoreTeam<P, T>> {
    /** Unique identifier for the team. */
    protected UUID uuid;

    /** Name of the team. */
    protected String rawName;

    /** Name of the team. */
    protected String idName;

    /** Color of the team. */
    protected Color color;

    /** Symbol of the team. */
    protected String symbol;

    /** Set of team members. */
    protected Set<P> members;

    // --------------------
    // Set implementation notes:
    // HashSet → fastest, unordered, ideal for membership checks
    // LinkedHashSet → predictable order (great if join order matters)
    // TreeSet → sorted logic (useful only if you plan to rank members)
    // --------------------

    /**
     * Creates a new team with no members.
     *
     * @param name the team's name; must not be null
     * @param color the team's color; must not be null
     * @param symbol the team's symbol; must not be null
     */
    public CoreTeam(String name, Color color, String symbol) {
        this.rawName = Objects.requireNonNull(name, "Team name cannot be null");
        this.idName = name.toLowerCase(Locale.ROOT);
        this.uuid = UUID.nameUUIDFromBytes(idName.getBytes(StandardCharsets.UTF_8));
        this.color = Objects.requireNonNull(color, "Team color cannot be null");
        this.symbol = Objects.requireNonNull(symbol, "Team symbol cannot be null");
        this.members = new HashSet<>();
    }

    /**
     * Creates a new team with the given initial members.
     *
     * @param name the team's name; must not be null
     * @param color the team's color; must not be null
     * @param symbol the team's symbol; must not be null
     * @param members initial members; must not be null
     */
    public CoreTeam(String name, Color color, String symbol, Collection<P> members) {
        this.rawName = Objects.requireNonNull(name, "Team name cannot be null");
        this.idName = name.toLowerCase(Locale.ROOT);
        this.uuid = UUID.nameUUIDFromBytes(idName.getBytes(StandardCharsets.UTF_8));
        this.color = Objects.requireNonNull(color, "Team color cannot be null");
        this.symbol = Objects.requireNonNull(symbol, "Team symbol cannot be null");
        this.members = new HashSet<>(Objects.requireNonNull(members, "Members collection cannot be null"));
    }

    /**
     * Copy constructor.
     *
     * <p>The new team has a unique UUID, but copies the name, color, symbol, and member set.
     *
     * @param other the team to copy
     */
    public CoreTeam(CoreTeam<P, T> other) {
        Objects.requireNonNull(other, "Other team cannot be null");
        this.rawName = Objects.requireNonNull(other.rawName, "Team rawName cannot be null");
        this.idName = Objects.requireNonNull(other.rawName, "Team idName cannot be null");
        this.uuid = Objects.requireNonNull(other.uuid, "Team uuid cannot be null");
        this.color = Objects.requireNonNull(other.color, "Team color cannot be null");
        this.symbol = Objects.requireNonNull(other.symbol, "Team symbol cannot be null");
        this.members = new HashSet<>(other.members);
    }

    /**
     * Copy constructor.
     *
     * <p>The new team has a unique UUID, but copies the name, color, symbol, and member set.
     *
     * @param other the team to copy
     */
    public CoreTeam(CoreTeam<P, T> other, String newName) {
        Objects.requireNonNull(other, "Other team cannot be null");
        this.rawName = Objects.requireNonNull(newName, "Team rawName cannot be null");
        this.idName = rawName.toLowerCase(Locale.ROOT);
        this.uuid = UUID.nameUUIDFromBytes(idName.getBytes(StandardCharsets.UTF_8));
        this.color = Objects.requireNonNull(other.color, "Team color cannot be null");
        this.symbol = Objects.requireNonNull(other.symbol, "Team symbol cannot be null");
        this.members = new HashSet<>(other.members);
    }

    /** @return the UUID of the team */
    public UUID getID() {
        return uuid;
    }

    /** @return the name of the team */
    public String getRawName() {
        return rawName;
    }

    /** @return the name of the team */
    public String getIDName() {
        return idName;
    }

    /** @return the color of the team */
    public Color getColor() {
        return color;
    }

    /** @return the symbol of the team */
    public String getSymbol() {
        return symbol;
    }

    /** @return an unmodifiable set of the team's members */
    public Set<P> getMembers() {
        return Set.copyOf(members);
    }

    /** @param color the new color; must not be null */
    public void setColor(Color color) {
        this.color = Objects.requireNonNull(color, "Color cannot be null");
    }

    /** @param symbol the new symbol; must not be null */
    public void setSymbol(String symbol) {
        this.symbol = Objects.requireNonNull(symbol, "Symbol cannot be null");
    }

    /** @param members the new set of members; must not be null */
    public void setMembers(Collection<P> members) {
        Objects.requireNonNull(members, "Members collection cannot be null");
        this.members = Set.copyOf(members);
    }

    /** Adds a member to the team. */
    public boolean addMember(P player) {
        Objects.requireNonNull(player, "Player cannot be null");
        return members.add(player);
    }

    /** Removes a member from the team. */
    public boolean removeMember(P player) {
        Objects.requireNonNull(player, "Player cannot be null");
        return members.remove(player);
    }

    /** Adds multiple members to the team. Duplicates and nulls are ignored. */
    public void addMembers(Collection<P> players) {
        Objects.requireNonNull(players, "Player collection cannot be null");
        Set<P> toAdd = players.stream().filter(Objects::nonNull).collect(Collectors.toSet());
        members.addAll(toAdd);
    }

    /** Removes multiple members from the team. Nulls are ignored. */
    public void removeMembers(Collection<P> players) {
        Objects.requireNonNull(players, "Player collection cannot be null");
        Set<P> toRemove = players.stream().filter(Objects::nonNull).collect(Collectors.toSet());
        members.removeAll(toRemove);
    }

    /** Clears all members from the team. */
    public void clearMembers() {
        members.clear();
    }

    /** @return true if the given player is a member of this team */
    public boolean isMember(P player) {
        Objects.requireNonNull(player, "Player cannot be null");
        return members.contains(player);
    }

    /** @return the number of members in the team */
    public int memberCount() {
        return members.size();
    }

    /**
     * Returns a string representation of the team.
     *
     * <p>Includes UUID, name, color, symbol, and member count.
     * Does not print full member objects to avoid cyclic references.
     */
    @Override
    public String toString() {
        return "CoreTeam{" +
                "uuid=" + uuid +
                ", name='" + rawName + '\'' +
                ", color=" + color +
                ", symbol=" + symbol +
                ", members=" + members.size() +
                '}';
    }

    /** Equality is based on UUID. */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof CoreTeam<?, ?> other)) return false;
        return uuid.equals(other.uuid);
    }

    /** Hash code is based on UUID. */
    @Override
    public int hashCode() {
        return Objects.hash(uuid);
    }
}