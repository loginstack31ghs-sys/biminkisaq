package com.tanriboss;

import org.bukkit.command.PluginCommand;
import org.bukkit.plugin.java.JavaPlugin;

public final class TanriBossPlugin extends JavaPlugin {

    private BossManager manager;

    @Override
    public void onEnable() {
        manager = new BossManager(this);
        getServer().getPluginManager().registerEvents(manager, this);

        PluginCommand cmd = getCommand("tboss");
        if (cmd != null) {
            BossCommand executor = new BossCommand(manager);
            cmd.setExecutor(executor);
            cmd.setTabCompleter(executor);
        }
        getLogger().info("TanriBoss aktif. /tboss spawn ile Kadim Tanri'yi uyandir.");
    }

    @Override
    public void onDisable() {
        if (manager != null) manager.remove();
    }
}
