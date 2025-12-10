package fr.herethon.fk.commands;

import fr.herethon.fk.core.FKPlugin;
import fr.herethon.fk.player.FKPlayer;
import fr.herethon.fk.team.FKTeam;
import fr.herethon.fk.team.Symbol;
import fr.herethon.fk.utils.ColorMapper;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.jetbrains.annotations.NotNull;

import java.awt.*;
import java.util.Collection;
import java.util.Locale;
import java.util.Objects;

public class FKTeamCommand implements CommandExecutor {
    FKPlugin fkPlugin;

    public FKTeamCommand(FKPlugin fkPlugin) {
        this.fkPlugin = fkPlugin;
    }

    @Override
    public boolean onCommand(@NotNull CommandSender commandSender, @NotNull Command command, @NotNull String s, @NotNull String[] strings) {
        if (strings.length == 0) {
            commandSender.sendMessage(ChatColor.RED + "/fkteam <action> ...");
            return false;
        }

        return handleTeamCommand(commandSender, strings);
    }

    private boolean handleTeamCommand(CommandSender sender, String[] args) {
        if (args.length < 1) {
            sender.sendMessage("/fkteam <action>");
            return false;
        }

        return switch (args[0].toLowerCase()) {
            case "create" -> handleTeamCreate(sender, args);
            case "delete" -> handleTeamDelete(sender, args);
            case "list" -> handleTeamList(sender, args);
            case "addplayer" -> handleTeamAddPlayer(sender, args);
            case "removeplayer" -> handleTeamRemovePlayer(sender, args);
            case "moveplayer" -> handleTeamMovePlayer(sender, args);
            case "listplayers" -> handleTeamListPlayers(sender, args);
            default -> {
                sender.sendMessage("Unknown team action.");
                yield true;
            }
        };
    }

    private boolean handleTeamCreate(CommandSender sender, String[] args) {
        if (args.length != 4) {
            sender.sendMessage(ChatColor.RED + "Usage: /fkteam create <name> <color> <symbol>");
            return false;
        }

        String teamName = args[1];
        Color teamColor = ColorMapper.parse(args[2].toUpperCase(Locale.ROOT));

        sender.sendMessage(ColorMapper.toChatColor(teamColor) + "test");

        String teamSymbol = Objects.requireNonNull(Symbol.fromInput(args[3])).getSymbol();

        if (fkPlugin.getGameManager().getTeamManager().getTeam(teamName) != null) {
            sender.sendMessage(ChatColor.RED + "A team with that name already exists!");
            return false;
        }

        FKTeam team = new FKTeam(teamName, teamColor, teamSymbol, Objects.requireNonNull(Bukkit.getScoreboardManager()).getMainScoreboard());
        fkPlugin.getGameManager().getTeamManager().addTeam(team);

        sender.sendMessage(ChatColor.GREEN + "Team '" + teamName + "' created.");
        return true;
    }

    private boolean handleTeamDelete(CommandSender sender, String[] args) {
        if (args.length != 2) {
            sender.sendMessage(ChatColor.RED + "Usage: /fkteam delete <name>");
            return false;
        }

        String teamName = args[1];
        FKTeam team = fkPlugin.getGameManager().getTeamManager().getTeam(teamName);

        if (team == null) {
            sender.sendMessage(ChatColor.RED + "A team with that name doesn't exists!");
            return false;
        }

        fkPlugin.getGameManager().getTeamManager().removeTeam(team);
        sender.sendMessage(ChatColor.GREEN + "Team '" + teamName + "' removed.");
        return true;
    }

    private boolean handleTeamList(CommandSender sender, String[] args) {
        if (args.length != 1) {
            sender.sendMessage(ChatColor.RED + "Usage: /fkteam list");
            return false;
        }

        StringBuilder stringBuilder = new StringBuilder();
        Collection<FKTeam> teams = fkPlugin.getGameManager().getTeamManager().getTeams();

        if (teams.isEmpty()) {
            sender.sendMessage(ChatColor.RED + "There are no teams.");
            return false;
        }

        boolean first = true;
        for (FKTeam team : teams) {
            if (!first) {
                stringBuilder.append(", ");
            }
            stringBuilder.append(ColorMapper.toChatColor(team.getColor())).append(team.getSymbol()).append(team.getRawName());
            first = false;
        }

        sender.sendMessage(stringBuilder.toString());
        return true;
    }

    private boolean handleTeamAddPlayer(CommandSender sender, String[] args) {
        if (args.length != 3) {
            sender.sendMessage(ChatColor.RED + "Usage: /fkteam addplayer <player> <team>");
            return false;
        }

        FKTeam team = fkPlugin.getGameManager().getTeamManager().getTeam(args[2]);
        FKPlayer player = fkPlugin.getGameManager().getPlayer(args[1]);

        if (team == null) {
            sender.sendMessage(ChatColor.RED + "A team with that name doesn't exists!");
            return false;
        }
        else if (player == null) {
            sender.sendMessage(ChatColor.RED + "A player with that name doesn't exists!");
            return false;
        }

        fkPlugin.getGameManager().getTeamManager().addPlayerToTeam(player, team);
        sender.sendMessage(ChatColor.GREEN + player.getBukkitPlayer().getName() + " was successfully added to " + team.getRawName() + " team!");
        return true;
    }

    private boolean handleTeamRemovePlayer(CommandSender sender, String[] args) {
        if (args.length != 3) {
            sender.sendMessage(ChatColor.RED + "Usage: /fkteam removeplayer <player>");
            return false;
        }

        FKPlayer player = fkPlugin.getGameManager().getPlayer(args[1]);
        String previousTeam = player.getTeam().getRawName();

        if (player == null) {
            sender.sendMessage(ChatColor.RED + "A player with that name doesn't exists!");
            return false;
        }

        fkPlugin.getGameManager().getTeamManager().removePlayerFromTeam(player);
        sender.sendMessage(ChatColor.GREEN + player.getBukkitPlayer().getName() + " was successfully removed from " + previousTeam + " team!");
        return true;
    }

    private boolean handleTeamMovePlayer(CommandSender sender, String[] args) {
        if (args.length != 3) {
            sender.sendMessage(ChatColor.RED + "Usage: /fkteam moveplayer <player> <newteam>");
            return false;
        }

        FKTeam newTeam = fkPlugin.getGameManager().getTeamManager().getTeam(args[2]);
        FKPlayer player = fkPlugin.getGameManager().getPlayer(args[1]);
        String previousTeam = player.getTeam().getRawName();

        if (newTeam == null) {
            sender.sendMessage(ChatColor.RED + "A team with that name doesn't exists!");
            return false;
        }
        else if (player == null) {
            sender.sendMessage(ChatColor.RED + "A player with that name doesn't exists!");
            return false;
        }

        fkPlugin.getGameManager().getTeamManager().changePlayerTeam(player, newTeam);
        sender.sendMessage(ChatColor.GREEN + player.getBukkitPlayer().getName() + " was successfully moved from " + previousTeam + " team, to " + newTeam.getRawName() + " team!");
        return true;
    }

    private boolean handleTeamListPlayers(CommandSender sender, String[] args) {
        if (args.length != 2) {
            sender.sendMessage(ChatColor.RED + "Usage: /fkteam listplayers <team>");
            return false;
        }

        String teamName = args[1];
        FKTeam team = fkPlugin.getGameManager().getTeamManager().getTeam(teamName);

        if (team == null) {
            sender.sendMessage(ChatColor.RED + "A team with that name doesn't exists!");
            return false;
        }
        if (team.getMembers().isEmpty()) {
            sender.sendMessage(ChatColor.RED + "There are no players in the team!");
            return false;
        }

        StringBuilder stringBuilder = new StringBuilder();
        Collection<FKPlayer> players = team.getMembers();

        boolean first = true;
        for (FKPlayer player : players) {
            if (!first) {
                stringBuilder.append(ChatColor.WHITE).append(", ");
            }
            stringBuilder.append(ColorMapper.toChatColor(team.getColor())).append(team.getSymbol()).append(player.getBukkitPlayer().getName());
            first = false;
        }

        sender.sendMessage(stringBuilder.toString());
        return true;
    }
}
