package harder.progression.item.rose;

import net.minecraft.item.ToolMaterial;
import net.minecraft.recipe.Ingredient;

import java.util.function.Supplier;

public enum RoseTools implements ToolMaterial {
    ROSE_GOLD(2, 1561, 12.0F, 2.0F, 14, () -> {
        // mining level, durability, speed, attack damage, enchantability
        return Ingredient.ofItems(RoseItems.ROSE_GOLD_INGOT);
    }),

    HARDENED_ROSE(4, 2500, 15.0F, 6.0F, 18, () -> {
        // mining level, durability, speed, attack damage, enchantability
        return Ingredient.ofItems(RoseItems.HARDENED_ROSE);
    });

    private final int miningLevel;
    private final int itemDurability;
    private final float miningSpeed;
    private final float attackDamage;
    private final int enchantability;
    private final Supplier<Ingredient> repairIngredient;

    RoseTools(int miningLevel, int itemDurability, float miningSpeed, float attackDamage,
            int enchantability, Supplier<Ingredient> repairIngredient) {
        this.miningLevel = miningLevel;
        this.itemDurability = itemDurability;
        this.miningSpeed = miningSpeed;
        this.attackDamage = attackDamage;
        this.enchantability = enchantability;
        this.repairIngredient = repairIngredient;
    }

    @Override
    public int getDurability() {
        return this.itemDurability;
    }

    @Override
    public float getMiningSpeedMultiplier() {
        return this.miningSpeed;
    }

    @Override
    public float getAttackDamage() {
        return this.attackDamage;
    }

    @Override
    public int getMiningLevel() {
        return this.miningLevel;
    }

    @Override
    public int getEnchantability() {
        return this.enchantability;
    }

    @Override
    public Ingredient getRepairIngredient() {
        return this.repairIngredient.get();
    }
}
