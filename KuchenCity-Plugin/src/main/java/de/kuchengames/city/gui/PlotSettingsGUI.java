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

package de.kuchengames.city.gui;

import de.kuchengames.city.KuchenCityPlugin;
import dev.triumphteam.gui.guis.Gui;
import org.bukkit.entity.Player;

import java.util.Collections;

public class PlotSettingsGUI extends Gui {

    private KuchenCityPlugin plugin;

    private Player player;

    public PlotSettingsGUI(KuchenCityPlugin plugin, Player player) {
        super(6, plugin.getInventoryPlotGuiConfig().getString("menus.settings.title", "menus.settings.title"), Collections.emptySet());

        this.build();
    }

    private void build() {

    }

    public void show() {
        this.open(this.player);
    }
}
