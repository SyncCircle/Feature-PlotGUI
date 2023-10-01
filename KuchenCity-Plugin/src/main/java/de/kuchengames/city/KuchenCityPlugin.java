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

import de.kuchengames.city.command.WallCommand;
import de.kuchengames.city.listeners.PlayerCommandPreprocessListener;
import de.kuchengames.city.listeners.PlayerListener;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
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

    public static LegacyComponentSerializer cs = LegacyComponentSerializer.builder().character('&').hexCharacter('#').build();

    private Economy economy;

    private File inventoryConfigFile;
    private File messageConfigFile;

    private FileConfiguration inventoryConfig;
    private FileConfiguration messagesConfig;

    @Override
    public void onEnable() {

        this.saveDefaultConfig();
        this.saveResource("inventories.yml", true);
        this.saveResource("messages.yml", true);
        this.inventoryConfigFile = new File(this.getDataFolder(), "inventories.yml");
        this.messageConfigFile = new File(this.getDataFolder(), "messages.yml");
        this.reload();

        try {
            RegisteredServiceProvider<Economy> economyRegisteredServiceProvider = Bukkit.getServicesManager().getRegistration(Economy.class);
            this.economy = economyRegisteredServiceProvider.getProvider();
        } catch (Exception e) {
            this.getLogger().warning("Cannot find Economy Vault Provider");
        }

        getCommand("wall").setExecutor(new WallCommand(this));

        Bukkit.getPluginManager().registerEvents(new PlayerListener(this), this);
        Bukkit.getPluginManager().registerEvents(new PlayerCommandPreprocessListener(this), this);

        this.getLogger().info("City Plugin enabled.");
    }

    public boolean reload() {
        try {
            this.reloadConfig();
            this.inventoryConfig = YamlConfiguration.loadConfiguration(this.inventoryConfigFile);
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

    public FileConfiguration getInventoryConfig() {
        return inventoryConfig;
    }

    public FileConfiguration getMessagesConfig() {
        return messagesConfig;
    }
}
