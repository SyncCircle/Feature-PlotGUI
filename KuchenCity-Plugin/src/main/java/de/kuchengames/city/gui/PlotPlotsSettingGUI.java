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
import de.kuchengames.city.file.File;
import dev.triumphteam.gui.guis.Gui;
import net.md_5.bungee.api.ChatColor;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemFlag;

import java.util.*;
import java.util.concurrent.ScheduledFuture;

public class PlotPlotsSettingGUI extends Gui {

    private KuchenCityPlugin plugin;

    private Player player;

    /**
     * Creates a new instance of PlotPlotsGUI to manage plots.
     *
     * @param plugin The main plugin.
     * @param player The player for whom the GUI is displayed.
     * @param page The number of page.
     */
    public PlotPlotsSettingGUI(KuchenCityPlugin plugin, Player player, int page, File.PlotSetting plotSetting) {
        super(6, ChatColor.translateAlternateColorCodes('&', plugin.getInventoryPlotGuiConfig().getString("menus.plots.setting.title", "menus.plots.setting.title")), Collections.emptySet());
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
        this.setItem(36, dev.triumphteam.gui.builder.item.ItemBuilder.from(new ItemBuilder(Material.BLACK_STAINED_GLASS_PANE).displayName("").toItemStack()).flags(ItemFlag.HIDE_ITEM_SPECIFICS).asGuiItem());
        this.setItem(44, dev.triumphteam.gui.builder.item.ItemBuilder.from(new ItemBuilder(Material.BLACK_STAINED_GLASS_PANE).displayName("").toItemStack()).flags(ItemFlag.HIDE_ITEM_SPECIFICS).asGuiItem());
        this.setItem(46, dev.triumphteam.gui.builder.item.ItemBuilder.from(new ItemBuilder(Material.BLACK_STAINED_GLASS_PANE).displayName("").toItemStack()).flags(ItemFlag.HIDE_ITEM_SPECIFICS).asGuiItem());
        this.setItem(52, dev.triumphteam.gui.builder.item.ItemBuilder.from(new ItemBuilder(Material.BLACK_STAINED_GLASS_PANE).displayName("").toItemStack()).flags(ItemFlag.HIDE_ITEM_SPECIFICS).asGuiItem());

        this.build(page, plotSetting);
    }

    private void build(int page, File.PlotSetting plotSetting) {
        List<Integer> slots = new ArrayList<>();

        // List all usable slots.
        int width = 9; // Chest width
        int startX = 1; // Start on the x-axis
        int startY = 1; // Start on the y-axis
        int endX = 4; // End on the x-axis
        int endY = 3; // End on the y-axis
        for (int line = startY; line <= endY; line++) {
            for (int column = startX; column <= endX; column++) {
                int slotIndex = line * width + column;
                slots.add(slotIndex);
            }
        }

        // Sets the icon from the plotSetting.
        this.setItem(this.plugin.getInventoryPlotGuiConfig().getInt("menus.plots.setting.icon.slot"), dev.triumphteam.gui.builder.item.ItemBuilder.from(new ItemBuilder(plotSetting.getIcon())
                .displayName(ChatColor.translateAlternateColorCodes('&', this.plugin.getInventoryPlotGuiConfig().getString("menus.plots.setting.icon.title", "menus.plots.setting.icon.title")))
                .toItemStack()).flags(ItemFlag.HIDE_ITEM_SPECIFICS).asGuiItem());
        // Sets the button for rename plot.
        this.setItem(this.plugin.getInventoryPlotGuiConfig().getInt("menus.plots.setting.rename.slot"), dev.triumphteam.gui.builder.item.ItemBuilder.from(new ItemBuilder(Material.valueOf(this.plugin.getInventoryPlotGuiConfig().getString("menus.plots.setting.rename.material")))
                .displayName(ChatColor.translateAlternateColorCodes('&', this.plugin.getInventoryPlotGuiConfig().getString("menus.plots.setting.rename.title", "menus.plots.setting.rename.title")))
                .lore(ChatColor.translateAlternateColorCodes('&', this.plugin.getInventoryPlotGuiConfig().getString("menus.plots.setting.rename.lore", "menus.plots.setting.rename.lore")).split("/n"))
                .toItemStack()).flags(ItemFlag.HIDE_ITEM_SPECIFICS).asGuiItem(event -> {
                    this.plugin.getPlotSettingService().getRenameList().remove(this.player.getUniqueId());

                    ScheduledFuture<?> schedule = this.plugin.getScheduler().asyncSchedule(() -> {
                        this.plugin.getPlotSettingService().getRenameList().remove(this.player.getUniqueId());
                        this.player.sendMessage(ChatColor.translateAlternateColorCodes('&', this.plugin.getConfig().getString("plugin_prefix", "plugin_prefix") + this.plugin.getMessagesConfig().getString("menus.plots.rename.cancel", "menus.plots.rename.cancel")));
                    }, 15 * 1000);
                    Map<File.PlotSetting, ScheduledFuture<?>> map = new HashMap<>();
                    map.put(plotSetting, schedule);
                    this.plugin.getPlotSettingService().getRenameList().put(this.player.getUniqueId(), map);

                    this.player.closeInventory();
                    this.player.sendMessage(ChatColor.translateAlternateColorCodes('&', this.plugin.getConfig().getString("plugin_prefix", "plugin_prefix") + this.plugin.getMessagesConfig().getString("menus.plots.rename.progress", "menus.plots.rename.progress")));
        }));

        // Sets the button for the previous page.
        this.setItem(this.plugin.getInventoryPlotGuiConfig().getInt("menus.plots.setting.back_page.slot"), dev.triumphteam.gui.builder.item.ItemBuilder.from(new ItemBuilder(Material.valueOf(this.plugin.getInventoryPlotGuiConfig().getString("menus.plots.setting.back_page.material")))
                .displayName(ChatColor.translateAlternateColorCodes('&', this.plugin.getInventoryPlotGuiConfig().getString("menus.plots.setting.back_page.title", "menus.plots.setting.back_page.title")))
                .lore(ChatColor.translateAlternateColorCodes('&', this.plugin.getInventoryPlotGuiConfig().getString("menus.plots.setting.back_page.lore", "menus.plots.setting.back_page.lore")).split("/n"))
                .toItemStack()).flags(ItemFlag.HIDE_ITEM_SPECIFICS).asGuiItem(event -> new PlotPlotsGUI(this.plugin, this.player, 1).show()));

        List<String> items = this.plugin.getInventoryPlotGuiConfig().getStringList("menus.plots.setting.items");
        // Check and delete items from page-1.
        if(page != 1) {
            for(int i = 0; i < 12 * (page -1); i++) {
                items.remove(0);
            }
        }

        // Sets the button for the next item page.
        if(items.size() > 12) {
            this.setItem(this.plugin.getInventoryPlotGuiConfig().getInt("menus.plots.setting.item.next_page.slot"), dev.triumphteam.gui.builder.item.ItemBuilder.from(new ItemBuilder(Material.valueOf(this.plugin.getInventoryPlotGuiConfig().getString("menus.plots.setting.item.next_page.material").toUpperCase()))
                    .displayName(ChatColor.translateAlternateColorCodes('&', this.plugin.getInventoryPlotGuiConfig().getString("menus.plots.setting.item.next_page.title", "menus.plots.setting.item.next_page.title")))
                    .lore(ChatColor.translateAlternateColorCodes('&', this.plugin.getInventoryPlotGuiConfig().getString("menus.plots.setting.item.next_page.lore", "menus.plots.setting.item.next_page.lore")).split("/n"))
                    .toItemStack()).flags(ItemFlag.HIDE_ITEM_SPECIFICS).asGuiItem(event -> new PlotPlotsSettingGUI(this.plugin, this.player, page +1, plotSetting).show()));
        }
        // Sets the button for the previous item page.
        if(page >= 2) {
            this.setItem(this.plugin.getInventoryPlotGuiConfig().getInt("menus.plots.setting.item.back_page.slot"), dev.triumphteam.gui.builder.item.ItemBuilder.from(new ItemBuilder(Material.valueOf(this.plugin.getInventoryPlotGuiConfig().getString("menus.plots.setting.item.back_page.material").toUpperCase()))
                    .displayName(ChatColor.translateAlternateColorCodes('&', this.plugin.getInventoryPlotGuiConfig().getString("menus.plots.setting.item.back_page.title", "menus.plots.setting.item.back_page.title")))
                    .lore(ChatColor.translateAlternateColorCodes('&', this.plugin.getInventoryPlotGuiConfig().getString("menus.plots.setting.item.back_page.lore", "menus.plots.setting.item.back_page.lore")).split("/n"))
                    .toItemStack()).flags(ItemFlag.HIDE_ITEM_SPECIFICS).asGuiItem(event -> new PlotPlotsSettingGUI(this.plugin, this.player, page -1, plotSetting).show()));
        }

        // Set all items in the inventory.
        for(String item : items) {
            if(slots.isEmpty()) {
                break;
            }
            String[] itemString = item.split(";");
            Material material = Material.valueOf(itemString[0].toUpperCase());

            // Create a GUI item for the material with a click event.
            // You can customize the item's appearance and behavior here.
            int slot = slots.remove(0);
            this.setItem(slot, dev.triumphteam.gui.builder.item.ItemBuilder.from(new ItemBuilder(material)
                    .displayName(ChatColor.translateAlternateColorCodes('&', itemString[1] + " §7(" + (this.player.hasPermission("city.icon." + material.name()) ? "§a✔" : "§c✘") + "§7)"))
                    .lore(ChatColor.translateAlternateColorCodes('&', this.plugin.getInventoryPlotGuiConfig().getString("menus.plots.setting.item.lore", "menus.plots.setting.item.lore")).split("/n"))
                    .toItemStack()).flags(ItemFlag.HIDE_ITEM_SPECIFICS).asGuiItem(event -> {
                        if(!this.player.hasPermission("city.icon." + material.name())) {
                            return;
                        }

                        // Set the new icon and send a feedback message.
                        plotSetting.setIcon(material);
                        this.plugin.getPlotSettingService().getPlotSettings().get(player.getUniqueId()).replace(plotSetting.plotId, plotSetting);
                        new PlotPlotsSettingGUI(this.plugin, this.player, page, plotSetting).show();
                        this.player.sendMessage(ChatColor.translateAlternateColorCodes('&', this.plugin.getConfig().getString("plugin_prefix", "plugin_prefix") + this.plugin.getMessagesConfig().getString("menus.plots.icon.success", "menus.plots.icon.success").replace("%icon%", itemString[1])));
            }));
        }
    }

    public void show() {
        this.open(this.player);
    }
}
