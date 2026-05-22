
package com.demongod.diamondspear;

import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.attribute.Attribute;
import org.bukkit.attribute.AttributeModifier;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.inventory.EquipmentSlotGroup;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.ShapedRecipe;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.UUID;

public class DiamondSpearPlugin extends JavaPlugin {

    @Override
    public void onEnable() {
        registerRecipe();
        getLogger().info("Diamond Spear Plugin Enabled!");
    }

    private void registerRecipe() {

        ItemStack spear = new ItemStack(Material.NETHERITE_SWORD);
        ItemMeta meta = spear.getItemMeta();

        meta.setDisplayName("§bDiamond Spear");

        meta.addItemFlags(ItemFlag.HIDE_ATTRIBUTES);

        AttributeModifier attackDamage = new AttributeModifier(
                UUID.randomUUID(),
                "generic.attack_damage",
                7.0,
                AttributeModifier.Operation.ADD_NUMBER,
                EquipmentSlotGroup.MAINHAND
        );

        AttributeModifier attackReach = new AttributeModifier(
                UUID.randomUUID(),
                "player.block_interaction_range",
                1.5,
                AttributeModifier.Operation.ADD_NUMBER,
                EquipmentSlotGroup.MAINHAND
        );

        AttributeModifier entityReach = new AttributeModifier(
                UUID.randomUUID(),
                "player.entity_interaction_range",
                1.5,
                AttributeModifier.Operation.ADD_NUMBER,
                EquipmentSlotGroup.MAINHAND
        );

        meta.addAttributeModifier(Attribute.GENERIC_ATTACK_DAMAGE, attackDamage);

        try {
            Attribute blockReach = Attribute.valueOf("PLAYER_BLOCK_INTERACTION_RANGE");
            Attribute entityReachAttr = Attribute.valueOf("PLAYER_ENTITY_INTERACTION_RANGE");

            meta.addAttributeModifier(blockReach, attackReach);
            meta.addAttributeModifier(entityReachAttr, entityReach);

        } catch (Exception ignored) {
            Bukkit.getLogger().warning("Reach attributes are not supported on this server version.");
        }

        meta.addEnchant(Enchantment.LOYALTY, 1, true);

        spear.setItemMeta(meta);

        NamespacedKey key = new NamespacedKey(this, "diamond_spear");

        ShapedRecipe recipe = new ShapedRecipe(key, spear);

        recipe.shape(
                " D ",
                " S ",
                " S "
        );

        recipe.setIngredient('D', Material.DIAMOND);
        recipe.setIngredient('S', Material.STICK);

        Bukkit.addRecipe(recipe);
    }
}
