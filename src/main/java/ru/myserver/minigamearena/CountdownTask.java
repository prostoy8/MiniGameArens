package ru.myserver.minigamearena;

import org.bukkit.Bukkit;
import org.bukkit.plugin.Plugin;
import org.bukkit.scheduler.BukkitRunnable;

public class CountdownTask {

    public static void startCountdown(Plugin plugin) {
        new BukkitRunnable() {
            int count = 10;

            @Override
            public void run() {
                if (count <= 0) {
                    Bukkit.broadcastMessage("§a§lGame is starting!");
                    cancel();
                    return;
                }
                Bukkit.broadcastMessage("§eStarting in " + count + "...");
                count--;
            }
        }.runTaskTimer(plugin, 0L, 20L);
    }
}