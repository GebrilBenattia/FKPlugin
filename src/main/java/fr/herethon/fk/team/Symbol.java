package fr.herethon.fk.team;

public enum Symbol {
    STAR("★"),
    TRIANGLE("▲"),
    CIRCLE("●"),
    SQUARE("■"),
    DIAMOND("◆"),
    HEART("❤"),
    CLUB("♣"),
    SPADE("♠"),
    CHECK("✔"),
    CROSS("✖"),
    SUN("☀"),
    MOON("☾"),
    SNOWFLAKE("❄"),
    MUSIC_NOTE("♪"),
    LIGHTNING("⚡"),
    INFINITY("∞"),
    PEACE("☮"),
    YIN_YANG("☯"),
    SMILEY("☺"),
    BLACK_STAR("✪"),
    BLACK_DIAMOND("⬥"),
    FLOWER("✿"),
    HOURGLASS("⌛"),
    SKULL("☠"),
    PLANET("☉"),
    TARGET("◎"),
    RING("⦿"),
    SPARKLE("✦"),
    DIAGONAL_CROSS("✕"),
    FOUR_LEAF("☘"),
    MOON_PHASE("☽"),
    CROSSBONES("☠"),
    COMET("☄"),
    HEXAGON("⬢"),
    PENTAGON("⬟"),
    HEX_STAR("✡"),
    CURLY_STAR("✯"),
    SHIELD("🛡"),
    DROP("💧"),
    FIRE("🔥"),
    ICE("❆"),
    CLOUD("☁"),
    PLANCK("ℏ"),
    LIGHT_BULB("💡"),
    GEAR("⚙"),
    TARGET_CIRCLE("◎");

    private final String symbol;

    Symbol(String symbol) {
        this.symbol = symbol;
    }

    public String getSymbol() {
        return symbol;
    }

    public static Symbol fromInput(String input) {
        try {
            return Symbol.valueOf(input.toUpperCase());
        } catch (IllegalArgumentException ignored) {}

        for (Symbol s : values()) {
            if (s.symbol.equals(input)) {
                return s;
            }
        }

        return null;
    }
}
