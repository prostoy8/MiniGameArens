package ru.myserver.minigamearena;

import org.bukkit.plugin.java.JavaPlugin;

public class MinigameArenaPlugin extends JavaPlugin {

    @Override
    public void onEnable() {
        getLogger().info("MinigameArena has been enabled successfully!");
        CountdownTask.startCountdown(this);
    }

    @Override
    public void onDisable() {
        getLogger().info("MinigameArena has been disabled.");
    }
}