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

package de.kuchengames.city.gui.plot.settings;

import com.plotsquared.core.PlotSquared;
import com.plotsquared.core.player.PlotPlayer;
import com.plotsquared.core.plot.Plot;
import com.plotsquared.core.plot.PlotId;
import com.plotsquared.core.plot.flag.GlobalFlagContainer;
import com.plotsquared.core.plot.flag.implementations.PlotTitleFlag;
import com.plotsquared.core.plot.flag.implementations.TitlesFlag;
import de.kuchengames.city.KuchenCityPlugin;
import de.kuchengames.city.builder.ItemBuilder;
import de.kuchengames.city.gui.PlotSettingsGUI;
import de.kuchengames.dependencies.util.ColorUtil;
import dev.triumphteam.gui.guis.Gui;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemFlag;

import java.util.*;
import java.util.concurrent.ScheduledFuture;

public class PlotSettingsTitleGUI extends Gui {

    private KuchenCityPlugin plugin;

    private Player player;

    public PlotSettingsTitleGUI(KuchenCityPlugin plugin, Player player) {
        super(3, ColorUtil.colorizeString(plugin.getInventoryPlotGuiConfig().getString("menus.settings.inventories.plot-title.title", "menus.settings.inventories.plot-title.title")), Collections.emptySet());
        this.disableAllInteractions();

        this.plugin = plugin;
        this.player = player;

        // Set up the GUI layout with filler items.
        // You can customize the layout based on your plugin's design.
        // It includes border and filler items.
        this.getFiller().fillBorder(dev.triumphteam.gui.builder.item.ItemBuilder.from(new ItemBuilder(Material.GRAY_STAINED_GLASS_PANE).displayName("").toItemStack()).flags(ItemFlag.values()).asGuiItem());
        this.getFiller().fill(dev.triumphteam.gui.builder.item.ItemBuilder.from(new ItemBuilder(Material.GRAY_STAINED_GLASS_PANE).displayName("").toItemStack()).flags(ItemFlag.values()).asGuiItem());
        this.setItem(1, dev.triumphteam.gui.builder.item.ItemBuilder.from(new ItemBuilder(Material.BLACK_STAINED_GLASS_PANE).displayName("").toItemStack()).flags(ItemFlag.values()).asGuiItem());
        this.setItem(7, dev.triumphteam.gui.builder.item.ItemBuilder.from(new ItemBuilder(Material.BLACK_STAINED_GLASS_PANE).displayName("").toItemStack()).flags(ItemFlag.values()).asGuiItem());
        this.setItem(9, dev.triumphteam.gui.builder.item.ItemBuilder.from(new ItemBuilder(Material.BLACK_STAINED_GLASS_PANE).displayName("").toItemStack()).flags(ItemFlag.values()).asGuiItem());
        this.setItem(17, dev.triumphteam.gui.builder.item.ItemBuilder.from(new ItemBuilder(Material.BLACK_STAINED_GLASS_PANE).displayName("").toItemStack()).flags(ItemFlag.values()).asGuiItem());
        this.setItem(19, dev.triumphteam.gui.builder.item.ItemBuilder.from(new ItemBuilder(Material.BLACK_STAINED_GLASS_PANE).displayName("").toItemStack()).flags(ItemFlag.values()).asGuiItem());
        this.setItem(25, dev.triumphteam.gui.builder.item.ItemBuilder.from(new ItemBuilder(Material.BLACK_STAINED_GLASS_PANE).displayName("").toItemStack()).flags(ItemFlag.values()).asGuiItem());

        this.build();
    }

    private void build() {
        List<Integer> slots = new ArrayList<>();

        // List all usable slots.
        int width = 9;
        int rows = 6;
        for (int row = 1; row < rows - 1; row++) {
            for (int column = 1; column < width - 1; column++) {
                int slotIndex = row * width + column;
                slots.add(slotIndex);
            }
        }

        // Define plotplayer.
        PlotPlayer plotPlayer = PlotSquared.platform().playerManager().getPlayerIfExists(this.player.getUniqueId());
        Plot plot = plotPlayer.getCurrentPlot();

        // Sets the button for the previous page.
        this.setItem(this.plugin.getInventoryPlotGuiConfig().getInt("menus.settings.inventories.plot-title.back_page.slot"), dev.triumphteam.gui.builder.item.ItemBuilder.from(new ItemBuilder(Material.valueOf(this.plugin.getInventoryPlotGuiConfig().getString("menus.settings.inventories.plot-title.back_page.material").toUpperCase()))
                .displayName(ColorUtil.colorizeString(this.plugin.getInventoryPlotGuiConfig().getString("menus.settings.inventories.plot-title.back_page.title", "menus.settings.inventories.plot-title.back_page.title")))
                .lore(ColorUtil.colorizeString(this.plugin.getInventoryPlotGuiConfig().getString("menus.settings.inventories.plot-title.back_page.lore", "menus.settings.inventories.plot-title.back_page.lore")).split("/n"))
                .toItemStack()).flags(ItemFlag.values()).asGuiItem(event -> new PlotSettingsGUI(this.plugin, this.player).show()));

        // Create interactive items and there click event.
        TitlesFlag.TitlesFlagValue titleFlag = plot.getFlag(GlobalFlagContainer.getInstance().getFlag(TitlesFlag.class));
        boolean titleFlagValue = titleFlag == TitlesFlag.TitlesFlagValue.NONE || titleFlag == TitlesFlag.TitlesFlagValue.TRUE;
        String plotTitleFlagValue = plot.getFlag(GlobalFlagContainer.getInstance().getFlag(PlotTitleFlag.class)).title();
        this.setItem(this.plugin.getInventoryPlotGuiConfig().getInt("menus.settings.inventories.plot-title.description-item.slot"), dev.triumphteam.gui.builder.item.ItemBuilder.from(new ItemBuilder(Material.valueOf(this.plugin.getInventoryPlotGuiConfig().getString("menus.settings.inventories.plot-title.description-item.material").toUpperCase()))
                .displayName(ColorUtil.colorizeString(this.plugin.getInventoryPlotGuiConfig().getString("menus.settings.inventories.plot-title.description-item.title", "menus.settings.inventories.plot-title.description-item.title")))
                .lore(ColorUtil.colorizeString(this.plugin.getInventoryPlotGuiConfig().getString("menus.settings.inventories.plot-title.description-item.lore", "menus.settings.inventories.plot-title.description-item.lore").replace("%title%", plotTitleFlagValue != null ? plotTitleFlagValue : this.plugin.getInventoryPlotGuiConfig().getString("menus.settings.inventories.plot-title.description-item.none_custom_title", "menus.settings.inventories.plot-title.description-item.none_custom_title"))).split("/n"))
                .toItemStack()).flags(ItemFlag.values()).asGuiItem());
        this.setItem(this.plugin.getInventoryPlotGuiConfig().getInt("menus.settings.inventories.plot-title.button.slot"), dev.triumphteam.gui.builder.item.ItemBuilder.from(new ItemBuilder(titleFlagValue ? Material.LIME_DYE : Material.RED_DYE)
                .displayName(ColorUtil.colorizeString(this.plugin.getInventoryPlotGuiConfig().getString("menus.settings.inventories.plot-title.button.title", "menus.settings.inventories.plot-title.button.title").replace("%state%", titleFlagValue ? "&a✔" : "&c✖")))
                .lore(ColorUtil.colorizeString(this.plugin.getInventoryPlotGuiConfig().getString("menus.settings.inventories.plot-title.button.lore", "menus.settings.inventories.plot-title.button.lore")).split("/n"))
                .toItemStack()).flags(ItemFlag.values()).asGuiItem(event -> {
                    if(!titleFlagValue) {
                        plot.setFlag(GlobalFlagContainer.getInstance().getFlag(TitlesFlag.class).createFlagInstance(TitlesFlag.TitlesFlagValue.TRUE));
                    } else {
                        plot.setFlag(GlobalFlagContainer.getInstance().getFlag(TitlesFlag.class).createFlagInstance(TitlesFlag.TitlesFlagValue.FALSE));
                    }
                    new PlotSettingsTitleGUI(this.plugin, this.player).show();
        }));
        this.setItem(this.plugin.getInventoryPlotGuiConfig().getInt("menus.settings.inventories.plot-title.change.slot"), dev.triumphteam.gui.builder.item.ItemBuilder.from(new ItemBuilder(Material.valueOf(this.plugin.getInventoryPlotGuiConfig().getString("menus.settings.inventories.plot-title.change.material", "menus.settings.inventories.plot-title.change.material")))
                .displayName(ColorUtil.colorizeString(this.plugin.getInventoryPlotGuiConfig().getString("menus.settings.inventories.plot-title.change.title", "menus.settings.inventories.plot-title.change.title")))
                .lore(ColorUtil.colorizeString(this.plugin.getInventoryPlotGuiConfig().getString("menus.settings.inventories.plot-title.change.lore", "menus.settings.inventories.plot-title.change.lore")).split("/n"))
                .toItemStack()).flags(ItemFlag.values()).asGuiItem(event -> {
                    this.plugin.getPlotSettingService().getPlotTitleChangeList().remove(this.player.getUniqueId());

            ScheduledFuture<?> schedule = this.plugin.getScheduler().asyncSchedule(() -> {
                this.plugin.getPlotSettingService().getPlotTitleChangeList().remove(this.player.getUniqueId());
                this.player.sendMessage(ColorUtil.colorizeString(this.plugin.getConfig().getString("plugin_prefix", "plugin_prefix") + this.plugin.getMessagesConfig().getString("menus.settings.inventories.change.cancel", "menus.settings.inventories.change.cancel")));
            }, 15 * 1000);
            Map<PlotId, ScheduledFuture<?>> map = new HashMap<>();
            map.put(plot.getId(), schedule);
            this.plugin.getPlotSettingService().getPlotTitleChangeList().put(this.player.getUniqueId(), map);

            this.player.closeInventory();
            this.player.sendMessage(ColorUtil.colorizeString(this.plugin.getConfig().getString("plugin_prefix", "plugin_prefix") + this.plugin.getMessagesConfig().getString("menus.settings.inventories.change.progress", "menus.settings.inventories.change.progress")));
        }));
        this.setItem(this.plugin.getInventoryPlotGuiConfig().getInt("menus.settings.inventories.plot-title.reset.slot"), dev.triumphteam.gui.builder.item.ItemBuilder.from(new ItemBuilder(Material.valueOf(this.plugin.getInventoryPlotGuiConfig().getString("menus.settings.inventories.plot-title.reset.material")))
                .displayName(ColorUtil.colorizeString(this.plugin.getInventoryPlotGuiConfig().getString("menus.settings.inventories.plot-title.reset.title", "menus.settings.inventories.plot-title.reset.title")))
                .lore(ColorUtil.colorizeString(this.plugin.getInventoryPlotGuiConfig().getString("menus.settings.inventories.plot-title.reset.lore", "menus.settings.inventories.plot-title.reset.lore")).split("/n"))
                .toItemStack()).flags(ItemFlag.values()).asGuiItem(event -> {
                    plot.removeFlag(GlobalFlagContainer.getInstance().getFlag(PlotTitleFlag.class));
                    this.player.closeInventory();
                    this.player.sendMessage(ColorUtil.colorizeString(this.plugin.getConfig().getString("plugin_prefix", "plugin_prefix") + this.plugin.getMessagesConfig().getString("menus.settings.inventories.reset.success", "menus.settings.inventories.reset.success")));
        }));
    }

    public void show() {
        this.open(this.player);
    }
}
