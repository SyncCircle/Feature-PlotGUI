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
import com.sk89q.worldedit.world.biome.BiomeType;
import com.sk89q.worldedit.world.biome.BiomeTypes;
import de.kuchengames.city.KuchenCityPlugin;
import de.kuchengames.city.builder.ItemBuilder;
import de.kuchengames.city.gui.PlotSettingsGUI;
import de.kuchengames.city.util.StringUtil;
import de.kuchengames.dependencies.util.ColorUtil;
import dev.triumphteam.gui.guis.Gui;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemFlag;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class PlotSettingsBiomeGUI extends Gui {

    private KuchenCityPlugin plugin;

    private Player player;

    public PlotSettingsBiomeGUI(KuchenCityPlugin plugin, Player player, int page) {
        super(6, ColorUtil.colorizeString(plugin.getInventoryPlotGuiConfig().getString("menus.settings.inventories.biome.title", "menus.settings.inventories.biome.title")), Collections.emptySet());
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

        List<BiomeType> biomeTypes = new ArrayList<>(BiomeTypes.values());

        // Check and delete items from page-1.
        if(page != 1) {
            for(int i = 0; i < 28 * (page -1); i++) {
                biomeTypes.remove(0);
            }
        }

        // Sets the button for the next page.
        if(biomeTypes.size() > 28) {
            this.setItem(this.plugin.getInventoryPlotGuiConfig().getInt("menus.settings.inventories.biome.next_page.slot"), dev.triumphteam.gui.builder.item.ItemBuilder.from(new ItemBuilder(Material.valueOf(this.plugin.getInventoryPlotGuiConfig().getString("menus.settings.inventories.biome.next_page.material").toUpperCase()))
                    .displayName(ColorUtil.colorizeString(this.plugin.getInventoryPlotGuiConfig().getString("menus.settings.inventories.biome.next_page.title", "menus.settings.inventories.biome.next_page.title")))
                    .lore(ColorUtil.colorizeString(this.plugin.getInventoryPlotGuiConfig().getString("menus.settings.inventories.biome.next_page.lore", "menus.settings.inventories.biome.next_page.lore")).split("/n"))
                    .toItemStack()).flags(ItemFlag.values()).asGuiItem(event -> new PlotSettingsBiomeGUI(this.plugin, this.player, page +1).show()));
        }
        // Sets the button for the previous page.
        this.setItem(this.plugin.getInventoryPlotGuiConfig().getInt("menus.settings.inventories.biome.back_page.slot"), dev.triumphteam.gui.builder.item.ItemBuilder.from(new ItemBuilder(Material.valueOf(this.plugin.getInventoryPlotGuiConfig().getString("menus.settings.inventories.biome.back_page.material").toUpperCase()))
                .displayName(ColorUtil.colorizeString(this.plugin.getInventoryPlotGuiConfig().getString("menus.settings.inventories.biome.back_page.title", "menus.settings.inventories.biome.back_page.title")))
                .lore(ColorUtil.colorizeString(this.plugin.getInventoryPlotGuiConfig().getString("menus.settings.inventories.biome.back_page.lore", "menus.settings.inventories.biome.back_page.lore")).split("/n"))
                .toItemStack()).flags(ItemFlag.values()).asGuiItem(event -> {
            if(page >= 2) {
                new PlotSettingsBiomeGUI(this.plugin, this.player, page -1).show();
            } else {
                new PlotSettingsGUI(this.plugin, this.player).show();
            }
        }));

        List<String> biomeWithoutMaterial = new ArrayList<>();
        for(BiomeType biomeType : biomeTypes) {
            if(slots.isEmpty()) {
                break;
            }
            String biomeIdWithoutPrefix = biomeType.getId().split(":")[1];
            if(!this.player.hasPermission("plots.set.biome." + biomeIdWithoutPrefix)) {
                return;
            }
            Material material = Material.matchMaterial(this.plugin.getInventoryPlotGuiConfig().getString("menus.settings.inventories.biome.items." + biomeIdWithoutPrefix, "menus.settings.inventories.biome.items." + biomeIdWithoutPrefix).toUpperCase());
            if(material == null) {
                material = Material.GRASS_BLOCK;
                biomeWithoutMaterial.add(biomeIdWithoutPrefix);
            }

            // Create a GUI item for the material with a click event.
            // You can customize the item's appearance and behavior here.
            int slot = slots.remove(0);
            this.setItem(slot, dev.triumphteam.gui.builder.item.ItemBuilder.from(new ItemBuilder(material)
                    .displayName(StringUtil.toPascalCase(biomeIdWithoutPrefix))
                    .lore(ColorUtil.colorizeString(this.plugin.getInventoryPlotGuiConfig().getString("menus.settings.inventories.biome.lore", "menus.settings.inventories.biome.lore")).split("/n"))
                    .toItemStack()).flags(ItemFlag.values()).asGuiItem(event -> {
                // Set plot biome.
                plot.getPlotModificationManager().setBiome(biomeType, () -> {});

                // Send feedback message that the biome changed.
                this.player.sendMessage(ColorUtil.colorizeString(this.plugin.getConfig().getString("plugin_prefix", "plugin_prefix") + this.plugin.getMessagesConfig().getString("menus.settings.inventories.biome.success", "menus.settings.inventories.biome.success").replace("%biome%", StringUtil.toPascalCase(biomeIdWithoutPrefix))));
            }));
        }
        if(!biomeWithoutMaterial.isEmpty()) {
            Bukkit.getConsoleSender().sendMessage("§c" + this.player.getName() + " (" + this.player.getUniqueId() + ") have open the biome inventory and the following biome aren't set in inventory-plotgui.yml...\n§c" + biomeWithoutMaterial);
        }
    }

    public void show() {
        this.open(this.player);
    }
}
