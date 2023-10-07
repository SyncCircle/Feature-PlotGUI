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
