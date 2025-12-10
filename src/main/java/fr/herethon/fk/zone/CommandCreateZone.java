package fr.herethon.fk.zone;

import fr.herethon.fk.Main;
import org.bukkit.Location;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class CommandCreateZone  implements CommandExecutor {
    // Instance of the main class.
    private Main m_Instance;

    public CommandCreateZone(Main _PluginInstance) {
        this.m_Instance = _PluginInstance;
    }

    @Override
    public boolean onCommand(CommandSender _Sender, Command _Cmd, String _Label, String[] _Args) {
        if (!(_Sender instanceof Player)) {
            _Sender.sendMessage("Only players can use this command.");
            return false;
        }

        if (_Args.length < 6 || _Args.length > 7) {
            _Sender.sendMessage("Usage: /createzone <type> <name> <x> <y> <z> <radius> <height>");
            return false;
        }

        Player player = (Player) _Sender;

        try {
            ZoneType zoneType = ZoneType.valueOf(_Args[0].toUpperCase());
            String zoneName = _Args[1];
            double x = Double.parseDouble(_Args[2]) + 0.5;
            double y = Double.parseDouble(_Args[3]);
            double z = Double.parseDouble(_Args[4]) + 0.5;
            double radius = Double.parseDouble(_Args[5]) - 0.5;
            double height = 0.0;

            if (_Args.length == 7) {
                height = Double.parseDouble(_Args[6]);
            }

            Location zoneCenter = new Location(player.getWorld(), x, y, z);

            switch (zoneType) {
                case SQUARE:
                    SquareZone squareZone = new SquareZone(zoneName, zoneCenter, radius);
                    this.m_Instance.getZones().add(squareZone);
                    _Sender.sendMessage(zoneType + " Zone: " + zoneName + " created at (" + x + ", " + y + ", " + z + ") with radius " + radius);
                    break;
                case CIRCLE:
                    CircleZone circleZone = new CircleZone(zoneName, zoneCenter, radius);
                    this.m_Instance.getZones().add(circleZone);
                    _Sender.sendMessage(zoneType + " Zone: " + zoneName + " created at (" + x + ", " + y + ", " + z + ") with radius " + radius);
                    break;
                case BOX:
                    BoxZone boxZone = new BoxZone(zoneName, zoneCenter, radius, height);
                    this.m_Instance.getZones().add(boxZone);
                    _Sender.sendMessage(zoneType + " Zone: " + zoneName + " created at (" + x + ", " + y + ", " + z + ") with radius " + radius + "and with height " + height);
                    break;
                case SPHERE:
                    SphereZone sphereZone = new SphereZone(zoneName, zoneCenter, radius);
                    this.m_Instance.getZones().add(sphereZone);
                    _Sender.sendMessage(zoneType + " Zone: " + zoneName + " created at (" + x + ", " + y + ", " + z + ") with radius " + radius);
                    break;
            }

            return true;

        } catch (NumberFormatException e) {
            _Sender.sendMessage("Invalid number format in arguments.");
            return false;
        }
    }
}
