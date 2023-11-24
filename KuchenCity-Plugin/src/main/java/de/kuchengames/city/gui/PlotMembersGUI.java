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
import com.plotsquared.core.player.OfflinePlotPlayer;
import com.plotsquared.core.player.PlotPlayer;
import com.plotsquared.core.plot.Plot;
import de.kuchengames.city.KuchenCityPlugin;
import de.kuchengames.city.builder.ItemBuilder;
import de.kuchengames.city.builder.SkullBuilder;
import dev.triumphteam.gui.guis.Gui;
import net.md_5.bungee.api.ChatColor;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemFlag;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class PlotMembersGUI extends Gui {

    private KuchenCityPlugin plugin;

    private Player player;

    /**
     * Creates a new instance of PlotMembersGUI to manage members on plots.
     *
     * @param plugin The main plugin.
     * @param player The player for whom the GUI is displayed.
     * @param page The number of page.
     */
    public PlotMembersGUI(KuchenCityPlugin plugin, Player player, int page) {
        super(6, ChatColor.translateAlternateColorCodes('&', plugin.getInventoryPlotGuiConfig().getString("menus.members.title", "menus.members.title")), Collections.emptySet());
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

        // Check player permission.
        if(plot == null) {
            return;
        }
        if(!plot.hasOwner()) {
            this.player.sendMessage(ChatColor.translateAlternateColorCodes('&', this.plugin.getConfig().getString("plugin_prefix", "plugin_prefix")
                    + " "
                    + this.plugin.getMessagesConfig().getString("menus.members.has_not_owner", "menus.members.has_not_owner")));
            this.player.closeInventory();
            return;
        }
        if(!plot.getOwners().contains(this.player.getUniqueId()) && !this.player.hasPermission("city.plot.admin")) {
            this.player.sendMessage(ChatColor.translateAlternateColorCodes('&', this.plugin.getConfig().getString("plugin_prefix", "plugin_prefix")
                    + " "
                    + this.plugin.getMessagesConfig().getString("menus.members.no_permission", "menus.members.no_permission")));
            this.player.closeInventory();
            return;
        }

        // Add all trusted or added player to a list.
        List<OfflinePlotPlayer> offlinePlotPlayers = new ArrayList<>();
        plot.getMembers().forEach(uuid -> {
            OfflinePlotPlayer offlinePlotPlayer = PlotSquared.platform().playerManager().getOfflinePlayer(uuid);
            offlinePlotPlayers.add(PlotSquared.platform().playerManager().getOfflinePlayer(uuid));
        });
        plot.getTrusted().forEach(uuid -> offlinePlotPlayers.add(PlotSquared.platform().playerManager().getOfflinePlayer(uuid)));

        // Check and delete items from page -1.
        if(page != 1) {
            for(int i = 0; i < 28 * (page -1); i++) {
                offlinePlotPlayers.remove(0);
            }
        }

        // Sets the button for the next page.
        if(offlinePlotPlayers.size() > 28) {
            this.setItem(this.plugin.getInventoryPlotGuiConfig().getInt("menus.members.next_page.slot"), dev.triumphteam.gui.builder.item.ItemBuilder.from(new ItemBuilder(Material.valueOf(this.plugin.getInventoryPlotGuiConfig().getString("menus.members.next_page.material").toUpperCase()))
                    .displayName(ChatColor.translateAlternateColorCodes('&', this.plugin.getInventoryPlotGuiConfig().getString("menus.members.next_page.title", "menus.members.next_page.title")))
                    .lore(ChatColor.translateAlternateColorCodes('&', this.plugin.getInventoryPlotGuiConfig().getString("menus.members.next_page.lore", "menus.members.next_page.lore")).split("/n"))
                    .toItemStack()).flags(ItemFlag.HIDE_ITEM_SPECIFICS).asGuiItem(event -> new PlotMembersGUI(this.plugin, this.player, page +1).show()));
        }
        // Sets the button for the previous page.
        if(page >= 2) {
            this.setItem(this.plugin.getInventoryPlotGuiConfig().getInt("menus.members.back_page.slot"), dev.triumphteam.gui.builder.item.ItemBuilder.from(new ItemBuilder(Material.valueOf(this.plugin.getInventoryPlotGuiConfig().getString("menus.members.back_page.material").toUpperCase()))
                    .displayName(ChatColor.translateAlternateColorCodes('&', this.plugin.getInventoryPlotGuiConfig().getString("menus.members.back_page.title", "menus.members.back_page.title")))
                    .lore(ChatColor.translateAlternateColorCodes('&', this.plugin.getInventoryPlotGuiConfig().getString("menus.members.back_page.lore", "menus.members.back_page.lore")))
                    .toItemStack()).flags(ItemFlag.HIDE_ITEM_SPECIFICS).asGuiItem(event -> new PlotMembersGUI(this.plugin, this.player, page -1).show()));
        } else {
            this.setItem(this.plugin.getInventoryPlotGuiConfig().getInt("menus.members.back_page.slot"), dev.triumphteam.gui.builder.item.ItemBuilder.from(new ItemBuilder(Material.valueOf(this.plugin.getInventoryPlotGuiConfig().getString("menus.members.back_page.material").toUpperCase()))
                    .displayName(ChatColor.translateAlternateColorCodes('&', this.plugin.getInventoryPlotGuiConfig().getString("menus.members.back_page.title", "menus.members.back_page.title")))
                    .lore(ChatColor.translateAlternateColorCodes('&', this.plugin.getInventoryPlotGuiConfig().getString("menus.members.back_page.lore", "menus.members.back_page.lore")).split("/n"))
                    .toItemStack()).flags(ItemFlag.HIDE_ITEM_SPECIFICS).asGuiItem(event -> new PlotGUI(this.plugin, this.player).show()));
        }

        for(OfflinePlotPlayer offlinePlotPlayer : offlinePlotPlayers) {
            if(slots.isEmpty()) {
                break;
            }

            // Create a GUI item for the material with a click event.
            // You can customize the item's appearance and behavior here.
            int slot = slots.remove(0);
            this.setItem(slot, dev.triumphteam.gui.builder.item.ItemBuilder.from(new SkullBuilder().skullOwner(offlinePlotPlayer.getUUID())
                    .displayName(ChatColor.translateAlternateColorCodes('&', this.plugin.getInventoryPlotGuiConfig().getString("menus.members.items.title", "menus.members.items.title").replace("%player%", offlinePlotPlayer.getName())))
                    .lore(ChatColor.translateAlternateColorCodes('&', plot.getMembers().contains(offlinePlotPlayer.getUUID()) ? this.plugin.getInventoryPlotGuiConfig().getString("menus.members.items.lore.member", "menus.members.items.lore.member") : plot.getTrusted().contains(offlinePlotPlayer.getUUID()) ? this.plugin.getInventoryPlotGuiConfig().getString("menus.members.items.lore.trusted", "menus.members.items.lore.trusted") : "").split("/n"))
                    .toItemStack()).flags(ItemFlag.HIDE_ATTRIBUTES).asGuiItem(event -> {
                // Check if the player trusted or added and remove player.
                if(plot.getMembers().contains(offlinePlotPlayer.getUUID())) {
                    plot.removeMember(offlinePlotPlayer.getUUID());
                }
                if(plot.getTrusted().contains(offlinePlotPlayer.getUUID())) {
                    plot.removeTrusted(offlinePlotPlayer.getUUID());
                }
                // Check was it the last player on page and open the correct page.
                if (offlinePlotPlayers.isEmpty()) {
                    new PlotMembersGUI(this.plugin, this.player, page -1).show();
                } else {
                    new PlotMembersGUI(this.plugin, this.player, page).show();
                }
            }));
        }
    }

    public void show() {
        this.open(this.player);
    }
}
