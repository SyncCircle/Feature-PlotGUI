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
import de.kuchengames.city.builder.ItemBuilder;
import dev.triumphteam.gui.guis.Gui;
import net.md_5.bungee.api.ChatColor;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemFlag;

import java.util.Collections;

public class PlotGUI extends Gui {

    private KuchenCityPlugin plugin;

    private Player player;

    /**
     * Creates a new instance of WallGUI for change the plot wall.
     *
     * @param plugin The main plugin.
     * @param player The player for whom the GUI is displayed.
     */
    public PlotGUI(KuchenCityPlugin plugin, Player player) {
        super(5, ChatColor.translateAlternateColorCodes('&', plugin.getInventoryPlotGuiConfig().getString("menus.plotgui.title", "menus.plotgui.title")), Collections.emptySet());
        this.disableAllInteractions();

        this.plugin = plugin;
        this.player = player;

        // Set up the GUI layout with filler items.
        // You can customize the layout based on your plugin's design.
        // It includes border and filler items.
        this.getFiller().fillBorder(dev.triumphteam.gui.builder.item.ItemBuilder.from(new ItemBuilder(Material.GRAY_STAINED_GLASS_PANE).displayName("").toItemStack()).flags(ItemFlag.HIDE_ITEM_SPECIFICS).asGuiItem());
        this.getFiller().fill(dev.triumphteam.gui.builder.item.ItemBuilder.from(new ItemBuilder(Material.GRAY_STAINED_GLASS_PANE).displayName("").toItemStack()).flags(ItemFlag.HIDE_ITEM_SPECIFICS).asGuiItem());
        this.setItem(1, dev.triumphteam.gui.builder.item.ItemBuilder.from(new ItemBuilder(Material.BLACK_STAINED_GLASS_PANE).displayName("").toItemStack()).flags(ItemFlag.HIDE_ITEM_SPECIFICS).asGuiItem());
        this.setItem(7, dev.triumphteam.gui.builder.item.ItemBuilder.from(new ItemBuilder(Material.BLACK_STAINED_GLASS_PANE).displayName("").toItemStack()).flags(ItemFlag.HIDE_ITEM_SPECIFICS).asGuiItem());
        this.setItem(9, dev.triumphteam.gui.builder.item.ItemBuilder.from(new ItemBuilder(Material.BLACK_STAINED_GLASS_PANE).displayName("").toItemStack()).flags(ItemFlag.HIDE_ITEM_SPECIFICS).asGuiItem());
        this.setItem(17, dev.triumphteam.gui.builder.item.ItemBuilder.from(new ItemBuilder(Material.BLACK_STAINED_GLASS_PANE).displayName("").toItemStack()).flags(ItemFlag.HIDE_ITEM_SPECIFICS).asGuiItem());
        this.setItem(27, dev.triumphteam.gui.builder.item.ItemBuilder.from(new ItemBuilder(Material.BLACK_STAINED_GLASS_PANE).displayName("").toItemStack()).flags(ItemFlag.HIDE_ITEM_SPECIFICS).asGuiItem());
        this.setItem(35, dev.triumphteam.gui.builder.item.ItemBuilder.from(new ItemBuilder(Material.BLACK_STAINED_GLASS_PANE).displayName("").toItemStack()).flags(ItemFlag.HIDE_ITEM_SPECIFICS).asGuiItem());
        this.setItem(37, dev.triumphteam.gui.builder.item.ItemBuilder.from(new ItemBuilder(Material.BLACK_STAINED_GLASS_PANE).displayName("").toItemStack()).flags(ItemFlag.HIDE_ITEM_SPECIFICS).asGuiItem());
        this.setItem(43, dev.triumphteam.gui.builder.item.ItemBuilder.from(new ItemBuilder(Material.BLACK_STAINED_GLASS_PANE).displayName("").toItemStack()).flags(ItemFlag.HIDE_ITEM_SPECIFICS).asGuiItem());

        this.build();
    }

    /**
     * Builds the contents of the WallGUI based on the plugin's configuration.
     */
    private void build() {
        // Set item for the 'Members' option.
        this.setItem(this.plugin.getInventoryPlotGuiConfig().getInt("menus.plotgui.members.slot"), dev.triumphteam.gui.builder.item.ItemBuilder.from(new ItemBuilder(Material.valueOf(this.plugin.getInventoryPlotGuiConfig().getString("menus.plotgui.members.material")))
                .displayName(ChatColor.translateAlternateColorCodes('&', this.plugin.getInventoryPlotGuiConfig().getString("menus.plotgui.members.title")))
                .lore(ChatColor.translateAlternateColorCodes('&', this.plugin.getInventoryPlotGuiConfig().getString("menus.plotgui.members.lore")).split("/n"))
                .toItemStack()).flags(ItemFlag.HIDE_ITEM_SPECIFICS).asGuiItem(event -> new PlotMembersGUI(this.plugin, this.player, 1).show()));

        // Set item for the 'Plots' option.
        this.setItem(this.plugin.getInventoryPlotGuiConfig().getInt("menus.plotgui.plots.slot"), dev.triumphteam.gui.builder.item.ItemBuilder.from(new ItemBuilder(Material.valueOf(this.plugin.getInventoryPlotGuiConfig().getString("menus.plotgui.plots.material")))
                .displayName(ChatColor.translateAlternateColorCodes('&', this.plugin.getInventoryPlotGuiConfig().getString("menus.plotgui.plots.title")))
                .lore(ChatColor.translateAlternateColorCodes('&', this.plugin.getInventoryPlotGuiConfig().getString("menus.plotgui.plots.lore")).split("/n"))
                .toItemStack()).flags(ItemFlag.HIDE_ITEM_SPECIFICS).asGuiItem(event -> new PlotPlotsGUI(this.plugin, this.player, 1).show()));

        // Set item for the 'Visit' option.
        this.setItem(this.plugin.getInventoryPlotGuiConfig().getInt("menus.plotgui.visit.slot"), dev.triumphteam.gui.builder.item.ItemBuilder.from(new ItemBuilder(Material.valueOf(this.plugin.getInventoryPlotGuiConfig().getString("menus.plotgui.visit.material")))
                .displayName(ChatColor.translateAlternateColorCodes('&', this.plugin.getInventoryPlotGuiConfig().getString("menus.plotgui.visit.title")))
                .lore(ChatColor.translateAlternateColorCodes('&', this.plugin.getInventoryPlotGuiConfig().getString("menus.plotgui.visit.lore")).split("/n"))
                .toItemStack()).flags(ItemFlag.HIDE_ITEM_SPECIFICS).asGuiItem(event -> new PlotVisitGUI(this.plugin, this.player, 1).show()));

        // Set item for the 'Create' option.
        this.setItem(this.plugin.getInventoryPlotGuiConfig().getInt("menus.plotgui.create.slot"), dev.triumphteam.gui.builder.item.ItemBuilder.from(new ItemBuilder(Material.valueOf(this.plugin.getInventoryPlotGuiConfig().getString("menus.plotgui.create.material")))
                .displayName(ChatColor.translateAlternateColorCodes('&', this.plugin.getInventoryPlotGuiConfig().getString("menus.plotgui.create.title", "menus.plotgui.create.title")))
                .lore(ChatColor.translateAlternateColorCodes('&', this.plugin.getInventoryPlotGuiConfig().getString("menus.plotgui.create.lore", "menus.plotgui.create.lore")).split("/n"))
                .toItemStack()).flags(ItemFlag.HIDE_ITEM_SPECIFICS).asGuiItem(event -> new PlotCreateGUI(this.plugin, this.player).show()));

        // Set item for the 'Settings' option.
        this.setItem(this.plugin.getInventoryPlotGuiConfig().getInt("menus.plotgui.settings.slot"), dev.triumphteam.gui.builder.item.ItemBuilder.from(new ItemBuilder(Material.valueOf(this.plugin.getInventoryPlotGuiConfig().getString("menus.plotgui.settings.material")))
                .displayName(ChatColor.translateAlternateColorCodes('&', this.plugin.getInventoryPlotGuiConfig().getString("menus.plotgui.settings.title")))
                .lore(ChatColor.translateAlternateColorCodes('&', this.plugin.getInventoryPlotGuiConfig().getString("menus.plotgui.settings.lore")).split("/n"))
                .toItemStack()).flags(ItemFlag.HIDE_ITEM_SPECIFICS).asGuiItem(event -> new PlotSettingsGUI(this.plugin, this.player)));
    }

    public void show() {
        this.open(this.player);
    }
}
