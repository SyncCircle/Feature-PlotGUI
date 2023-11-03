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

import com.google.common.eventbus.Subscribe;
import com.plotsquared.core.events.PlotChangeOwnerEvent;
import com.plotsquared.core.plot.Plot;
import de.kuchengames.city.KuchenCityPlugin;
import de.kuchengames.city.file.File;
import org.bukkit.Material;

public class PlotChangeOwnerListener {

    private KuchenCityPlugin plugin;

    public PlotChangeOwnerListener(KuchenCityPlugin plugin) {
        this.plugin = plugin;
    }

    @Subscribe
    public void onEvent(PlotChangeOwnerEvent event) {
        Plot plot = event.getPlot();
        this.plugin.getPlotSettingService().removePlot(event.getOldOwner(), plot.getId());
        this.plugin.getPlotSettingService().addPlot(event.getNewOwner(), new File.PlotSetting(plot.getId(), this.plugin.getPlotSettingService().getDefaultName(plot.getId()), Material.GRASS_BLOCK));
    }
}
