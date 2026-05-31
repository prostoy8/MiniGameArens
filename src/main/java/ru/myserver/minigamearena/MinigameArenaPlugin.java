package ru.myserver.minigamearena;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.scheduler.BukkitRunnable;

import java.util.HashSet;
import java.util.Set;

public class MinigameArenaPlugin extends JavaPlugin {

    private Set<Player> readyPlayers;
    private boolean countdownStarted;
    private Location arenaLocation;

    @Override
    public void onEnable() {
        getLogger().info("MinigameArena has been enabled successfully!");
        
        readyPlayers = new HashSet<>();
        countdownStarted = false;
        arenaLocation = new Location(Bukkit.getWorld("world"), 200, 90, 200);
        
        // Регистрируем команду /ready
        getCommand("ready").setExecutor(new ReadyCommand());
        
        // Запускаем таймер: через 30 секунд начнется обратный отсчет
        startInitialDelay();
    }

    @Override
    public void onDisable() {
        getLogger().info("MinigameArena has been disabled.");
    }

    private void startInitialDelay() {
        new BukkitRunnable() {
            @Override
            public void run() {
                startCountdown();
            }
        }.runTaskLater(this, 30 * 20L); // 30 секунд (20 тиков = 1 секунда)
    }

    private void startCountdown() {
        countdownStarted = true;
        getLogger().info("Starting readiness countdown...");
        Bukkit.broadcastMessage("§6§l=== ПОДГОТОВКА К ИГРЕ ===");
        Bukkit.broadcastMessage("§eНапишите §b/ready §eв течение 10 секунд чтобы телепортироваться на арену!");
        
        new BukkitRunnable() {
            int count = 10;

            @Override
            public void run() {
                if (count <= 0) {
                    endCountdown();
                    cancel();
                    return;
                }
                
                Bukkit.broadcastMessage("§cОсталось времени: §e" + count + " §eсек.");
                count--;
            }
        }.runTaskTimer(this, 0L, 20L);
    }

    private void endCountdown() {
        countdownStarted = false;
        Bukkit.broadcastMessage("§6§l=== ВРЕМЯ ВЫШЛО ===");
        
        int teleportedCount = 0;
        for (Player player : readyPlayers) {
            if (player.isOnline()) {
                player.teleport(arenaLocation);
                player.sendMessage("§aВы были телепортированы на арену!");
                teleportedCount++;
            }
        }
        
        int notReadyCount = Bukkit.getOnlinePlayers().size() - teleportedCount;
        Bukkit.broadcastMessage("§aТелепортировано игроков: §e" + teleportedCount);
        if (notReadyCount > 0) {
            Bukkit.broadcastMessage("§cНе готовы и не телепортированы: §e" + notReadyCount + " §cигроков");
        }
        
        readyPlayers.clear();
    }

    public class ReadyCommand implements CommandExecutor {
        @Override
        public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
            if (!(sender instanceof Player)) {
                sender.sendMessage("Эту команду может использовать только игрок!");
                return true;
            }

            Player player = (Player) sender;

            if (!countdownStarted) {
                player.sendMessage("§cСейчас нельзя писать /ready! Дождитесь начала обратного отсчета.");
                return true;
            }

            if (readyPlayers.contains(player)) {
                player.sendMessage("§eВы уже готовы!");
                return true;
            }

            readyPlayers.add(player);
            player.sendMessage("§aВы готовы к телепортации! Ожидайте окончания отсчета.");
            Bukkit.broadcastMessage("§7" + player.getName() + " §eготов к игре!");

            return true;
        }
    }
}