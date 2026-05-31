package ru.myserver.minigamearena;

import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import java.util.List;
import java.util.ArrayList;

public class LeaveGame {

    // Поля класса (должны быть объявлены явно)
    private final List<Player> players = new ArrayList<>();
    private static final int MIN_PLAYERS = 2;
    private GameState state = GameState.Starting;

    public enum GameState {
        Starting, Playing, Ending
    }

    // Исправленная сигнатура и тело метода
    public void leaveGame(Player player) {
        if (!players.contains(player)) return;

        players.remove(player);
        player.sendMessage("You left the game."); // Добавлена точка с запятой

        if (players.size() < MIN_PLAYERS && state == GameState.Starting) {
            cancelCountdown();
            Bukkit.broadcastMessage("Not enough players - countdown cancelled!");
        }
    }

    private void cancelCountdown() {
        // Ваша логика отмены таймера
    }
}