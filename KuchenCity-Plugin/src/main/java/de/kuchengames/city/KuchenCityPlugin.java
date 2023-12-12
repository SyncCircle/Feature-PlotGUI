/*
 * Copyright (c) 2023 - present | LuciferMorningstarDev <contact@lucifer-morningstar.dev>
 * Copyright (c) 2023 - present | kuchengames.de <contact@kuchengames.de>
 * Copyright (c) 2023 - present | kuchengames.de team and contributors
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program.  If not, see <https://www.gnu.org/licenses/>.
 */

package de.kuchengames.city;

import com.plotsquared.core.PlotAPI;
import com.sk89q.worldedit.world.biome.BiomeType;
import com.sk89q.worldedit.world.biome.BiomeTypes;
import de.kuchengames.city.command.BorderCommand;
import de.kuchengames.city.command.WallCommand;
import de.kuchengames.city.listeners.*;
import de.kuchengames.city.performance.xScheduler;
import de.kuchengames.city.service.PlotSettingService;
import net.milkbowl.vault.economy.Economy;
import org.bukkit.Bukkit;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.plugin.RegisteredServiceProvider;
import org.bukkit.plugin.java.JavaPlugin;

import java.io.File;

/**
 * KuchenCity; de.kuchengames.city:KuchenCityPlugin
 *
 * @author <a href="https://github.com/LuciferMorningstarDev">LuciferMorningstarDev</a>
 * @since 02.08.2023
 */
public class KuchenCityPlugin extends JavaPlugin {

    private Economy economy;

    private File inventoryPlotGuiConfigFile;
    private File messageConfigFile;

    private FileConfiguration inventoryPlotGuiConfig;
    private FileConfiguration messagesConfig;

    private PlotSettingService plotSettingService;

    private xScheduler scheduler;

    @Override
    public void onEnable() {

        this.scheduler = new xScheduler(this);

        this.saveResource("config.yml", true);
        this.saveDefaultConfig();
        this.saveResource("inventories/inventory-plotgui.yml", true);
        this.saveResource("messages.yml", true);
        this.inventoryPlotGuiConfigFile = new File(this.getDataFolder(), "inventories/inventory-plotgui.yml");
        this.messageConfigFile = new File(this.getDataFolder(), "messages.yml");
        this.reload();

        this.plotSettingService = new PlotSettingService(this);

        try {
            RegisteredServiceProvider<Economy> economyRegisteredServiceProvider = Bukkit.getServicesManager().getRegistration(Economy.class);
            this.economy = economyRegisteredServiceProvider.getProvider();
        } catch (Exception e) {
            this.getLogger().warning("Cannot find Economy Vault Provider");
        }

        Bukkit.getCommandMap().register(this.getName().toLowerCase(), new BorderCommand(this));
        Bukkit.getCommandMap().register(this.getName().toLowerCase(), new WallCommand(this));

        Bukkit.getPluginManager().registerEvents(new PlayerListener(this), this);
        Bukkit.getPluginManager().registerEvents(new PlayerCommandPreprocessListener(this), this);
        Bukkit.getPluginManager().registerEvents(new PlayerJoinListener(this), this);
        Bukkit.getPluginManager().registerEvents(new PlayerQuitListener(this), this);
        Bukkit.getPluginManager().registerEvents(new AsyncPlayerChatListener(this), this);

        new PlotAPI().registerListener(new PlayerClaimPlotListener(this));
        new PlotAPI().registerListener(new PlotChangeOwnerListener(this));
        new PlotAPI().registerListener(new PostPlayerAutoPlotListener(this));
        new PlotAPI().registerListener(new PlotDeleteListener(this));

        this.getLogger().info("City Plugin enabled.");

        for(BiomeType biomeType : BiomeTypes.values()) {
            String biomeIdWithoutPrefix = biomeType.getId().split(":")[1];
            if(this.getInventoryPlotGuiConfig().getString("menus.settings.inventories.biome.items." + biomeIdWithoutPrefix.toLowerCase()) == null) {
                this.getInventoryPlotGuiConfig().set("menus.settings.inventories.biome.items." + biomeIdWithoutPrefix, "GRASS_BLOCK");
            }
        }

        this.reload();
    }

    public boolean reload() {
        try {
            this.reloadConfig();
            this.inventoryPlotGuiConfig = YamlConfiguration.loadConfiguration(this.inventoryPlotGuiConfigFile);
            this.messagesConfig = YamlConfiguration.loadConfiguration(this.messageConfigFile);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public Economy getEconomy() {
        return economy;
    }

    public FileConfiguration getInventoryPlotGuiConfig() {
        return inventoryPlotGuiConfig;
    }

    public FileConfiguration getMessagesConfig() {
        return messagesConfig;
    }

    public PlotSettingService getPlotSettingService() {
        return plotSettingService;
    }

    public xScheduler getScheduler() {
        return scheduler;
    }
}
