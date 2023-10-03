package de.kuchengames.city.gui;

import de.kuchengames.city.KuchenCityPlugin;
import dev.triumphteam.gui.guis.Gui;
import org.bukkit.entity.Player;

import java.util.Collections;

public class PlotSettingsGUI extends Gui {

    private KuchenCityPlugin plugin;

    private Player player;

    public PlotSettingsGUI(KuchenCityPlugin plugin, Player player) {
        super(6, plugin.getInventoryPlotGuiConfig().getString("menus.settings.title", "menus.settings.title"), Collections.emptySet());

        this.build();
    }

    private void build() {

    }

    public void show() {
        this.open(this.player);
    }
}
