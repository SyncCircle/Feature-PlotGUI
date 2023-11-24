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

import com.plotsquared.core.PlotSquared;
import com.plotsquared.core.events.TeleportCause;
import com.plotsquared.core.player.PlotPlayer;
import com.plotsquared.core.plot.Plot;
import com.plotsquared.core.plot.PlotArea;
import com.plotsquared.core.plot.PlotId;
import de.kuchengames.city.KuchenCityPlugin;
import de.kuchengames.city.builder.ItemBuilder;
import dev.triumphteam.gui.guis.Gui;
import net.md_5.bungee.api.ChatColor;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemFlag;

import java.util.Collections;

public class PlotCreateGUI extends Gui {

    private KuchenCityPlugin plugin;

    private Player player;

    public PlotCreateGUI(KuchenCityPlugin plugin, Player player) {
        super(3, ChatColor.translateAlternateColorCodes('&', plugin.getInventoryPlotGuiConfig().getString("menus.plotgui.create.title", "menus.plotgui.create.title")), Collections.emptySet());
        this.disableAllInteractions();

        this.plugin = plugin;
        this.player = player;

        this.getFiller().fillBorder(dev.triumphteam.gui.builder.item.ItemBuilder.from(new ItemBuilder(Material.GRAY_STAINED_GLASS_PANE).displayName("").toItemStack()).flags(ItemFlag.HIDE_ITEM_SPECIFICS).asGuiItem());
        this.getFiller().fill(dev.triumphteam.gui.builder.item.ItemBuilder.from(new ItemBuilder(Material.GRAY_STAINED_GLASS_PANE).displayName("").toItemStack()).flags(ItemFlag.HIDE_ITEM_SPECIFICS).asGuiItem());
        this.setItem(1, dev.triumphteam.gui.builder.item.ItemBuilder.from(new ItemBuilder(Material.BLACK_STAINED_GLASS_PANE).displayName("").toItemStack()).flags(ItemFlag.HIDE_ITEM_SPECIFICS).asGuiItem());
        this.setItem(7, dev.triumphteam.gui.builder.item.ItemBuilder.from(new ItemBuilder(Material.BLACK_STAINED_GLASS_PANE).displayName("").toItemStack()).flags(ItemFlag.HIDE_ITEM_SPECIFICS).asGuiItem());
        this.setItem(9, dev.triumphteam.gui.builder.item.ItemBuilder.from(new ItemBuilder(Material.BLACK_STAINED_GLASS_PANE).displayName("").toItemStack()).flags(ItemFlag.HIDE_ITEM_SPECIFICS).asGuiItem());
        this.setItem(17, dev.triumphteam.gui.builder.item.ItemBuilder.from(new ItemBuilder(Material.BLACK_STAINED_GLASS_PANE).displayName("").toItemStack()).flags(ItemFlag.HIDE_ITEM_SPECIFICS).asGuiItem());
        this.setItem(19, dev.triumphteam.gui.builder.item.ItemBuilder.from(new ItemBuilder(Material.BLACK_STAINED_GLASS_PANE).displayName("").toItemStack()).flags(ItemFlag.HIDE_ITEM_SPECIFICS).asGuiItem());
        this.setItem(25, dev.triumphteam.gui.builder.item.ItemBuilder.from(new ItemBuilder(Material.BLACK_STAINED_GLASS_PANE).displayName("").toItemStack()).flags(ItemFlag.HIDE_ITEM_SPECIFICS).asGuiItem());

        this.build();
    }

    private void build() {
        this.setItem(this.plugin.getInventoryPlotGuiConfig().getInt("menus.create.claim.slot"), dev.triumphteam.gui.builder.item.ItemBuilder.from(new ItemBuilder(Material.valueOf(this.plugin.getInventoryPlotGuiConfig().getString("menus.create.claim.material")))
                .displayName(ChatColor.translateAlternateColorCodes('&', this.plugin.getInventoryPlotGuiConfig().getString("menus.create.claim.title", "menus.create.claim.title")))
                .lore(ChatColor.translateAlternateColorCodes('&', this.plugin.getInventoryPlotGuiConfig().getString("menus.create.claim.lore", "menus.create.claim.lore")).split("/n"))
                .toItemStack()).flags(ItemFlag.HIDE_ITEM_SPECIFICS).asGuiItem(event -> {
            PlotPlayer plotPlayer = PlotSquared.platform().playerManager().getPlayerIfExists(this.player.getUniqueId());
            Plot plot = plotPlayer.getCurrentPlot();

            if(plot == null) {
                return;
            }
            if(plotPlayer.getPlotCount() >= plotPlayer.getAllowedPlots() || plotPlayer.getPlotCount() >= 100) {
                this.player.sendMessage(ChatColor.translateAlternateColorCodes('&', this.plugin.getConfig().getString("plugin_prefix", "plugin_prefix")
                        + " "
                        + this.plugin.getMessagesConfig().getString("menus.create.plot_limit", "menus.create.plot_limit")));
                this.player.closeInventory();
                return;
            }
            if(plot.hasOwner()) {
                this.player.sendMessage(this.plugin.getConfig().getString("plugin_prefix", "plugin_prefix")
                        + " "
                        + this.plugin.getMessagesConfig().getString("menus.create.has_owner", "menus.create.has_owner"));
                this.player.closeInventory();
                return;
            }

            if(plot.canClaim(plotPlayer)) {
                plot.claim(plotPlayer, false, null, true, false);
                this.player.closeInventory();
                plot.teleportPlayer(plotPlayer, TeleportCause.COMMAND_CLAIM, null);
            }
        }));
        this.setItem(this.plugin.getInventoryPlotGuiConfig().getInt("menus.create.auto.slot"), dev.triumphteam.gui.builder.item.ItemBuilder.from(new ItemBuilder(Material.valueOf(this.plugin.getInventoryPlotGuiConfig().getString("menus.create.auto.material")))
                .displayName(ChatColor.translateAlternateColorCodes('&', this.plugin.getInventoryPlotGuiConfig().getString("menus.create.auto.title", "menus.create.auto.title")))
                .lore(ChatColor.translateAlternateColorCodes('&',this.plugin.getInventoryPlotGuiConfig().getString("menus.create.auto.lore", "menus.create.auto.lore")).split("/n"))
                .toItemStack()).flags(ItemFlag.HIDE_ITEM_SPECIFICS).asGuiItem(event -> {
            PlotPlayer plotPlayer = PlotSquared.platform().playerManager().getPlayerIfExists(this.player.getUniqueId());

            if(plotPlayer.getPlotCount() >= plotPlayer.getAllowedPlots() || plotPlayer.getPlotCount() >= this.plugin.getConfig().getInt("max_plots", 100)) {
                this.player.sendMessage(ChatColor.translateAlternateColorCodes('&', this.plugin.getConfig().getString("plugin_prefix", "plugin_prefix")
                        + " "
                        + this.plugin.getMessagesConfig().getString("menus.create.plot_limit", "menus.create.plot_limit")));
                this.player.closeInventory();
                return;
            }

            PlotArea plotArea = PlotSquared.platform().plotAreaManager().getPlotArea(plotPlayer.getLocation());
            if(plotArea == null) {
                return;
            }
            Plot plot = plotArea.getNextFreePlot(plotPlayer, PlotId.of(0, 0));

            if(plot.canClaim(plotPlayer)) {
                plot.claim(plotPlayer, false, null, true, true);
                this.player.closeInventory();
                plot.teleportPlayer(plotPlayer, TeleportCause.COMMAND_AUTO, null);
            }
        }));
        this.setItem(this.plugin.getInventoryPlotGuiConfig().getInt("menus.create.plots.slot"), dev.triumphteam.gui.builder.item.ItemBuilder.from(new ItemBuilder(Material.valueOf(this.plugin.getInventoryPlotGuiConfig().getString("menus.create.plots.material")))
                .displayName(ChatColor.translateAlternateColorCodes('&', this.plugin.getInventoryPlotGuiConfig().getString("menus.create.plots.title", "menus.create.plots.title")))
                .lore(ChatColor.translateAlternateColorCodes('&', this.plugin.getInventoryPlotGuiConfig().getString("menus.create.plots.lore", "menus.create.plots.lore").replace("%available_plots%", String.valueOf(PlotSquared.platform().playerManager().getPlayerIfExists(this.player.getUniqueId()).getAllowedPlots() - PlotSquared.platform().playerManager().getPlayerIfExists(this.player.getUniqueId()).getPlotCount()))).split("/n"))
                .toItemStack()).flags(ItemFlag.HIDE_ITEM_SPECIFICS).asGuiItem());
        this.setItem(this.plugin.getInventoryPlotGuiConfig().getInt("menus.create.back_page.slot"), dev.triumphteam.gui.builder.item.ItemBuilder.from(new ItemBuilder(Material.valueOf(this.plugin.getInventoryPlotGuiConfig().getString("menus.create.back_page.material").toUpperCase()))
                .displayName(ChatColor.translateAlternateColorCodes('&', this.plugin.getInventoryPlotGuiConfig().getString("menus.create.back_page.title", "menus.create.back_page.title")))
                .lore(ChatColor.translateAlternateColorCodes('&', this.plugin.getInventoryPlotGuiConfig().getString("menus.create.back_page.lore", "menus.create.back_page.lore")).split("/n"))
                .toItemStack()).flags(ItemFlag.HIDE_ITEM_SPECIFICS).asGuiItem(event -> new PlotGUI(this.plugin, this.player).show()));
    }

    public void show() {
        this.open(this.player);
    }
}
