package fr.herethon.fk.zone;

import fr.herethon.fk.Main;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class CommandHideZone implements CommandExecutor {
    // Instance of the main class.
    private Main m_Instance;

    public CommandHideZone(Main _PluginInstance) {
        this.m_Instance = _PluginInstance;
    }

    @Override
    public boolean onCommand(CommandSender _Sender, Command _Cmd, String _Label, String[] _Args) {
        if (!(_Sender instanceof Player)) {
            _Sender.sendMessage("Only players can use this command.");
            return true;
        }

        if (_Args.length < 1) {
            _Sender.sendMessage("Usage: /hidezone <zoneName>");
            return true;
        }

        String zoneName = _Args[0];
        Player player = (Player) _Sender;

        Zone foundZone = m_Instance.getZones().stream()
                .filter(z -> z.getName().equalsIgnoreCase(zoneName))
                .findFirst().orElse(null);

        if (foundZone == null) {
            player.sendMessage("Zone not found: " + zoneName);
            return true;
        }

        boolean success = foundZone.stopBorderTask();
        if (success) {
            player.sendMessage("Stopped showing zone borders for: " + zoneName);
        } else {
            player.sendMessage("Zone \"" + zoneName + "\" is not currently showing borders.");
        }

        return true;
    }
}