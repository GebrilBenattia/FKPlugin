package fr.herethon.fk.listeners;

import fr.herethon.fk.core.FKPlugin;
import fr.herethon.fk.player.FKPlayer;
import net.kyori.adventure.title.Title;
import org.bukkit.Bukkit;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.TextColor;
import net.kyori.adventure.text.event.ClickEvent;
import net.kyori.adventure.text.event.HoverEvent;
import net.kyori.adventure.bossbar.BossBar;
import net.kyori.adventure.bossbar.BossBar.Color;
import net.kyori.adventure.bossbar.BossBar.Overlay;
import org.bukkit.entity.Player;
import org.bukkit.boss.KeyedBossBar.*;

public class PlayerJoinListener implements Listener {

    protected FKPlugin fkPlugin;

    public PlayerJoinListener(FKPlugin plugin){
        this.fkPlugin = plugin;
    }

    @EventHandler
    public void onJoin(PlayerJoinEvent event) {
        fkPlugin.getGameManager().addPlayer(new FKPlayer(event.getPlayer()));

        Player player = event.getPlayer();

        // 1️⃣ Send a custom chat message
        Component chatMessage = Component.text("Welcome to FallenKingdom! ")
                .color(TextColor.color(0x00FFAA))
                .append(Component.text("Click here for info")
                        .color(TextColor.color(0xFFAA00))
                        .hoverEvent(HoverEvent.showText(Component.text("Get info!")))
                        .clickEvent(ClickEvent.runCommand("/fk info")) );
        player.sendMessage(chatMessage);

        // 2️⃣ Send an action bar message
        Component actionBar = Component.text("Your adventure begins!").color(TextColor.color(0x00FFFF));
        player.sendActionBar(actionBar);

        // 3️⃣ Send a title and subtitle
        player.showTitle(Title.title(
                Component.text("Welcome!", TextColor.color(0xFF5555)),
                Component.text("Prepare for adventure...", TextColor.color(0xFFFFFF))
        ));

        // 4️⃣ Display a boss bar
        BossBar bossBar = BossBar.bossBar(
                Component.text("Loading your adventure..."),
                1.0f,           // progress (1.0 full bar)
                Color.GREEN,
                Overlay.PROGRESS
        );
        player.showBossBar(bossBar);

        // Optionally, remove the boss bar after a few seconds
        Bukkit.getScheduler().runTaskLater(fkPlugin, () -> player.hideBossBar(bossBar), 100L); // 5 seconds

        // 5️⃣ Clickable menu in chat (example)
        Component menu = Component.text(">>> Options: ")
                .append(Component.text("[Rules]")
                        .color(TextColor.color(0xFFFF00))
                        .hoverEvent(HoverEvent.showText(Component.text("View server rules")))
                        .clickEvent(ClickEvent.runCommand("/fk rules")))
                .append(Component.text(" "))
                .append(Component.text("[Stats]")
                        .color(TextColor.color(0x00FF00))
                        .hoverEvent(HoverEvent.showText(Component.text("View your stats")))
                        .clickEvent(ClickEvent.runCommand("/fk stats")));
        player.sendMessage(menu);
    }
}
