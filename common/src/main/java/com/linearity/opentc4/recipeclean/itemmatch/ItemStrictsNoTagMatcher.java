package com.linearity.opentc4.recipeclean.itemmatch;

import com.linearity.opentc4.OpenTC4;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import lombok.Getter;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;

//i dont usually use this until issued?like "oh there's compatibility issue that i made an item bomb with nbt and it should blow up if ticking in inv for seconds!"
public class ItemStrictsNoTagMatcher implements RecipeItemMatcher {
    public static final Codec<ItemStrictsNoTagMatcher> CODEC = RecordCodecBuilder.create(
            i -> i.group(
                    BuiltInRegistries.ITEM.byNameCodec().fieldOf("item").forGetter(ItemStrictsNoTagMatcher::getItem)
            ).apply(i, ItemStrictsNoTagMatcher::of)
    );
    private static final Map<Item, ItemStrictsNoTagMatcher> cache = new ConcurrentHashMap<>();
    @Getter
    private final Item item;
    private final List<ItemStack> sample;
    private ItemStrictsNoTagMatcher(final Item item) {
        this.item = item;
        this.sample = List.of(new ItemStack(item));
    }

    @Override
    public boolean opentc4$matches(@NotNull ItemStack stack) {
        return Objects.equals(this.item, stack.getItem()) && (stack.getTag() == null || stack.getTag().isEmpty());
    }

    @Override
    public @NotNull List<ItemStack> opentc4$getAvailableItemStackSample() {
        return this.sample;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof ItemStrictsNoTagMatcher that)) return false;
        return Objects.equals(item, that.item);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(item);
    }

    public static @NotNull ItemStrictsNoTagMatcher of(@NotNull final ItemStack stack){
        return of(stack.getItem());
    }

    public static @NotNull ItemStrictsNoTagMatcher of(@NotNull final Item item) {
        return cache.computeIfAbsent(item, ItemStrictsNoTagMatcher::new);
    }

    @Override
    public String toString() {
        return "ItemStrictsNoTagMatcher{" + "item=" + item + '}';
    }
    public static final ResourceLocation TYPE = new ResourceLocation(OpenTC4.MOD_ID,"item_without_tag");
    @Override
    public @NotNull ResourceLocation opentc4$type() {
        return TYPE;
    }
}
