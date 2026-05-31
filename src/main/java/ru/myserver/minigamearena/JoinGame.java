package ru.myserver.minigamearena;

import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

public void JoinGame(Player player) {
    if (state != GameState.WAITING) {
        player.sendMessage("Game already start!");
        return;
    }
    if (players.contains(player)) {
        player.sendMessage("You already in game!"); {
            return;
        }
        players.add(player);
        Bukkit.broadcastMessage(
                "[+]" + player.getName()
                + "join"
                + players.size() + "/"
                + MIN_PLAYERS
        );
    }
}
