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
import com.plotsquared.core.plot.flag.GlobalFlagContainer;
import com.plotsquared.core.plot.flag.implementations.PvpFlag;
import com.plotsquared.core.plot.flag.implementations.TitlesFlag;
import de.kuchengames.city.KuchenCityPlugin;
import de.kuchengames.city.builder.ItemBuilder;
import de.kuchengames.city.gui.PlotSettingsGUI;
import de.kuchengames.dependencies.util.ColorUtil;
import dev.triumphteam.gui.guis.Gui;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemFlag;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class PlotSettingsFlagGUI extends Gui {

    private KuchenCityPlugin plugin;

    private Player player;

    public PlotSettingsFlagGUI(KuchenCityPlugin plugin, Player player) {
        super(5, ColorUtil.colorizeString(plugin.getInventoryPlotGuiConfig().getString("menus.settings.inventories.flag.title", "menus.settings.inventories.flag.title")), Collections.emptySet());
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
        this.setItem(36, dev.triumphteam.gui.builder.item.ItemBuilder.from(new ItemBuilder(Material.BLACK_STAINED_GLASS_PANE).displayName("").toItemStack()).flags(ItemFlag.values()).asGuiItem());
        this.setItem(44, dev.triumphteam.gui.builder.item.ItemBuilder.from(new ItemBuilder(Material.BLACK_STAINED_GLASS_PANE).displayName("").toItemStack()).flags(ItemFlag.values()).asGuiItem());
        this.setItem(46, dev.triumphteam.gui.builder.item.ItemBuilder.from(new ItemBuilder(Material.BLACK_STAINED_GLASS_PANE).displayName("").toItemStack()).flags(ItemFlag.values()).asGuiItem());
        this.setItem(52, dev.triumphteam.gui.builder.item.ItemBuilder.from(new ItemBuilder(Material.BLACK_STAINED_GLASS_PANE).displayName("").toItemStack()).flags(ItemFlag.values()).asGuiItem());

        this.build();
    }

    private void build() {
        // Define plotplayer.
        PlotPlayer plotPlayer = PlotSquared.platform().playerManager().getPlayerIfExists(this.player.getUniqueId());
        Plot plot = plotPlayer.getCurrentPlot();

        // Sets the button for the previous page.
        this.setItem(this.plugin.getInventoryPlotGuiConfig().getInt("menus.settings.inventories.flag.back_page.slot"), dev.triumphteam.gui.builder.item.ItemBuilder.from(new ItemBuilder(Material.valueOf(this.plugin.getInventoryPlotGuiConfig().getString("menus.settings.inventories.flag.back_page.material").toUpperCase()))
                .displayName(ColorUtil.colorizeString(this.plugin.getInventoryPlotGuiConfig().getString("menus.settings.inventories.flag.back_page.title", "menus.settings.inventories.flag.back_page.title")))
                .lore(ColorUtil.colorizeString(this.plugin.getInventoryPlotGuiConfig().getString("menus.settings.inventories.flag.back_page.lore", "menus.settings.inventories.flag.back_page.lore")).split("/n"))
                .toItemStack()).flags(ItemFlag.values()).asGuiItem(event -> new PlotSettingsGUI(this.plugin, this.player).show()));

        // Create interactive items for flags and there click event.
        // Flags: PVE, pvp, explosion, redstone, day/night, fly, vehicle interact.
        if(this.player.hasPermission("plots.set.flag.pvp.*")) {
            boolean pvpFlagValue = plot.getFlag(GlobalFlagContainer.getInstance().getFlag(PvpFlag.class));
            this.setItem(this.plugin.getInventoryPlotGuiConfig().getInt("menus.settings.inventories.flag.pvp.description-item.slot"), dev.triumphteam.gui.builder.item.ItemBuilder.from(new ItemBuilder(Material.valueOf(this.plugin.getInventoryPlotGuiConfig().getString("menus.settings.inventories.flag.pvp.description-item.material").toUpperCase()))
                    .displayName(ColorUtil.colorizeString(this.plugin.getInventoryPlotGuiConfig().getString("menus.settings.inventories.flag.pvp.description-item.title", "menus.settings.inventories.flag.pvp.description-item.title")))
                    .lore(ColorUtil.colorizeString(this.plugin.getInventoryPlotGuiConfig().getString("menus.settings.inventories.flag.pvp.description-item.lore", "menus.settings.inventories.flag.pvp.description-item.lore")).split("/n"))
                    .toItemStack()).flags(ItemFlag.values()).asGuiItem());
            this.setItem(this.plugin.getInventoryPlotGuiConfig().getInt("menus.settings.inventories.flag.pvp.button.slot"), dev.triumphteam.gui.builder.item.ItemBuilder.from(new ItemBuilder(Material.valueOf(this.plugin.getInventoryPlotGuiConfig().getString("menus.settings.inventories.flag.pvp.button.material").toUpperCase()))
                    .displayName(ColorUtil.colorizeString(this.plugin.getInventoryPlotGuiConfig().getString("menus.settings.inventories.flag.pvp.button.title", "menus.settings.inventories.flag.pvp.button.title").replace("%state%", pvpFlagValue ? "&a✔" : "&c✖")))
                    .lore(ColorUtil.colorizeString(this.plugin.getInventoryPlotGuiConfig().getString("menus.settings.inventories.flag.pvp.button.lore", "menus.settings.inventories.flag.pvp.button.lore")).split("/n"))
                    .toItemStack()).flags(ItemFlag.values()).asGuiItem(event -> {
                        if(!pvpFlagValue) {
                            plot.setFlag(GlobalFlagContainer.getInstance().getFlag(PvpFlag.class).createFlagInstance(true));
                        } else {
                            plot.setFlag(GlobalFlagContainer.getInstance().getFlag(PvpFlag.class).createFlagInstance(false ));
                        }
            }));
        }


    }

    public void show() {
        this.open(this.player);
    }
}
