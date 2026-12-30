package com.linearity.opentc4.recipeclean.itemmatch;

import com.linearity.opentc4.OpenTC4;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

public class IgnoresDamageAndCountItemStackMatcher implements RecipeItemMatcher {
    public static final Codec<IgnoresDamageAndCountItemStackMatcher> CODEC = RecordCodecBuilder.create(
            i -> i.group(
                    ItemStack.CODEC.fieldOf("itemstack").forGetter(IgnoresDamageAndCountItemStackMatcher::getStack)
            ).apply(i, IgnoresDamageAndCountItemStackMatcher::of)
    );
    private static final Map<ItemStack, IgnoresDamageAndCountItemStackMatcher> cache = new ConcurrentHashMap<>();
    @Getter
    private final ItemStack stack;
    private final ItemStack[] returnSample;
    private final AtomicInteger damageSample = new AtomicInteger(0);
    private IgnoresDamageAndCountItemStackMatcher(final ItemStack stack) {
        this.stack = stack.copy();
        this.returnSample = new ItemStack[]{stack};
    }

    @Override
    public boolean opentc4$matches(@NotNull ItemStack b) {
        if (this.stack.isEmpty() && b.isEmpty()) return true;
        if (this.stack.isEmpty() || b.isEmpty()) return false;

        boolean nbtEqual = ItemStack.isSameItemSameTags(this.stack, b);

        return this.stack.getItem() == b.getItem() && nbtEqual;
    }

    private final List<ItemStack> availableItemStackSample = new ArrayList<>(1);
    private final List<ItemStack> availableItemStackSampleView = Collections.unmodifiableList(availableItemStackSample);
    @Override
    public @NotNull List<ItemStack> opentc4$getAvailableItemStackSample() {
        int dmg = damageSample.incrementAndGet();
        dmg = dmg%this.stack.getMaxDamage();
        if (dmg < 0){
            dmg += this.stack.getMaxDamage();
        }
        returnSample[0].setDamageValue(dmg);
        availableItemStackSample.set(0, returnSample[0]);
        return availableItemStackSampleView;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof IgnoresDamageAndCountItemStackMatcher that)) return false;
        return opentc4$matches(that.stack) && that.opentc4$matches(stack);
    }

    @Override
    public int hashCode() {
        return stack.hashCode();
    }

    public static @NotNull IgnoresDamageAndCountItemStackMatcher of(ItemStack stack) {
        if (stack.isEmpty()){
            stack = ItemStack.EMPTY;
        }
        return cache.computeIfAbsent(stack, IgnoresDamageAndCountItemStackMatcher::new);
    }

    @Override
    public String toString() {
        return "IgnoresDamageAndCountItemStackMatcher{" + "stack=" + stack + '}';
    }

    public static final ResourceLocation TYPE = new ResourceLocation(OpenTC4.MOD_ID,"ignores_damage_and_count_itemstack");
    @Override
    public @NotNull ResourceLocation opentc4$type() {
        return TYPE;
    }
}
