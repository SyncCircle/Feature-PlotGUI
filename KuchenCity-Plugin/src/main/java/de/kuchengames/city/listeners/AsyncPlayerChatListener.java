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

import com.plotsquared.core.PlotSquared;
import com.plotsquared.core.plot.Plot;
import com.plotsquared.core.plot.PlotId;
import com.plotsquared.core.plot.PlotTitle;
import com.plotsquared.core.plot.flag.GlobalFlagContainer;
import com.plotsquared.core.plot.flag.implementations.PlotTitleFlag;
import de.kuchengames.city.KuchenCityPlugin;
import de.kuchengames.city.file.File;
import de.kuchengames.dependencies.util.ColorUtil;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.AsyncPlayerChatEvent;

import java.util.Map;
import java.util.concurrent.ScheduledFuture;

public class AsyncPlayerChatListener implements Listener {

    private KuchenCityPlugin plugin;

    public AsyncPlayerChatListener(KuchenCityPlugin plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onEvent(AsyncPlayerChatEvent event) {
        Player player = event.getPlayer();
        if(this.plugin.getPlotSettingService().getRenameList().containsKey(player.getUniqueId())) {
            event.setCancelled(true);
            String message = event.getMessage();

            Map<File.PlotSetting, ScheduledFuture<?>> map = this.plugin.getPlotSettingService().getRenameList().get(player.getUniqueId());
            File.PlotSetting plotSetting = map.keySet().stream().toList().get(0);
            ScheduledFuture<?> schedule = map.get(plotSetting);

            if(ColorUtil.uncolorizeString(message).equalsIgnoreCase("cancel")) {
                schedule.cancel(false);
                this.plugin.getPlotSettingService().getRenameList().remove(player.getUniqueId());
                player.sendMessage(ColorUtil.colorizeString(this.plugin.getConfig().getString("plugin_prefix", "plugin_prefix") + this.plugin.getMessagesConfig().getString("menus.plots.rename.cancel", "menus.plots.setting.rename.cancel")));
                return;
            }
            if(!schedule.isDone()) {
                schedule.cancel(false);
                this.plugin.getPlotSettingService().getRenameList().remove(player.getUniqueId());
            }

            plotSetting.setName(message);
            this.plugin.getPlotSettingService().getPlotSettings().get(player.getUniqueId()).replace(plotSetting.plotId, plotSetting);
            player.sendMessage(ColorUtil.colorizeString(this.plugin.getConfig().getString("plugin_prefix", "plugin_prefix") + this.plugin.getMessagesConfig().getString("menus.plots.rename.success", "menus.plots.setting.rename.success").replace("%name%", message)));
            return;
        }
        if(this.plugin.getPlotSettingService().getPlotTitleChangeList().containsKey(player.getUniqueId())) {
            event.setCancelled(true);
            String message = event.getMessage();

            Map<PlotId, ScheduledFuture<?>> map = this.plugin.getPlotSettingService().getPlotTitleChangeList().get(player.getUniqueId());
            Plot plot = PlotSquared.platform().plotAreaManager().getPlotArea(PlotSquared.platform().playerManager().getPlayerIfExists(player.getUniqueId()).getLocation()).getPlot(map.keySet().stream().toList().get(0));
            ScheduledFuture<?> schedule = map.get(plot.getId());

            if(ColorUtil.uncolorizeString(message).equalsIgnoreCase("cancel")) {
                schedule.cancel(false);
                this.plugin.getPlotSettingService().getPlotTitleChangeList().remove(player.getUniqueId());
                player.sendMessage(ColorUtil.colorizeString(this.plugin.getConfig().getString("plugin_prefix", "plugin_prefix") + this.plugin.getMessagesConfig().getString("menus.settings.inventories.change.cancel", "menus.settings.inventories.change.cancel")));
                return;
            }
            if(!schedule.isDone()) {
                schedule.cancel(false);
                this.plugin.getPlotSettingService().getPlotTitleChangeList().remove(player.getUniqueId());
            }


            plot.setFlag(GlobalFlagContainer.getInstance().getFlag(PlotTitleFlag.class).createFlagInstance(new PlotTitle(ColorUtil.convertLegacyToMiniMessage(message), "")));
            player.sendMessage(ColorUtil.colorizeString(this.plugin.getConfig().getString("plugin_prefix", "plugin_prefix") + this.plugin.getMessagesConfig().getString("menus.settings.inventories.change.success", "menus.settings.inventories.change.success").replace("%title%", ColorUtil.colorizeString(message))));
        }
    }
}
