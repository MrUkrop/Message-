package com.example.autoad;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.minimessage.MiniMessage;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.scheduler.BukkitTask;

import java.util.List;

public final class AutoAdPlugin extends JavaPlugin {

    private BukkitTask task;
    private final MiniMessage miniMessage = MiniMessage.miniMessage();
    private int currentIndex = 0;

    @Override
    public void onEnable() {
        saveDefaultConfig();
        startBroadcastTask();
        getLogger().info("AutoAdPlugin включён.");
    }

    @Override
    public void onDisable() {
        if (task != null) {
            task.cancel();
        }
        getLogger().info("AutoAdPlugin выключен.");
    }

    private void startBroadcastTask() {
        if (task != null) {
            task.cancel();
        }

        FileConfiguration config = getConfig();
        long intervalSeconds = Math.max(1L, config.getLong("interval-seconds", 420L));
        long intervalTicks = intervalSeconds * 20L;

        task = Bukkit.getScheduler().runTaskTimer(this, () -> {
            List<String> messages = getConfig().getStringList("messages");
            if (messages.isEmpty()) {
                return;
            }

            // Берём ОДИН целый блок и отправляем его целиком
            String rawMessage = messages.get(currentIndex % messages.size());
            currentIndex++;

            Component component = miniMessage.deserialize(rawMessage);
            Bukkit.broadcast(component);

        }, intervalTicks, intervalTicks);
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (args.length == 1 && args[0].equalsIgnoreCase("reload")) {
            if (!sender.hasPermission("autoad.admin")) {
                sender.sendMessage(Component.text("У вас нет прав."));
                return true;
            }
            reloadConfig();
            currentIndex = 0;
            startBroadcastTask();
            sender.sendMessage(Component.text("Конфигурация перезагружена."));
            return true;
        }
        return false;
    }
}
