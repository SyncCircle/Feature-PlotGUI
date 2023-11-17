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

package de.kuchengames.city.listeners;

import com.plotsquared.core.PlotSquared;
import com.plotsquared.core.player.PlotPlayer;
import de.kuchengames.city.KuchenCityPlugin;
import org.bukkit.NamespacedKey;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.player.PlayerMoveEvent;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/**
 * KuchenCity; de.kuchengames.city.listeners:PlayerListener
 *
 * @author <a href="https://github.com/LuciferMorningstarDev">LuciferMorningstarDev</a>
 * @since 08.08.2023
 */
public class PlayerListener implements Listener {

    private Map<UUID, Long> lastUpdate;

    private KuchenCityPlugin plugin;

    public PlayerListener(KuchenCityPlugin plugin) {
        this.plugin = plugin;
        this.lastUpdate = new HashMap<>();
    }

    @EventHandler
    public void onEvent(PlayerMoveEvent event) {
        if (event.getPlayer() == null) return;
        Player player = event.getPlayer();

        long now = new Date().getTime();
        if (lastUpdate.containsKey(player.getUniqueId()) && now - lastUpdate.get(player.getUniqueId()) < 50) return;
        lastUpdate.put(player.getUniqueId(), now);

        PlotPlayer plotPlayer = PlotSquared.platform().playerManager().getPlayerIfExists(player.getUniqueId());

        if (plotPlayer == null) return;

        int speedLevelByCorechen = player.getPersistentDataContainer().getOrDefault(NamespacedKey.fromString("corechen:speed"), PersistentDataType.INTEGER, 0);

        if (plotPlayer.getLocation().isPlotRoad() && player.isSprinting()) {
            player.addPotionEffect(new PotionEffect(PotionEffectType.SPEED, PotionEffect.INFINITE_DURATION, this.plugin.getConfig().getInt("sneakSpeed", 5)));
        } else {
            if (speedLevelByCorechen == 0)
                player.removePotionEffect(PotionEffectType.SPEED);
        }

    }

    @EventHandler
    public void onEntityDamage(EntityDamageEvent event) {
        if (event.getEntity() == null) return;
        if (event.getEntity() instanceof Player && event.getCause() == EntityDamageEvent.DamageCause.FALL) {
            event.setCancelled(true); // Cancel fall damage for players
        }
    }

}
