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
import org.bukkit.Material;
import org.bukkit.entity.Player;

import java.util.ArrayList;
import java.util.Arrays;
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
     */
    public BorderGUI(KuchenCityPlugin plugin, Player player) {
        super(6, plugin.getInventoryConfig().getString("menus.border.title", "menus.border.title"), Collections.emptySet());
        this.disableAllInteractions();

        this.plugin = plugin;
        this.player = player;

        // Set up the GUI layout with filler items.
        // You can customize the layout based on your plugin's design.
        // It includes border and filler items.
        this.getFiller().fillBorder(dev.triumphteam.gui.builder.item.ItemBuilder.from(new ItemBuilder(Material.GRAY_STAINED_GLASS_PANE).displayName("").toItemStack()).asGuiItem());
        this.getFiller().fill(dev.triumphteam.gui.builder.item.ItemBuilder.from(new ItemBuilder(Material.GRAY_STAINED_GLASS_PANE).displayName("").toItemStack()).asGuiItem());
        this.setItem(1, dev.triumphteam.gui.builder.item.ItemBuilder.from(new ItemBuilder(Material.BLACK_STAINED_GLASS_PANE).displayName("").toItemStack()).asGuiItem());
        this.setItem(7, dev.triumphteam.gui.builder.item.ItemBuilder.from(new ItemBuilder(Material.BLACK_STAINED_GLASS_PANE).displayName("").toItemStack()).asGuiItem());
        this.setItem(9, dev.triumphteam.gui.builder.item.ItemBuilder.from(new ItemBuilder(Material.BLACK_STAINED_GLASS_PANE).displayName("").toItemStack()).asGuiItem());
        this.setItem(17, dev.triumphteam.gui.builder.item.ItemBuilder.from(new ItemBuilder(Material.BLACK_STAINED_GLASS_PANE).displayName("").toItemStack()).asGuiItem());
        this.setItem(36, dev.triumphteam.gui.builder.item.ItemBuilder.from(new ItemBuilder(Material.BLACK_STAINED_GLASS_PANE).displayName("").toItemStack()).asGuiItem());
        this.setItem(44, dev.triumphteam.gui.builder.item.ItemBuilder.from(new ItemBuilder(Material.BLACK_STAINED_GLASS_PANE).displayName("").toItemStack()).asGuiItem());
        this.setItem(46, dev.triumphteam.gui.builder.item.ItemBuilder.from(new ItemBuilder(Material.BLACK_STAINED_GLASS_PANE).displayName("").toItemStack()).asGuiItem());
        this.setItem(52, dev.triumphteam.gui.builder.item.ItemBuilder.from(new ItemBuilder(Material.BLACK_STAINED_GLASS_PANE).displayName("").toItemStack()).asGuiItem());

        this.build();
    }

    /**
     * Builds the contents of the BorderGUI based on the plugin's configuration.
     */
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

        for(String item : this.plugin.getInventoryConfig().getStringList("menus.border.items")) {
            if(slots.isEmpty()) {
                break;
            }
            String[] itemString = item.split(";");
            Material material = Material.valueOf(itemString[0]);

            // Create a GUI item for the material with a click event.
            // You can customize the item's appearance and behavior here.
            int slot = slots.remove(0);
            this.setItem(slot, dev.triumphteam.gui.builder.item.ItemBuilder.from(new ItemBuilder(material)
                    .displayName(itemString[1] + " §7(" + (this.player.hasPermission("city.border." + material.name()) ? "§a✔" : "§c✘") + "§7)")
                    .lore(this.plugin.getInventoryConfig().getString("menus.border.lore", "menus.border.lore"))
                    .toItemStack()).asGuiItem(event -> {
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
                    return;
                }
                if(!plot.getOwners().contains(this.player.getUniqueId()) && !plot.getTrusted().contains(this.player.getUniqueId()) && !this.player.hasPermission("city.border.admin")) {
                    return;
                }

                // Apply the border pattern
                Pattern pattern = ConfigurationUtil.BLOCK_BUCKET.parseString(material.name()).toPattern();
                plot.getPlotModificationManager().setComponent("border", pattern, plotPlayer, null);
                this.player.closeInventory();
                this.player.sendMessage(this.plugin.getConfig().getString("plugin_prefix", "plugin_prefix")
                        + " "
                        + this.plugin.getMessagesConfig().getString("menus.border.success", "menus.border.success").replace("%border%", itemString[1]));
            }));
        }
    }

    public void show() {
        this.open(this.player);
    }
}
