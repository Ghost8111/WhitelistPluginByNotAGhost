package me.notaghost.whitelist;

import org.bukkit.plugin.java.JavaPlugin;

public class WhitelistPluginByNotAGhost extends JavaPlugin {

    @Override
    public void onEnable() {
        getLogger().info("WhitelistPluginByNotAGhost ENABLED");
    }

    @Override
    public void onDisable() {
        getLogger().info("WhitelistPluginByNotAGhost DISABLED");
    }
}

