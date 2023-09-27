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

package de.kuchengames.city.listeners;

import de.kuchengames.city.KuchenCityPlugin;
import de.kuchengames.city.gui.PlotGUI;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerCommandPreprocessEvent;

public class PlayerCommandPreprocessListener implements Listener {

    private final KuchenCityPlugin plugin;

    /**
     * Creates a new instance of PlayerCommandPreprocessListener.
     *
     * @param plugin The main plugin to which this listener belongs.
     */
    public PlayerCommandPreprocessListener(KuchenCityPlugin plugin) {
        this.plugin = plugin;
    }

    /**
     * Responds to the PlayerCommandPreprocessEvent to check the player's command.
     *
     * @param event The triggered event.
     */
    @EventHandler
    public void onEvent(PlayerCommandPreprocessEvent event) {
        if(event.getPlayer() == null) return;
        Player player = event.getPlayer();

        // Check if the player use the "/p" or "/p gui" command.
        if(event.getMessage().equalsIgnoreCase("/p") || event.getMessage().equalsIgnoreCase("/p gui")) {
            event.setCancelled(true);

            // Open the plot inventory for the player.
            new PlotGUI(this.plugin, player).show();
        }
    }
}
