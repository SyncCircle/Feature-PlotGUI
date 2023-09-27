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

import net.kyori.adventure.text.Component;
import org.bukkit.Material;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.ArrayList;
import java.util.List;

public class ItemBuilder {

    private final ItemStack itemStack;

    private final ItemMeta itemMeta;

    /**
     * Creates a new instance of ItemBuilder based on an existing ItemStack.
     *
     * @param itemStack The ItemStack to be customized.
     */
    public ItemBuilder(ItemStack itemStack) {
        this.itemStack = itemStack;
        this.itemMeta = itemStack.getItemMeta();
    }

    /**
     * Creates a new instance of ItemBuilder with the specified material and amount.
     *
     * @param material The Material of the item.
     * @param amount   The amount of the item.
     */
    public ItemBuilder(Material material, int amount) {
        this(new ItemStack(material, amount));
    }

    /**
     * Creates a new instance of ItemBuilder with the specified material and a default amount of 1.
     *
     * @param material The Material of the item.
     */
    public ItemBuilder(Material material) {
        this(material, 1);
    }

    /**
     * Sets the display name of the item.
     *
     * @param displayName The display name to set.
     * @return The ItemBuilder instance for method chaining.
     */
    public ItemBuilder displayName(String displayName) {
        this.itemMeta.displayName(Component.text(displayName));
        return this;
    }

    /**
     * Sets the localized name of the item.
     *
     * @param localizedName The localized name to set.
     * @return The ItemBuilder instance for method chaining.
     */
    public ItemBuilder localizedName(String localizedName) {
        this.itemMeta.setLocalizedName(localizedName);
        return this;
    }

    /**
     * Sets the custom model data of the item.
     *
     * @param modelData The custom model data to set.
     * @return The ItemBuilder instance for method chaining.
     */
    public ItemBuilder customModelData(int modelData) {
        this.itemMeta.setCustomModelData(modelData);
        return this;
    }

    /**
     * Sets the amount of the item.
     *
     * @param amount The amount to set.
     * @return The ItemBuilder instance for method chaining.
     */
    public ItemBuilder amount(int amount) {
        this.itemStack.setAmount(amount);
        return this;
    }

    /**
     * Sets the lore of the item.
     *
     * @param lines The lines of lore to set.
     * @return The ItemBuilder instance for method chaining.
     */
    public ItemBuilder lore(String... lines) {
        List<Component> lore = new ArrayList<>();
        for(String line : lines) {
            lore.add(Component.text(line));
        }
        this.itemMeta.lore(lore);
        return this;
    }

    /**
     * Adds item flags to the item.
     *
     * @param itemFlags The ItemFlags to add.
     * @return The ItemBuilder instance for method chaining.
     */
    public ItemBuilder withItemFlags(ItemFlag... itemFlags) {
        this.itemMeta.addItemFlags(itemFlags);
        return this;
    }

    /**
     * Removes item flags from the item.
     *
     * @param itemFlags The ItemFlags to remove.
     * @return The ItemBuilder instance for method chaining.
     */
    public ItemBuilder withoutItemFlags(ItemFlag... itemFlags) {
        this.itemMeta.removeItemFlags(itemFlags);
        return this;
    }

    /**
     * Makes the item unbreakable.
     *
     * @return The ItemBuilder instance for method chaining.
     */
    public ItemBuilder unbreakable() {
        this.itemMeta.setUnbreakable(true);
        return this;
    }

    /**
     * Adds an enchantment with the specified level to the item.
     *
     * @param enchantment The enchantment to add.
     * @param level       The level of the enchantment.
     * @return The ItemBuilder instance for method chaining.
     */
    public ItemBuilder withEnchantment(Enchantment enchantment, int level) {
        this.itemStack.addUnsafeEnchantment(enchantment, level);
        return this;
    }

    /**
     * Removes an enchantment from the item.
     *
     * @param enchantment The enchantment to remove.
     * @return The ItemBuilder instance for method chaining.
     */
    public ItemBuilder withoutEnchantment(Enchantment enchantment) {
        this.itemStack.removeEnchantment(enchantment);
        return this;
    }

    /**
     * Builds and returns the customized ItemStack.
     *
     * @return The customized ItemStack.
     */
    public ItemStack toItemStack() {
        this.itemStack.setItemMeta(this.itemMeta);
        return this.itemStack;
    }
}