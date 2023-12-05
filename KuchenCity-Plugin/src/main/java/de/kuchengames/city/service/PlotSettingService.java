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

package de.kuchengames.city.service;

import com.plotsquared.core.PlotSquared;
import com.plotsquared.core.player.PlotPlayer;
import com.plotsquared.core.plot.Plot;
import com.plotsquared.core.plot.PlotId;
import de.kuchengames.city.KuchenCityPlugin;
import de.kuchengames.city.file.File;
import de.kuchengames.city.gson.Gson;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;

import java.io.IOException;
import java.util.*;
import java.util.concurrent.ScheduledFuture;

public class PlotSettingService {

    private final KuchenCityPlugin plugin;

    private final Map<UUID, Map<PlotId, File.PlotSetting>> plotSettings = new HashMap<>();

    private final Map<UUID, Map<File.PlotSetting, ScheduledFuture<?>>> renameList = new HashMap<>();

    private final Map<UUID, Map<PlotId, ScheduledFuture<?>>> plotTitleChangeList = new HashMap<>();

    public PlotSettingService(KuchenCityPlugin plugin) {
        this.plugin = plugin;

        java.io.File plotDirectory = new java.io.File(this.plugin.getDataFolder(), "plot");
        if(!plotDirectory.exists()) {
            boolean ignored = plotDirectory.mkdir();
        }
    }

    public void load(UUID uuid) {
        this.plotSettings.remove(uuid);
        java.io.File file = new java.io.File(this.plugin.getDataFolder(), "plot/" + uuid.toString() + ".json");
        if(!file.exists()) {
            try {
                boolean ignored = file.createNewFile();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }

        File.PlotSetting[] plotSettings = new Gson().fromJson(file, File.PlotSetting[].class);
        Map<PlotId, File.PlotSetting> plotSettingMap = new HashMap<>();

        if(plotSettings == null) {
            plotSettings = new File.PlotSetting[]{};
        }

        boolean isCached = false;
        Player player = Bukkit.getPlayer(uuid);

        PlotPlayer plotPlayer = player != null ? PlotPlayer.from(player) : null;
        if(plotPlayer == null) {
            plotPlayer = PlotSquared.platform().playerManager().getPlayerIfExists(uuid);
            isCached = true;
        }

        for(File.PlotSetting plotSetting : plotSettings) {
            plotSettingMap.put(plotSetting.getPlotId(), plotSetting);
        }

        if(!isCached) {
            List<Plot> plots = new ArrayList<>(plotPlayer.getPlots());
            for(Plot plot : plots) {
                if(!plotSettingMap.containsKey(plot.getId())) {
                    plotSettingMap.put(plot.getId(), new File.PlotSetting(plot.getId(), this.getDefaultName(plot.getId()), Material.GRASS_BLOCK));
                }
            }
        } else {
            PlotSquared.platform().playerManager().removePlayer(uuid);
        }

        this.plotSettings.put(uuid, plotSettingMap);
    }

    public void push(UUID uuid) {
        java.io.File file = new java.io.File(this.plugin.getDataFolder(), "plot/" + uuid.toString() + ".json");

        List<File.PlotSetting> plotSettingList = new ArrayList<>();
        for(Map.Entry<PlotId, File.PlotSetting> map : this.plotSettings.get(uuid).entrySet()) {
            plotSettingList.add(map.getValue());
        }
        new Gson().toJson(file, plotSettingList);

        this.plotSettings.remove(uuid);
    }

    public void removePlot(UUID uuid, PlotId plotId) {
        boolean isCached = false;
        if(!this.plotSettings.containsKey(uuid)) {
            this.load(uuid);
            isCached = true;
        }

        this.plotSettings.get(uuid).remove(plotId);
        if(isCached) {
            this.push(uuid);
        }
    }

    public void addPlot(UUID uuid, File.PlotSetting plotSetting) {
        boolean isCached = false;
        if(!this.plotSettings.containsKey(uuid)) {
            this.load(uuid);
            isCached = true;
        }

        this.plotSettings.get(uuid).put(plotSetting.plotId, plotSetting);
        if(isCached) {
            this.push(uuid);
        }
    }

    public String getDefaultName(PlotId plotId) {
        return this.plugin.getMessagesConfig().getString("menus.plots.default_name", "menus.plots.default_name").replace("%plotId%", plotId.toString());
    }

    public Map<UUID, Map<PlotId, File.PlotSetting>> getPlotSettings() {
        return plotSettings;
    }

    public Map<UUID, Map<File.PlotSetting, ScheduledFuture<?>>> getRenameList() {
        return renameList;
    }

    public Map<UUID, Map<PlotId, ScheduledFuture<?>>> getPlotTitleChangeList() {
        return plotTitleChangeList;
    }
}
