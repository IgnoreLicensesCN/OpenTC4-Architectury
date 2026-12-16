package com.linearity.opentc4.recipeclean.itemmatch;

import com.linearity.opentc4.OpenTC4;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import lombok.Getter;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

import static thaumcraft.common.items.ThaumcraftItems.ItemTags.DATAPACK_RELOAD_TIMESTAMP;

public class TagItemMatcher implements RecipeItemMatcher {
    public static final Codec<TagItemMatcher> CODEC = RecordCodecBuilder.create(
            i -> i.group(
                    TagKey.codec(Registries.ITEM).fieldOf("item_tag").forGetter(TagItemMatcher::getTag)
            ).apply(i, TagItemMatcher::of)
    );
    @Getter
    private final TagKey<Item> tag;
    private List<ItemStack> sampleView;
    private long lastRefresh = DATAPACK_RELOAD_TIMESTAMP;

    private TagItemMatcher(TagKey<Item> tag) {
        this.tag = tag;
        refreshSampleView();
    }

    protected void refreshSampleView() {
        sampleView = BuiltInRegistries.ITEM.getTag(tag)
                .map(n -> n.stream().map(h -> h.value().getDefaultInstance()).toList())
                .orElse(List.of());
    }

    @Override
    public boolean opentc4$matches(@NotNull ItemStack stack) {
        return stack.is(tag);
    }

    @Override
    public @NotNull List<ItemStack> opentc4$getAvailableItemStackSample() {
        if (lastRefresh != DATAPACK_RELOAD_TIMESTAMP){
            refreshSampleView();
        }
        return sampleView;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof TagItemMatcher that)) return false;
        return Objects.equals(tag, that.tag);
    }

    @Override
    public int hashCode() {
        return tag.hashCode();
    }


    private static final Map<TagKey<Item>,TagItemMatcher> cache = new ConcurrentHashMap<>();

    public static @NotNull TagItemMatcher of(@NotNull TagKey<Item> tag) {
        return cache.computeIfAbsent(tag, TagItemMatcher::new);
    }
    public static @NotNull MatcherOr of(@NotNull Set<TagKey<Item>> tags) {
        return new MatcherOr(tags.stream().<RecipeItemMatcher>map(TagItemMatcher::of).toList());
    }

    @Override
    public String toString() {
        return "TagItemMatcher{" + "tag=" + tag + '}';
    }
    public static final ResourceLocation TYPE = new ResourceLocation(OpenTC4.MOD_ID,"tag");
    @Override
    public @NotNull ResourceLocation opentc4$type() {
        return TYPE;
    }
    public static void onDatapackReload(){
        cache.values().forEach(TagItemMatcher::refreshSampleView);
    }
}
