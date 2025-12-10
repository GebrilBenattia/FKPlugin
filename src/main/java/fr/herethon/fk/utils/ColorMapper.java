package fr.herethon.fk.utils;

import org.bukkit.ChatColor;
import java.awt.Color;

/**
 * Utility class for converting between {@link java.awt.Color}, {@link org.bukkit.Color}, and {@link ChatColor}.
 */
public final class ColorMapper {

    private ColorMapper() {} // Prevent instantiation

    public static Color parse(String input) {
        if (input == null) return Color.WHITE;

        input = input.trim().toUpperCase();

        // 1) Try ChatColor name
        try {
            ChatColor cc = ChatColor.valueOf(input);
            return toColor(cc);
        } catch (Exception ignored) {}

        // 2) Try hex color (#RRGGBB or RRGGBB)
        if (input.matches("#?[0-9A-F]{6}")) {
            if (input.startsWith("#")) input = input.substring(1);
            return new Color(Integer.parseInt(input, 16));
        }

        // 3) Unknown color → return null or throw
        return null;
    }

    // ==========================
    // java.awt.Color → others
    // ==========================

    /**
     * Maps a java.awt.Color to the nearest ChatColor.
     */
    public static ChatColor toChatColor(Color color) {
        if (color == null) return ChatColor.WHITE;

        ChatColor nearest = ChatColor.WHITE;
        double nearestDist = Double.MAX_VALUE;

        for (ChatColor cc : ChatColor.values()) {
            if (!cc.isColor()) continue; // Skip formatting codes

            java.awt.Color awt = toColor(cc);
            if (awt == null) continue;

            double dist = colorDistance(color, awt);
            if (dist < nearestDist) {
                nearestDist = dist;
                nearest = cc;
            }
        }

        return nearest;
    }

    /**
     * Returns the RGB distance between two colors.
     */
    private static double colorDistance(Color c1, Color c2) {
        int r = c1.getRed() - c2.getRed();
        int g = c1.getGreen() - c2.getGreen();
        int b = c1.getBlue() - c2.getBlue();
        return r * r + g * g + b * b;
    }

    /** Converts a {@link java.awt.Color} to a Bukkit Color. */
    public static org.bukkit.Color toBukkitColor(Color color) {
        if (color == null) return org.bukkit.Color.WHITE;
        return org.bukkit.Color.fromRGB(color.getRed(), color.getGreen(), color.getBlue());
    }

    // ==========================
    // ChatColor → others
    // ==========================

    /**
     * Converts a ChatColor to an AWT Color.
     */
    public static Color toColor(ChatColor cc) {
        return switch (cc) {
            case BLACK -> new Color(0, 0, 0);
            case DARK_BLUE -> new Color(0, 0, 170);
            case DARK_GREEN -> new Color(0, 170, 0);
            case DARK_AQUA -> new Color(0, 170, 170);
            case DARK_RED -> new Color(170, 0, 0);
            case DARK_PURPLE -> new Color(170, 0, 170);
            case GOLD -> new Color(255, 170, 0);
            case GRAY -> new Color(170, 170, 170);
            case DARK_GRAY -> new Color(85, 85, 85);
            case BLUE -> new Color(85, 85, 255);
            case GREEN -> new Color(85, 255, 85);
            case AQUA -> new Color(85, 255, 255);
            case RED -> new Color(255, 85, 85);
            case LIGHT_PURPLE -> new Color(255, 85, 255);
            case YELLOW -> new Color(255, 255, 85);
            case WHITE -> new Color(255, 255, 255);
            default -> null;
        };
    }

    /** Converts a {@link ChatColor} to a Bukkit Color. */
    public static org.bukkit.Color toBukkitColor(ChatColor chatColor) {
        if (chatColor == null) return org.bukkit.Color.WHITE;

        return switch (chatColor) {
            case BLACK -> org.bukkit.Color.BLACK;
            case DARK_BLUE -> org.bukkit.Color.BLUE;
            case DARK_GREEN -> org.bukkit.Color.GREEN;
            case DARK_AQUA -> org.bukkit.Color.AQUA;
            case DARK_RED -> org.bukkit.Color.RED;
            case DARK_PURPLE -> org.bukkit.Color.PURPLE;
            case GOLD -> org.bukkit.Color.ORANGE;
            case GRAY -> org.bukkit.Color.GRAY;
            case DARK_GRAY -> org.bukkit.Color.fromRGB(64, 64, 64);
            case BLUE -> org.bukkit.Color.fromRGB(85, 85, 255);
            case GREEN -> org.bukkit.Color.fromRGB(85, 255, 85);
            case AQUA -> org.bukkit.Color.fromRGB(85, 255, 255);
            case RED -> org.bukkit.Color.fromRGB(255, 85, 85);
            case LIGHT_PURPLE -> org.bukkit.Color.fromRGB(255, 85, 255);
            case YELLOW -> org.bukkit.Color.YELLOW;
            default -> org.bukkit.Color.WHITE;
        };
    }

    // ==========================
    // Bukkit Color → others
    // ==========================

    /** Converts a Bukkit Color to a java.awt.Color. */
    public static Color toColor(org.bukkit.Color bukkitColor) {
        if (bukkitColor == null) return Color.WHITE;
        return new Color(bukkitColor.getRed(), bukkitColor.getGreen(), bukkitColor.getBlue());
    }

    /** Converts a Bukkit Color to a ChatColor. */
    public static ChatColor toChatColor(org.bukkit.Color bukkitColor) {
        if (bukkitColor == null) return ChatColor.WHITE;
        return toChatColor(toColor(bukkitColor)); // delegate to Color→ChatColor
    }
}