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
import de.kuchengames.city.KuchenCityPlugin;
import de.kuchengames.city.builder.ItemBuilder;
import de.kuchengames.city.builder.SkullBuilder;
import de.kuchengames.city.file.File;
import de.kuchengames.dependencies.util.ColorUtil;
import dev.triumphteam.gui.guis.Gui;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemFlag;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class PlotVisitGUI extends Gui {

    private KuchenCityPlugin plugin;

    private Player player;

    /**
     * Creates a new instance of PlotMembersGUI to manage members on plots.
     *
     * @param plugin The main plugin.
     * @param player The player for whom the GUI is displayed.
     * @param page The number of page.
     */
    public PlotVisitGUI(KuchenCityPlugin plugin, Player player, int page) {
        super(6, ColorUtil.colorizeString(plugin.getInventoryPlotGuiConfig().getString("menus.visit.title", "menus.visit.title")), Collections.emptySet());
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

        this.build(page);
    }

    private void build(int page) {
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

        // Create a list with all plots.
        List<Plot> plots = new ArrayList<>(plotPlayer.getPlotAreaAbs().getPlots().stream().filter(plot -> plot.getMembers().contains(plotPlayer.getUUID()) || plot.getTrusted().contains(plotPlayer.getUUID())).toList());
        /*for(Plot plot : plots) {
            if(!plot.getMembers().contains(plotPlayer.getUUID()) && !plot.getTrusted().contains(plotPlayer.getUUID())) {
                plots.remove(plot);
            }
        }*/

        // Check and delete items from page -1.
        if(page != 1) {
            for(int i = 0; i < 28 * (page -1); i++) {
                plots.remove(0);
            }
        }

        // Sets the button for the next page.
        if(plots.size() > 28) {
            this.setItem(this.plugin.getInventoryPlotGuiConfig().getInt("menus.visit.next_page.slot"), dev.triumphteam.gui.builder.item.ItemBuilder.from(new ItemBuilder(Material.valueOf(this.plugin.getInventoryPlotGuiConfig().getString("menus.visit.next_page.material").toUpperCase()))
                    .displayName(ColorUtil.colorizeString(this.plugin.getInventoryPlotGuiConfig().getString("menus.visit.next_page.title", "menus.visit.next_page.title")))
                    .lore(ColorUtil.colorizeString(this.plugin.getInventoryPlotGuiConfig().getString("menus.visit.next_page.lore", "menus.visit.next_page.lore")).split("/n"))
                    .toItemStack()).flags(ItemFlag.values()).asGuiItem(event -> new PlotVisitGUI(this.plugin, this.player, page +1).show()));
        }
        // Sets the button for the previous page.
        if(page >= 2) {
            this.setItem(this.plugin.getInventoryPlotGuiConfig().getInt("menus.visit.back_page.slot"), dev.triumphteam.gui.builder.item.ItemBuilder.from(new ItemBuilder(Material.valueOf(this.plugin.getInventoryPlotGuiConfig().getString("menus.visit.back_page.material").toUpperCase()))
                    .displayName(ColorUtil.colorizeString(this.plugin.getInventoryPlotGuiConfig().getString("menus.visit.back_page.title", "menus.visit.back_page.title")))
                    .lore(ColorUtil.colorizeString(this.plugin.getInventoryPlotGuiConfig().getString("menus.visit.back_page.lore", "menus.visit.back_page.lore")))
                    .toItemStack()).flags(ItemFlag.values()).asGuiItem(event -> new PlotVisitGUI(this.plugin, this.player, page -1).show()));
        } else {
            this.setItem(this.plugin.getInventoryPlotGuiConfig().getInt("menus.visit.back_page.slot"), dev.triumphteam.gui.builder.item.ItemBuilder.from(new ItemBuilder(Material.valueOf(this.plugin.getInventoryPlotGuiConfig().getString("menus.visit.back_page.material").toUpperCase()))
                    .displayName(ColorUtil.colorizeString(this.plugin.getInventoryPlotGuiConfig().getString("menus.visit.back_page.title", "menus.visit.back_page.title")))
                    .lore(ColorUtil.colorizeString(this.plugin.getInventoryPlotGuiConfig().getString("menus.visit.back_page.lore", "menus.visit.back_page.lore")).split("/n"))
                    .toItemStack()).flags(ItemFlag.values()).asGuiItem(event -> new PlotGUI(this.plugin, this.player).show()));
        }

        for(Plot plot : plots) {
            if(slots.isEmpty()) {
                break;
            }

            // Check if the plot cached and get the plotSetting.
            boolean isCached = false;
            if(!this.plugin.getPlotSettingService().getPlotSettings().containsKey(plot.getOwner())) {
                isCached = true;
                this.plugin.getPlotSettingService().load(plot.getOwner());
            }
            File.PlotSetting plotSetting = this.plugin.getPlotSettingService().getPlotSettings().get(plot.getOwner()).get(plot.getId());
            if(isCached) {
                this.plugin.getPlotSettingService().push(plot.getOwner());
            }

            // Create a GUI item for the material with a click event.
            // You can customize the item's appearance and behavior here.
            int slot = slots.remove(0);
            this.setItem(slot, dev.triumphteam.gui.builder.item.ItemBuilder.from(new SkullBuilder().skullOwner(plot.getOwner())
                    .displayName(ColorUtil.colorizeString(this.plugin.getPlotSettingService().getDefaultName(plot.getId())))
                    .lore(ColorUtil.colorizeString((plot.getMembers().contains(plotPlayer.getUUID()) ? this.plugin.getInventoryPlotGuiConfig().getString("menus.visit.items.lore.member", "menus.visit.items.lore.member") : plot.getTrusted().contains(plotPlayer.getUUID()) ? this.plugin.getInventoryPlotGuiConfig().getString("menus.visit.items.lore.trusted", "menus.visit.items.lore.trusted") : "").replace("%name%", plotSetting.getName())).split("/n"))
                    .toItemStack()).flags(ItemFlag.values()).asGuiItem(event -> {
                // Teleport if clicked.
                plot.teleportPlayer(plotPlayer, TeleportCause.COMMAND_CLUSTER_TELEPORT, null);
            }));
        }
    }

    public void show() {
        this.open(this.player);
    }
}
