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
import org.bukkit.Material;
import org.bukkit.entity.Player;

import java.util.Collections;

public class PlotGUI extends Gui {

    private KuchenCityPlugin plugin;

    private Player player;

    public PlotGUI(KuchenCityPlugin plugin, Player player) {
        super(5, plugin.getInventoryPlotGuiConfig().getString("menus.plotgui.title", "menus.plotgui.title"), Collections.emptySet());
        this.disableAllInteractions();

        this.plugin = plugin;
        this.player = player;

        this.getFiller().fillBorder(dev.triumphteam.gui.builder.item.ItemBuilder.from(new ItemBuilder(Material.GRAY_STAINED_GLASS_PANE).displayName("").toItemStack()).asGuiItem());
        this.getFiller().fill(dev.triumphteam.gui.builder.item.ItemBuilder.from(new ItemBuilder(Material.GRAY_STAINED_GLASS_PANE).displayName("").toItemStack()).asGuiItem());
        this.setItem(1, dev.triumphteam.gui.builder.item.ItemBuilder.from(new ItemBuilder(Material.BLACK_STAINED_GLASS_PANE).displayName("").toItemStack()).asGuiItem());
        this.setItem(7, dev.triumphteam.gui.builder.item.ItemBuilder.from(new ItemBuilder(Material.BLACK_STAINED_GLASS_PANE).displayName("").toItemStack()).asGuiItem());
        this.setItem(9, dev.triumphteam.gui.builder.item.ItemBuilder.from(new ItemBuilder(Material.BLACK_STAINED_GLASS_PANE).displayName("").toItemStack()).asGuiItem());
        this.setItem(17, dev.triumphteam.gui.builder.item.ItemBuilder.from(new ItemBuilder(Material.BLACK_STAINED_GLASS_PANE).displayName("").toItemStack()).asGuiItem());
        this.setItem(27, dev.triumphteam.gui.builder.item.ItemBuilder.from(new ItemBuilder(Material.BLACK_STAINED_GLASS_PANE).displayName("").toItemStack()).asGuiItem());
        this.setItem(35, dev.triumphteam.gui.builder.item.ItemBuilder.from(new ItemBuilder(Material.BLACK_STAINED_GLASS_PANE).displayName("").toItemStack()).asGuiItem());
        this.setItem(37, dev.triumphteam.gui.builder.item.ItemBuilder.from(new ItemBuilder(Material.BLACK_STAINED_GLASS_PANE).displayName("").toItemStack()).asGuiItem());
        this.setItem(43, dev.triumphteam.gui.builder.item.ItemBuilder.from(new ItemBuilder(Material.BLACK_STAINED_GLASS_PANE).displayName("").toItemStack()).asGuiItem());

        this.build();
    }

    private void build() {
        this.setItem(this.plugin.getMessageConfig().getInt("menus.plotgui.members.slot"), dev.triumphteam.gui.builder.item.ItemBuilder.from(new ItemBuilder(Material.valueOf(this.plugin.getMessageConfig().getString("menus.plotgui.members.material"))).displayName(this.plugin.getMessageConfig().getString("menus.plotgui.members.title")).lore(this.plugin.getMessageConfig().getString("menus.plotgui.members.lore")).toItemStack()).asGuiItem());
        this.setItem(this.plugin.getMessageConfig().getInt("menus.plotgui.plots.slot"), dev.triumphteam.gui.builder.item.ItemBuilder.from(new ItemBuilder(Material.valueOf(this.plugin.getMessageConfig().getString("menus.plotgui.plots.material"))).displayName(this.plugin.getMessageConfig().getString("menus.plotgui.plots.title")).lore(this.plugin.getMessageConfig().getString("menus.plotgui.plots.lore")).toItemStack()).asGuiItem());
        this.setItem(this.plugin.getMessageConfig().getInt("menus.plotgui.visit.slot"), dev.triumphteam.gui.builder.item.ItemBuilder.from(new ItemBuilder(Material.valueOf(this.plugin.getMessageConfig().getString("menus.plotgui.visit.material"))).displayName(this.plugin.getMessageConfig().getString("menus.plotgui.visit.title")).lore(this.plugin.getMessageConfig().getString("menus.plotgui.visit.lore")).toItemStack()).asGuiItem());
        this.setItem(this.plugin.getMessageConfig().getInt("menus.plotgui.create.slot"), dev.triumphteam.gui.builder.item.ItemBuilder.from(new ItemBuilder(Material.valueOf(this.plugin.getMessageConfig().getString("menus.plotgui.create.material"))).displayName(this.plugin.getMessageConfig().getString("menus.plotgui.create.title")).lore(this.plugin.getMessageConfig().getString("menus.plotgui.create.lore")).toItemStack()).asGuiItem());
        this.setItem(this.plugin.getMessageConfig().getInt("menus.plotgui.settings.slot"), dev.triumphteam.gui.builder.item.ItemBuilder.from(new ItemBuilder(Material.valueOf(this.plugin.getMessageConfig().getString("menus.plotgui.settings.material"))).displayName(this.plugin.getMessageConfig().getString("menus.plotgui.settings.title")).lore(this.plugin.getMessageConfig().getString("menus.plotgui.settings.lore")).toItemStack()).asGuiItem());
        this.setItem(this.plugin.getInventoryPlotGuiConfig().getInt("menus.plotgui.create.slot"), dev.triumphteam.gui.builder.item.ItemBuilder.from(new ItemBuilder(Material.valueOf(this.plugin.getInventoryPlotGuiConfig().getString("menus.plotgui.create.material")))
                .displayName(this.plugin.getInventoryPlotGuiConfig().getString("menus.plotgui.create.title"))
                .lore(this.plugin.getInventoryPlotGuiConfig().getString("menus.plotgui.create.lore"))
                .toItemStack()).asGuiItem(event -> {
            new PlotCreateGUI(this.plugin, this.player).show();
    }

    public void show() {
        this.open(this.player);
    }
}
