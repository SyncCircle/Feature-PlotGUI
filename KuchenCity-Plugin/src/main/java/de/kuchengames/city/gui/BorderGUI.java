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
import com.plotsquared.core.configuration.ConfigurationUtil;
import com.plotsquared.core.player.PlotPlayer;
import com.plotsquared.core.plot.Plot;
import com.sk89q.worldedit.function.pattern.Pattern;
import de.kuchengames.city.KuchenCityPlugin;
import de.kuchengames.city.builder.ItemBuilder;
import dev.triumphteam.gui.guis.Gui;
import net.md_5.bungee.api.ChatColor;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemFlag;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class BorderGUI extends Gui {
    private KuchenCityPlugin plugin;

    private Player player;


    /**
     * Creates a new instance of BorderGUI for change the plot border.
     *
     * @param plugin The main plugin.
     * @param player The player for whom the GUI is displayed.
     * @param page The number of page.
     */
    public BorderGUI(KuchenCityPlugin plugin, Player player, int page) {
        super(6, ChatColor.translateAlternateColorCodes('&', plugin.getInventoryPlotGuiConfig().getString("menus.border.title", "menus.border.title") + " §8- §7" + page), Collections.emptySet());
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

        this.build(page);
    }

    /**
     * Builds the contents of the BorderGUI based on the plugin's configuration.
     */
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

        List<String> items = this.plugin.getInventoryPlotGuiConfig().getStringList("menus.border.items");
        // Check and delete items from page-1.
        if(page != 1) {
            for(int i = 0; i < 28 * (page -1); i++) {
                items.remove(0);
            }
        }

        // Sets the button for the next page.
        if(items.size() > 28) {
            this.setItem(this.plugin.getInventoryPlotGuiConfig().getInt("menus.border.next_page.slot"), dev.triumphteam.gui.builder.item.ItemBuilder.from(new ItemBuilder(Material.valueOf(this.plugin.getInventoryPlotGuiConfig().getString("menus.border.next_page.material").toUpperCase()))
                    .displayName(ChatColor.translateAlternateColorCodes('&', this.plugin.getInventoryPlotGuiConfig().getString("menus.border.next_page.title", "menus.border.next_page.title")))
                    .lore(ChatColor.translateAlternateColorCodes('&', this.plugin.getInventoryPlotGuiConfig().getString("menus.border.next_page.lore", "menus.border.next_page.lore")).split("/n"))
                    .toItemStack()).flags(ItemFlag.HIDE_ITEM_SPECIFICS).asGuiItem(event -> new BorderGUI(this.plugin, this.player, page +1).show()));
        }
        // Sets the button for the previous page.
        if(page >= 2) {
            this.setItem(this.plugin.getInventoryPlotGuiConfig().getInt("menus.border.back_page.slot"), dev.triumphteam.gui.builder.item.ItemBuilder.from(new ItemBuilder(Material.valueOf(this.plugin.getInventoryPlotGuiConfig().getString("menus.border.back_page.material").toUpperCase()))
                    .displayName(ChatColor.translateAlternateColorCodes('&', this.plugin.getInventoryPlotGuiConfig().getString("menus.border.back_page.title", "menus.border.back_page.title")))
                    .lore(ChatColor.translateAlternateColorCodes('&', this.plugin.getInventoryPlotGuiConfig().getString("menus.border.back_page.lore", "menus.border.back_page.lore")).split("/n"))
                    .toItemStack()).flags(ItemFlag.HIDE_ITEM_SPECIFICS).asGuiItem(event -> new BorderGUI(this.plugin, this.player, page -1).show()));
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
                    .displayName(ChatColor.translateAlternateColorCodes('&', itemString[1] + " §7(" + (this.player.hasPermission("city.border." + material.name()) ? "§a✔" : "§c✘") + "§7)"))
                    .lore(ChatColor.translateAlternateColorCodes('&', this.plugin.getInventoryPlotGuiConfig().getString("menus.border.lore", "menus.border.lore")).split("/n"))
                    .toItemStack()).flags(ItemFlag.HIDE_ITEM_SPECIFICS).asGuiItem(event -> {
                // Handle the item click event, typically applying border patterns to plots.
                // You can customize the behavior based on your plugin's functionality.
                if(!this.player.hasPermission("city.border." + material.name())) {
                    return;
                }

                // Define the plotplayer
                PlotPlayer plotPlayer = PlotSquared.platform().playerManager().getPlayerIfExists(this.player.getUniqueId());
                Plot plot = plotPlayer.getCurrentPlot();

                // Check player permission
                if(plot == null) {
                    return;
                }
                if(!plot.hasOwner()) {
                    this.player.sendMessage(this.plugin.getConfig().getString("plugin_prefix", "plugin_prefix")
                            + " "
                            + this.plugin.getMessagesConfig().getString("menus.border.has_not_owner", "menus.border.has_not_owner"));
                    this.player.closeInventory();
                    return;
                }
                if(!plot.getOwners().contains(this.player.getUniqueId()) && !plot.getTrusted().contains(this.player.getUniqueId()) && !this.player.hasPermission("city.border.admin")) {
                    this.player.sendMessage(ChatColor.translateAlternateColorCodes('&', this.plugin.getConfig().getString("plugin_prefix", "plugin_prefix")
                            + " "
                            + this.plugin.getMessagesConfig().getString("menus.border.no_permission", "menus.border.no_permission")));
                    this.player.closeInventory();
                    return;
                }

                // Apply the border pattern
                Pattern pattern = ConfigurationUtil.BLOCK_BUCKET.parseString(material.name()).toPattern();
                plot.getPlotModificationManager().setComponent("border", pattern, plotPlayer, null);
                this.player.closeInventory();
                this.player.sendMessage(ChatColor.translateAlternateColorCodes('&', this.plugin.getConfig().getString("plugin_prefix", "plugin_prefix")
                        + " "
                        + this.plugin.getMessagesConfig().getString("menus.border.success", "menus.border.success").replace("%border%", itemString[1])));
            }));
        }
    }

    public void show() {
        this.open(this.player);
    }
}
