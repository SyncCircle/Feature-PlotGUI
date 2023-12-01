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
import com.plotsquared.core.plot.flag.implementations.UseFlag;
import com.plotsquared.core.plot.flag.types.BlockTypeWrapper;
import com.sk89q.worldedit.world.block.BlockTypes;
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

public class PlotSettingsInteractionGUI extends Gui {

    private KuchenCityPlugin plugin;

    private Player player;

    public PlotSettingsInteractionGUI(KuchenCityPlugin plugin, Player player, int page) {
        super(6, ColorUtil.colorizeString(plugin.getInventoryPlotGuiConfig().getString("menus.settings.inventories.interaction.title", "menus.settings.inventories.interaction.title")), Collections.emptySet());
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
        Plot plot = plotPlayer.getCurrentPlot();

        List<String> interactions = this.plugin.getInventoryPlotGuiConfig().getStringList("menus.settings.inventories.interaction.items");

        // Check and delete items from page-1.
        if(page != 1) {
            for(int i = 0; i < 28 * (page -1); i++) {
                interactions.remove(0);
            }
        }

        // Sets the button for the next page.
        if(interactions.size() > 28) {
            this.setItem(this.plugin.getInventoryPlotGuiConfig().getInt("menus.settings.inventories.interaction.next_page.slot"), dev.triumphteam.gui.builder.item.ItemBuilder.from(new ItemBuilder(Material.valueOf(this.plugin.getInventoryPlotGuiConfig().getString("menus.settings.inventories.interaction.next_page.material").toUpperCase()))
                    .displayName(ColorUtil.colorizeString(this.plugin.getInventoryPlotGuiConfig().getString("menus.settings.inventories.interaction.next_page.title", "menus.settings.inventories.interaction.next_page.title")))
                    .lore(ColorUtil.colorizeString(this.plugin.getInventoryPlotGuiConfig().getString("menus.settings.inventories.interaction.next_page.lore", "menus.settings.inventories.interaction.next_page.lore")).split("/n"))
                    .toItemStack()).flags(ItemFlag.values()).asGuiItem(event -> new PlotSettingsBiomeGUI(this.plugin, this.player, page +1).show()));
        }
        // Sets the button for the previous page.
        this.setItem(this.plugin.getInventoryPlotGuiConfig().getInt("menus.settings.inventories.interaction.back_page.slot"), dev.triumphteam.gui.builder.item.ItemBuilder.from(new ItemBuilder(Material.valueOf(this.plugin.getInventoryPlotGuiConfig().getString("menus.settings.inventories.interaction.back_page.material").toUpperCase()))
                .displayName(ColorUtil.colorizeString(this.plugin.getInventoryPlotGuiConfig().getString("menus.settings.inventories.interaction.back_page.title", "menus.settings.inventories.interaction.back_page.title")))
                .lore(ColorUtil.colorizeString(this.plugin.getInventoryPlotGuiConfig().getString("menus.settings.inventories.interaction.back_page.lore", "menus.settings.inventories.interaction.back_page.lore")).split("/n"))
                .toItemStack()).flags(ItemFlag.values()).asGuiItem(event -> {
            if(page >= 2) {
                new PlotSettingsBiomeGUI(this.plugin, this.player, page -1).show();
            } else {
                new PlotSettingsGUI(this.plugin, this.player).show();
            }
        }));

        for(String interaction : interactions) {
            if(slots.isEmpty()) {
                break;
            }

            String[] interactionString = interaction.split(";");
            Material material = Material.valueOf(interactionString[0].toUpperCase());

            // Create a list from all set blocks in use flag.
            List<BlockTypeWrapper> blockTypes = new ArrayList<>(plot.getFlag(GlobalFlagContainer.getInstance().getFlag(UseFlag.class)));
            BlockTypeWrapper blockType = BlockTypeWrapper.get(BlockTypes.get(material.name().toLowerCase()));

            // Create a GUI item for the material with a click event.
            // You can customize the item's appearance and behavior here.
            int slot = slots.remove(0);
            this.setItem(slot, dev.triumphteam.gui.builder.item.ItemBuilder.from(new ItemBuilder(material)
                    .displayName(ColorUtil.colorizeString(interactionString[1]))
                    .lore(ColorUtil.colorizeString(this.plugin.getInventoryPlotGuiConfig().getString("menus.settings.inventories.interaction.lore", "menus.settings.inventories.interaction.lore").replace("%active%", blockTypes.contains(blockType) ? "&a✔" : !blockTypes.contains(blockType) ? "&c✖" : "")).split("/n"))
                    .toItemStack()).flags(ItemFlag.values()).asGuiItem(event -> {
                // Check if the blockType already set.
                if(!blockTypes.contains(blockType)) {
                    blockTypes.add(blockType);
                } else {
                    blockTypes.remove(blockType);
                }
                // Set the BlockTypeWrapper list to the plot.
                if(!blockTypes.isEmpty()) {
                    plot.setFlag(GlobalFlagContainer.getInstance().getFlag(UseFlag.class).createFlagInstance(blockTypes));
                } else {
                    plot.removeFlag(UseFlag.class);
                }
                new PlotSettingsInteractionGUI(this.plugin, this.player, page).show();

                // Send feedback message that the flag is changed.
                this.player.sendMessage(ColorUtil.colorizeString(this.plugin.getConfig().getString("plugin_prefix", "plugin_prefix") + this.plugin.getMessagesConfig().getString("menus.settings.inventories.interaction.success", "menus.settings.inventories.interaction.success").replace("%block%", interactionString[1])));
            }));
        }
    }

    public void show() {
        this.open(this.player);
    }
}
