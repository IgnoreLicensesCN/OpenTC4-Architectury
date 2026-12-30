package com.linearity.opentc4.recipeclean.itemmatch;

import com.linearity.opentc4.OpenTC4;
import com.linearity.opentc4.utils.jsonparse.annotations.impl.InRangeValue;
import com.linearity.opentc4.utils.jsonparse.annotations.impl.NonNullParsedValue;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;

@Getter
public class ItemAndDamageMatcher implements RecipeItemMatcher{
    private final Item item;
    private final int damage;
    private final List<ItemStack> sample;
    public static final Codec<ItemAndDamageMatcher> CODEC = RecordCodecBuilder.create(
            i -> i.group(
                    BuiltInRegistries.ITEM.byNameCodec().fieldOf("item").forGetter(ItemAndDamageMatcher::getItem),
                    Codec.INT.fieldOf("damage").forGetter(ItemAndDamageMatcher::getDamage)
            ).apply(i, ItemAndDamageMatcher::of)
    );
    private record ItemAndDamageCacheKey(Item item, int damage) {
        @Override
        public boolean equals(Object o) {
            if (!(o instanceof ItemAndDamageCacheKey(Item item1, int damage1))) return false;

            return damage == damage1 && Objects.equals(item, item1);
        }

        @Override
        public int hashCode() {
            int result = Objects.hashCode(item);
            result = 31 * result + damage;
            return result;
        }
    }

    private static final Map<ItemAndDamageCacheKey,ItemAndDamageMatcher> cache = new ConcurrentHashMap<>();

    private ItemAndDamageMatcher(ItemStack stack) {
        this(stack.getItem(),stack.getDamageValue());
    }
    private ItemAndDamageMatcher(Item item, int damage) {
        this.item = item;
        this.damage = damage;
        this.sample = List.of(new ItemStack(item,damage));
    }
    private ItemAndDamageMatcher(ItemAndDamageCacheKey key) {
        this.item = key.item;
        this.damage = key.damage;
        this.sample = List.of(new ItemStack(item,damage));
    }

    @Override
    public boolean opentc4$matches(@NotNull ItemStack stack) {
        return stack.getItem() == item && stack.getDamageValue() == damage;
    }

    @Override
    public @NotNull List<ItemStack> opentc4$getAvailableItemStackSample() {
        return sample;
    }

    public static @NotNull ItemAndDamageMatcher of(@NotNull ItemStack item) {
        return of(item.getItem(), item.getDamageValue());
    }

    public static @NotNull ItemAndDamageMatcher of(@NotNull Item item, int damage) {
        return cache.computeIfAbsent(new ItemAndDamageCacheKey(item,damage),ItemAndDamageMatcher::new);
    }

    @Override
    public String toString() {
        return  "ItemAndDamageMatcher{" + "item=" + item + ", damage=" + damage + '}';
    }

    public static final ResourceLocation TYPE = new ResourceLocation(OpenTC4.MOD_ID,"item_and_damage");
    @Override
    public @NotNull ResourceLocation opentc4$type() {
        return TYPE;
    }
}
