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

package de.kuchengames.city.command;

import de.kuchengames.city.KuchenCityPlugin;
import de.kuchengames.city.gui.WallGUI;
import de.kuchengames.dependencies.util.ColorUtil;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public class WallCommand extends Command {

    private KuchenCityPlugin plugin;

    /**
     * Creates a new instance of WallCommand.
     *
     * @param plugin The main plugin to which this command belongs.
     */
    public WallCommand(KuchenCityPlugin plugin) {
        super("wall");
        this.setAliases(List.of("wand"));
        this.plugin = plugin;
    }

    /**
     * Executes the "/wall" command to open a specific graphical user interface (GUI).
     *
     * @param sender  The command sender (usually a player).
     * @param label   The command label.
     * @param args    The command arguments.
     * @return True if the command was executed successfully, otherwise false.
     */
    @Override
    public boolean execute(@NotNull CommandSender sender, @NotNull String label, @NotNull String[] args) {
        if (!(sender instanceof Player player)) {
            return true;
        }

        // Check if the player has permission to use the "/wall" command.
        if (!player.hasPermission("city.command.wall")) {
            player.sendMessage(ColorUtil.colorizeString(this.plugin.getConfig().getString("plugin_prefix", "plugin_prefix")) + " §cDazu hast du keine Rechte!");
            return true;
        }

        // Open the Wall GUI for the player.
        new WallGUI(this.plugin, player, 1).show();

        return true;
    }
}
