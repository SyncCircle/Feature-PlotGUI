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
import com.plotsquared.core.plot.flag.implementations.*;
import de.kuchengames.city.KuchenCityPlugin;
import de.kuchengames.city.builder.ItemBuilder;
import de.kuchengames.city.gui.PlotSettingsGUI;
import de.kuchengames.dependencies.util.ColorUtil;
import dev.triumphteam.gui.guis.Gui;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemFlag;

import java.util.Collections;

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
        this.setItem(27, dev.triumphteam.gui.builder.item.ItemBuilder.from(new ItemBuilder(Material.BLACK_STAINED_GLASS_PANE).displayName("").toItemStack()).flags(ItemFlag.values()).asGuiItem());
        this.setItem(35, dev.triumphteam.gui.builder.item.ItemBuilder.from(new ItemBuilder(Material.BLACK_STAINED_GLASS_PANE).displayName("").toItemStack()).flags(ItemFlag.values()).asGuiItem());
        this.setItem(37, dev.triumphteam.gui.builder.item.ItemBuilder.from(new ItemBuilder(Material.BLACK_STAINED_GLASS_PANE).displayName("").toItemStack()).flags(ItemFlag.values()).asGuiItem());
        this.setItem(43, dev.triumphteam.gui.builder.item.ItemBuilder.from(new ItemBuilder(Material.BLACK_STAINED_GLASS_PANE).displayName("").toItemStack()).flags(ItemFlag.values()).asGuiItem());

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
            this.setItem(this.plugin.getInventoryPlotGuiConfig().getInt("menus.settings.inventories.flag.pvp.button.slot"), dev.triumphteam.gui.builder.item.ItemBuilder.from(new ItemBuilder(pvpFlagValue ? Material.LIME_DYE : Material.RED_DYE)
                    .displayName(ColorUtil.colorizeString(this.plugin.getInventoryPlotGuiConfig().getString("menus.settings.inventories.flag.pvp.button.title", "menus.settings.inventories.flag.pvp.button.title").replace("%state%", pvpFlagValue ? "&a✔" : "&c✖")))
                    .lore(ColorUtil.colorizeString(this.plugin.getInventoryPlotGuiConfig().getString("menus.settings.inventories.flag.pvp.button.lore", "menus.settings.inventories.flag.pvp.button.lore")).split("/n"))
                    .toItemStack()).flags(ItemFlag.values()).asGuiItem(event -> {
                        if(!pvpFlagValue) {
                            plot.setFlag(GlobalFlagContainer.getInstance().getFlag(PvpFlag.class).createFlagInstance(true));
                        } else {
                            plot.setFlag(GlobalFlagContainer.getInstance().getFlag(PvpFlag.class).createFlagInstance(false));
                        }
                        new PlotSettingsFlagGUI(this.plugin, this.player).show();
            }));
        }
        if(this.player.hasPermission("plots.set.flag.redstone.*")) {
            boolean redstoneFlagValue = plot.getFlag(GlobalFlagContainer.getInstance().getFlag(RedstoneFlag.class));
            System.out.println(redstoneFlagValue);
            this.setItem(this.plugin.getInventoryPlotGuiConfig().getInt("menus.settings.inventories.flag.redstone.description-item.slot"), dev.triumphteam.gui.builder.item.ItemBuilder.from(new ItemBuilder(Material.valueOf(this.plugin.getInventoryPlotGuiConfig().getString("menus.settings.inventories.flag.redstone.description-item.material").toUpperCase()))
                    .displayName(ColorUtil.colorizeString(this.plugin.getInventoryPlotGuiConfig().getString("menus.settings.inventories.flag.redstone.description-item.title", "menus.settings.inventories.flag.redstone.description-item.title")))
                    .lore(ColorUtil.colorizeString(this.plugin.getInventoryPlotGuiConfig().getString("menus.settings.inventories.flag.redstone.description-item.lore", "menus.settings.inventories.flag.redstone.description-item.lore")).split("/n"))
                    .toItemStack()).flags(ItemFlag.values()).asGuiItem());
            this.setItem(this.plugin.getInventoryPlotGuiConfig().getInt("menus.settings.inventories.flag.redstone.button.slot"), dev.triumphteam.gui.builder.item.ItemBuilder.from(new ItemBuilder(redstoneFlagValue ? Material.LIME_DYE : Material.RED_DYE)
                    .displayName(ColorUtil.colorizeString(this.plugin.getInventoryPlotGuiConfig().getString("menus.settings.inventories.flag.redstone.button.title", "menus.settings.inventories.flag.redstone.button.title").replace("%state%", redstoneFlagValue ? "&a✔" : "&c✖")))
                    .lore(ColorUtil.colorizeString(this.plugin.getInventoryPlotGuiConfig().getString("menus.settings.inventories.flag.redstone.button.lore", "menus.settings.inventories.flag.redstone.button.lore")).split("/n"))
                    .toItemStack()).flags(ItemFlag.values()).asGuiItem(event -> {
                        if(!redstoneFlagValue) {
                            plot.setFlag(GlobalFlagContainer.getInstance().getFlag(RedstoneFlag.class).createFlagInstance(true));
                        } else {
                            plot.setFlag(GlobalFlagContainer.getInstance().getFlag(RedstoneFlag.class).createFlagInstance(false));
                        }
                        new PlotSettingsFlagGUI(this.plugin, this.player).show();
            }));
        }
        if(this.player.hasPermission("plots.set.flag.pve.*")) {
            boolean pveFlagValue = plot.getFlag(GlobalFlagContainer.getInstance().getFlag(PveFlag.class));
            this.setItem(this.plugin.getInventoryPlotGuiConfig().getInt("menus.settings.inventories.flag.pve.description-item.slot"), dev.triumphteam.gui.builder.item.ItemBuilder.from(new ItemBuilder(Material.valueOf(this.plugin.getInventoryPlotGuiConfig().getString("menus.settings.inventories.flag.pve.description-item.material").toUpperCase()))
                    .displayName(ColorUtil.colorizeString(this.plugin.getInventoryPlotGuiConfig().getString("menus.settings.inventories.flag.pve.description-item.title", "menus.settings.inventories.flag.pve.description-item.title")))
                    .lore(ColorUtil.colorizeString(this.plugin.getInventoryPlotGuiConfig().getString("menus.settings.inventories.flag.pve.description-item.lore", "menus.settings.inventories.flag.pve.description-item.lore")).split("/n"))
                    .toItemStack()).flags(ItemFlag.values()).asGuiItem());
            this.setItem(this.plugin.getInventoryPlotGuiConfig().getInt("menus.settings.inventories.flag.pve.button.slot"), dev.triumphteam.gui.builder.item.ItemBuilder.from(new ItemBuilder(pveFlagValue ? Material.LIME_DYE : Material.RED_DYE)
                    .displayName(ColorUtil.colorizeString(this.plugin.getInventoryPlotGuiConfig().getString("menus.settings.inventories.flag.pve.button.title", "menus.settings.inventories.flag.pve.button.title").replace("%state%", pveFlagValue ? "&a✔" : "&c✖")))
                    .lore(ColorUtil.colorizeString(this.plugin.getInventoryPlotGuiConfig().getString("menus.settings.inventories.flag.pve.button.lore", "menus.settings.inventories.flag.pve.button.lore")).split("/n"))
                    .toItemStack()).flags(ItemFlag.values()).asGuiItem(event -> {
                        if(!pveFlagValue) {
                            plot.setFlag(GlobalFlagContainer.getInstance().getFlag(PveFlag.class).createFlagInstance(true));
                        } else {
                            plot.setFlag(GlobalFlagContainer.getInstance().getFlag(PveFlag.class).createFlagInstance(false));
                        }
                        new PlotSettingsFlagGUI(this.plugin, this.player).show();
            }));
        }
        if(this.player.hasPermission("plots.set.flag.fly.*")) {
            FlyFlag.FlyStatus flyFlag = plot.getFlag(GlobalFlagContainer.getInstance().getFlag(FlyFlag.class));
            boolean flyFlagValue = flyFlag == FlyFlag.FlyStatus.ENABLED;
            this.setItem(this.plugin.getInventoryPlotGuiConfig().getInt("menus.settings.inventories.flag.fly.description-item.slot"), dev.triumphteam.gui.builder.item.ItemBuilder.from(new ItemBuilder(Material.valueOf(this.plugin.getInventoryPlotGuiConfig().getString("menus.settings.inventories.flag.fly.description-item.material").toUpperCase()))
                    .displayName(ColorUtil.colorizeString(this.plugin.getInventoryPlotGuiConfig().getString("menus.settings.inventories.flag.fly.description-item.title", "menus.settings.inventories.flag.fly.description-item.title")))
                    .lore(ColorUtil.colorizeString(this.plugin.getInventoryPlotGuiConfig().getString("menus.settings.inventories.flag.fly.description-item.lore", "menus.settings.inventories.flag.fly.description-item.lore")).split("/n"))
                    .toItemStack()).flags(ItemFlag.values()).asGuiItem());
            this.setItem(this.plugin.getInventoryPlotGuiConfig().getInt("menus.settings.inventories.flag.fly.button.slot"), dev.triumphteam.gui.builder.item.ItemBuilder.from(new ItemBuilder(flyFlagValue ? Material.LIME_DYE : Material.RED_DYE)
                    .displayName(ColorUtil.colorizeString(this.plugin.getInventoryPlotGuiConfig().getString("menus.settings.inventories.flag.fly.button.title", "menus.settings.inventories.flag.fly.button.title").replace("%state%", flyFlagValue ? "&a✔" : "&c✖")))
                    .lore(ColorUtil.colorizeString(this.plugin.getInventoryPlotGuiConfig().getString("menus.settings.inventories.flag.fly.button.lore", "menus.settings.inventories.flag.fly.button.lore")).split("/n"))
                    .toItemStack()).flags(ItemFlag.values()).asGuiItem(event -> {
                        if(!flyFlagValue) {
                            plot.setFlag(GlobalFlagContainer.getInstance().getFlag(FlyFlag.class).createFlagInstance(FlyFlag.FlyStatus.ENABLED));
                        } else {
                            plot.setFlag(GlobalFlagContainer.getInstance().getFlag(FlyFlag.class).createFlagInstance(FlyFlag.FlyStatus.DISABLED));
                        }
                        new PlotSettingsFlagGUI(this.plugin, this.player).show();
            }));
        }
        if(this.player.hasPermission("plots.set.flag.explosion.*")) {
            boolean explosionFlagValue = plot.getFlag(GlobalFlagContainer.getInstance().getFlag(ExplosionFlag.class));
            this.setItem(this.plugin.getInventoryPlotGuiConfig().getInt("menus.settings.inventories.flag.explosion.description-item.slot"), dev.triumphteam.gui.builder.item.ItemBuilder.from(new ItemBuilder(Material.valueOf(this.plugin.getInventoryPlotGuiConfig().getString("menus.settings.inventories.flag.explosion.description-item.material").toUpperCase()))
                    .displayName(ColorUtil.colorizeString(this.plugin.getInventoryPlotGuiConfig().getString("menus.settings.inventories.flag.explosion.description-item.title", "menus.settings.inventories.flag.explosion.description-item.title")))
                    .lore(ColorUtil.colorizeString(this.plugin.getInventoryPlotGuiConfig().getString("menus.settings.inventories.flag.explosion.description-item.lore", "menus.settings.inventories.flag.explosion.description-item.lore")).split("/n"))
                    .toItemStack()).flags(ItemFlag.values()).asGuiItem());
            this.setItem(this.plugin.getInventoryPlotGuiConfig().getInt("menus.settings.inventories.flag.explosion.button.slot"), dev.triumphteam.gui.builder.item.ItemBuilder.from(new ItemBuilder(explosionFlagValue ? Material.LIME_DYE : Material.RED_DYE)
                    .displayName(ColorUtil.colorizeString(this.plugin.getInventoryPlotGuiConfig().getString("menus.settings.inventories.flag.explosion.button.title", "menus.settings.inventories.flag.explosion.button.title").replace("%state%", explosionFlagValue ? "&a✔" : "&c✖")))
                    .lore(ColorUtil.colorizeString(this.plugin.getInventoryPlotGuiConfig().getString("menus.settings.inventories.flag.explosion.button.lore", "menus.settings.inventories.flag.explosion.button.lore")).split("/n"))
                    .toItemStack()).flags(ItemFlag.values()).asGuiItem(event -> {
                        if(!explosionFlagValue) {
                            plot.setFlag(GlobalFlagContainer.getInstance().getFlag(ExplosionFlag.class).createFlagInstance(true));
                        } else {
                            plot.setFlag(GlobalFlagContainer.getInstance().getFlag(ExplosionFlag.class).createFlagInstance(false));
                        }
                        new PlotSettingsFlagGUI(this.plugin, this.player).show();
            }));
        }
        if(this.player.hasPermission("plots.set.flag.vehicle-use.*")) {
            boolean vehicleUseFlagValue = plot.getFlag(GlobalFlagContainer.getInstance().getFlag(VehicleUseFlag.class));
            this.setItem(this.plugin.getInventoryPlotGuiConfig().getInt("menus.settings.inventories.flag.vehicle-use.description-item.slot"), dev.triumphteam.gui.builder.item.ItemBuilder.from(new ItemBuilder(Material.valueOf(this.plugin.getInventoryPlotGuiConfig().getString("menus.settings.inventories.flag.vehicle-use.description-item.material").toUpperCase()))
                    .displayName(ColorUtil.colorizeString(this.plugin.getInventoryPlotGuiConfig().getString("menus.settings.inventories.flag.vehicle-use.description-item.title", "menus.settings.inventories.flag.vehicle-use.description-item.title")))
                    .lore(ColorUtil.colorizeString(this.plugin.getInventoryPlotGuiConfig().getString("menus.settings.inventories.flag.vehicle-use.description-item.lore", "menus.settings.inventories.flag.vehicle-use.description-item.lore")).split("/n"))
                    .toItemStack()).flags(ItemFlag.values()).asGuiItem());
            this.setItem(this.plugin.getInventoryPlotGuiConfig().getInt("menus.settings.inventories.flag.vehicle-use.button.slot"), dev.triumphteam.gui.builder.item.ItemBuilder.from(new ItemBuilder(vehicleUseFlagValue ? Material.LIME_DYE : Material.RED_DYE)
                    .displayName(ColorUtil.colorizeString(this.plugin.getInventoryPlotGuiConfig().getString("menus.settings.inventories.flag.vehicle-use.button.title", "menus.settings.inventories.flag.vehicle-use.button.title").replace("%state%", vehicleUseFlagValue ? "&a✔" : "&c✖")))
                    .lore(ColorUtil.colorizeString(this.plugin.getInventoryPlotGuiConfig().getString("menus.settings.inventories.flag.vehicle-use.button.lore", "menus.settings.inventories.flag.vehicle-use.button.lore")).split("/n"))
                    .toItemStack()).flags(ItemFlag.values()).asGuiItem(event -> {
                        if(!vehicleUseFlagValue) {
                            plot.setFlag(GlobalFlagContainer.getInstance().getFlag(VehicleUseFlag.class).createFlagInstance(true));
                        } else {
                            plot.setFlag(GlobalFlagContainer.getInstance().getFlag(VehicleUseFlag.class).createFlagInstance(false));
                        }
                        new PlotSettingsFlagGUI(this.plugin, this.player).show();
            }));
        }
    }

    public void show() {
        this.open(this.player);
    }
}
