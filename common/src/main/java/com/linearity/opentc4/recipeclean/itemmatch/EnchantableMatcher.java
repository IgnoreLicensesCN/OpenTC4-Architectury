package com.linearity.opentc4.recipeclean.itemmatch;

import com.linearity.annotations.JEILikeOnly;
import com.linearity.opentc4.OpenTC4;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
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

@AllArgsConstructor
@NoArgsConstructor
public class EnchantableMatcher implements RecipeItemMatcher {
    public static final Codec<EnchantableMatcher> CODEC = RecordCodecBuilder.create(
            i -> i.group(
                    BuiltInRegistries.ENCHANTMENT.byNameCodec().fieldOf("enchantment").forGetter(EnchantableMatcher::getEnchantment)
            ).apply(i, EnchantableMatcher::of)
    );

    @Getter
    private Enchantment enchantment;

    @Override
    public boolean opentc4$matches(@NotNull ItemStack stack) {
        return enchantment.canEnchant(stack)
                && enchantment.getMaxLevel() > EnchantmentHelper.getItemEnchantmentLevel(enchantment,stack);
    }

    private static final List<ItemStack> enchantedBookSample = List.of(Items.ENCHANTED_BOOK.getDefaultInstance());
    @Override
    public @JEILikeOnly @NotNull List<ItemStack> opentc4$getAvailableItemStackSample() {
        return enchantedBookSample;
    }
    private static final Map<Enchantment, EnchantableMatcher> enchantableMatcherMap = new ConcurrentHashMap<>();
    public static EnchantableMatcher of(Enchantment enchantment) {
        return enchantableMatcherMap.computeIfAbsent(enchantment, EnchantableMatcher::new);
    }

    @Override
    public String toString() {
        return "EnchantableMatcher{" + "enchantment=" + enchantment + '}';
    }

    public static final ResourceLocation TYPE = new ResourceLocation(OpenTC4.MOD_ID,"enchantable");
    @Override
    public @NotNull ResourceLocation opentc4$type() {
        return TYPE;
    }
}
