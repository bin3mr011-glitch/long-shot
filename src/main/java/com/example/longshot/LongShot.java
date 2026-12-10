package com.example.longshot;

import net.fabricmc.api.ModInitializer;
import net.minecraft.component.type.ItemEnchantmentsComponent;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.Identifier;

public class LongShot implements ModInitializer {
    public static final String MOD_ID = "longshot";
    public static final RegistryKey<Enchantment> LONG_SHOT =
            RegistryKey.of(RegistryKeys.ENCHANTMENT, Identifier.of(MOD_ID, "long_shot"));

    @Override
    public void onInitialize() {
        // Enchantment is data-driven (data/longshot/enchantment/long_shot.json).
        // The arrow-speed effect is applied in ProjectileEntityMixin.
    }

    /** Returns the Long Shot level on the stack (0 if none). */
    public static int getLevel(ItemStack stack) {
        ItemEnchantmentsComponent enchants = EnchantmentHelper.getEnchantments(stack);
        for (RegistryEntry<Enchantment> entry : enchants.getEnchantments()) {
            if (entry.matchesKey(LONG_SHOT)) {
                return enchants.getLevel(entry);
            }
        }
        return 0;
    }
}
