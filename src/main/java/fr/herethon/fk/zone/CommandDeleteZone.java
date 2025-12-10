package fr.herethon.fk.zone;

import fr.herethon.fk.Main;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class CommandDeleteZone implements CommandExecutor {
    // Instance of the main class.
    private Main m_Instance;

    public CommandDeleteZone(Main _PluginInstance) {
        this.m_Instance = _PluginInstance;
    }

    @Override
    public boolean onCommand(CommandSender _Sender, Command _Cmd, String _Label, String[] _Args) {

        if (!(_Sender instanceof Player)) {
            _Sender.sendMessage("Only players can use this command.");
            return false;
        }

        if (_Args.length < 1) {
            _Sender.sendMessage("Usage: /deletezone <zoneName>");
            return false;
        }

        Player player = (Player) _Sender;

        // Join all args as zone name in case it contains spaces
        StringBuilder nameBuilder = new StringBuilder();
        for (int i = 0; i < _Args.length; i++) {
            if (i > 0) {
				nameBuilder.append(" ");
			}
            nameBuilder.append(_Args[i]);
        }
        String zoneName = nameBuilder.toString().trim();

        Zone zoneToDelete = this.m_Instance.getZoneByName(zoneName);

        if (zoneToDelete == null) {
            _Sender.sendMessage("Zone named '" + zoneName + "' not found.");
            return false;
        }

        if (zoneToDelete.isBorderShowing()) {
            zoneToDelete.borderTask.cancel();
        }

        boolean removed = this.m_Instance.getZones().remove(zoneToDelete);

        if (removed) {
            _Sender.sendMessage("Zone '" + zoneName + "' has been deleted.");
            return true;
        } else {
            _Sender.sendMessage("Failed to delete zone '" + zoneName + "'.");
            return false;
        }
    }
}
