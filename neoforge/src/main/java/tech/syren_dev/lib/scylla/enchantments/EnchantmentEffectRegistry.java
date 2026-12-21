package tech.syren_dev.lib.scylla.enchantments;

import tech.syren_dev.lib.scylla.registry.ModRegister;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/**
 * Registry for enchantment effects.
 */
public class EnchantmentEffectRegistry {
    private final ModRegister register;
    private final Map<String, EnchantmentEffect> effects = new HashMap<>();

    public EnchantmentEffectRegistry(ModRegister register) {
        this.register = Objects.requireNonNull(register, "ModRegister cannot be null");
    }

    /**
     * Register an enchantment effect.
     * 
     * @param id The unique ID of the effect.
     * @param effect The effect implementation.
     * @return The registered effect.
     */
    public EnchantmentEffect register(String id, EnchantmentEffect effect) {
        Objects.requireNonNull(id, "ID cannot be null");
        Objects.requireNonNull(effect, "Effect cannot be null");
        effects.put(id, effect);
        return effect;
    }

    /**
     * Get an enchantment effect by ID.
     * 
     * @param id The unique ID of the effect.
     * @return The effect, or null if not found.
     */
    public EnchantmentEffect get(String id) {
        return effects.get(id);
    }

    /**
     * Get the mod register context.
     * 
     * @return The ModRegister
     */
    public ModRegister getRegister() {
        return register;
    }
}
