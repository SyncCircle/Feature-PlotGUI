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

package de.kuchengames.city.builder;

import com.destroystokyo.paper.profile.PlayerProfile;
import com.destroystokyo.paper.profile.ProfileProperty;
import net.kyori.adventure.text.Component;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.meta.SkullMeta;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class SkullBuilder {

    private ItemStack itemStack = new ItemStack(Material.PLAYER_HEAD);

    private SkullMeta itemMeta = (SkullMeta)this.itemStack.getItemMeta();

    public SkullBuilder fromItemStack(ItemStack itemStack) {
        this.itemStack = itemStack;
        return this;
    }

    public SkullBuilder fromItemMeta(ItemMeta itemMeta) {
        this.itemMeta = (SkullMeta)itemMeta;
        return this;
    }

    public SkullBuilder skullOwner(String skullOwner) {
        this.itemMeta.setOwningPlayer(Bukkit.getOfflinePlayer(skullOwner));
        return this;
    }

    public SkullBuilder skullOwner(UUID uuid) {
        this.itemMeta.setOwningPlayer(Bukkit.getOfflinePlayer(uuid));
        return this;
    }

    public SkullBuilder skullTexture(String var1) {
        PlayerProfile profile = Bukkit.createProfile(UUID.randomUUID());
        profile.setProperty(new ProfileProperty("textures", var1));

        this.itemMeta.setPlayerProfile(profile);
        return this;
    }

    public SkullBuilder displayName(String displayName) {
        this.itemMeta.displayName(Component.text(displayName));
        return this;
    }

    public SkullBuilder localizedName(String localizedName) {
        this.itemMeta.setLocalizedName(localizedName);
        return this;
    }

    public SkullBuilder customModelData(int modelData) {
        this.itemMeta.setCustomModelData(modelData);
        return this;
    }

    public SkullBuilder amount(int amount) {
        this.itemStack.setAmount(amount);
        return this;
    }

    public SkullBuilder lore(String... lines) {
        List<Component> lore = new ArrayList<>();
        for(String line : lines) {
            lore.add(Component.text(line));
        }
        this.itemMeta.lore(lore);
        return this;
    }

    public SkullBuilder withItemFlags(ItemFlag... itemFlags) {
        this.itemMeta.addItemFlags(itemFlags);
        return this;
    }

    public SkullBuilder withoutItemFlags(ItemFlag... itemFlags) {
        this.itemMeta.removeItemFlags(itemFlags);
        return this;
    }

    public SkullBuilder unbreakable() {
        this.itemMeta.setUnbreakable(true);
        return this;
    }

    public SkullBuilder withEnchantment(Enchantment enchantment, int level) {
        this.itemStack.addUnsafeEnchantment(enchantment, level);
        return this;
    }

    public SkullBuilder withoutEnchantment(Enchantment enchantment) {
        this.itemStack.removeEnchantment(enchantment);
        return this;
    }

    public ItemStack toItemStack() {
        this.itemStack.setItemMeta(this.itemMeta);
        return this.itemStack;
    }
}
