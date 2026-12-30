package com.linearity.opentc4.recipeclean.itemmatch;

import com.linearity.annotations.JEILikeOnly;
import com.linearity.opentc4.OpenTC4;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import lombok.Getter;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

//for matching result
public class EnchantableResultMatcher implements RecipeItemMatcher {
    public static final Codec<EnchantableResultMatcher> CODEC = RecordCodecBuilder.create(
            i -> i.group(
                    BuiltInRegistries.ENCHANTMENT.byNameCodec().fieldOf("enchantment").forGetter(
                            EnchantableResultMatcher::getEnchantment)
            ).apply(i, EnchantableResultMatcher::of)
    );
    @Getter
    private final Enchantment enchantment;

    private EnchantableResultMatcher(Enchantment enchantment) {
        this.enchantment = enchantment;
    }

    @Override
    public boolean opentc4$matches(@NotNull ItemStack stack) {
        int lvl = EnchantmentHelper.getItemEnchantmentLevel(enchantment, stack);
        return lvl > 0 && enchantment.getMaxLevel() >= lvl;
    }

    private static final List<ItemStack> enchantedBookSample =
            List.of(Items.ENCHANTED_BOOK.getDefaultInstance());

    @Override
    public @JEILikeOnly @NotNull List<ItemStack> opentc4$getAvailableItemStackSample() {
        return enchantedBookSample;
    }

    private static final Map<Enchantment, EnchantableResultMatcher> enchantableMatcherMap =
            new ConcurrentHashMap<>();

    public static EnchantableResultMatcher of(Enchantment enchantment) {
        return enchantableMatcherMap.computeIfAbsent(enchantment, EnchantableResultMatcher::new);
    }

    @Override
    public String toString() {
        return "EnchantableResultMatcher{" + "enchantment=" + enchantment + '}';
    }

    public static final ResourceLocation TYPE =
            new ResourceLocation(OpenTC4.MOD_ID, "enchantable_result");

    @Override
    public @NotNull ResourceLocation opentc4$type() {
        return TYPE;
    }
}
