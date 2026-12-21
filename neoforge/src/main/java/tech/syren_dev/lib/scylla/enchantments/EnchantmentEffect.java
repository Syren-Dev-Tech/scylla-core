package tech.syren_dev.lib.scylla.enchantments;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;

/**
 * Interface for enchantment effects.
 */
public interface EnchantmentEffect {
    /**
     * Executes the effect of the enchantment.
     * 
     * @param entity The entity receiving the effect.
     * @param item The item that has the enchantment.
     * @param level The level of the enchantment.
     */
    void apply(LivingEntity entity, ItemStack item, int level);
}
