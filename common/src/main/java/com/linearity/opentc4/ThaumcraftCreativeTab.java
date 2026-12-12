package com.linearity.opentc4;

import com.linearity.opentc4.utils.CacheInstanceSupplier;
import dev.architectury.registry.CreativeTabRegistry;
import dev.architectury.registry.registries.DeferredRegister;
import dev.architectury.registry.registries.RegistrySupplier;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.flag.FeatureFlagSet;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import thaumcraft.common.items.ThaumcraftItemsRegistry;

import java.util.ArrayList;
import java.util.Optional;
import java.util.function.Supplier;

import static com.linearity.opentc4.Consts.WandCastingCompoundTagAccessors.WAND_CAP_ACCESSOR;
import static com.linearity.opentc4.Consts.WandCastingCompoundTagAccessors.WAND_ROD_ACCESSOR;
import static thaumcraft.common.items.ThaumcraftItemInstances.*;

public class ThaumcraftCreativeTab {

    public static final DeferredRegister<CreativeModeTab> REGISTRY = DeferredRegister.create(OpenTC4.MOD_ID, Registries.CREATIVE_MODE_TAB);
    public static final RegistrySupplier<CreativeModeTab> SUPPLIER = REGISTRY.register("tctab",() -> CreativeTabRegistry.create(
            Component.translatable("itemGroup.thaumcraft"),
            new CacheInstanceSupplier<>(() -> {
                var wandResult = WAND_CASTING().getDefaultInstance();
                var tag = wandResult.getOrCreateTag();
                WAND_CAP_ACCESSOR.writeToCompoundTag(tag,IRON_WAND_CAP().getDefaultInstance());
                WAND_ROD_ACCESSOR.writeToCompoundTag(tag,WOOD_WAND_ROD().getDefaultInstance());
                return wandResult;
            })
    ));
    public static void init(){
        REGISTRY.register();
        var tab = SUPPLIER.get();
//        tab.buildContents(
//                new CreativeModeTab.ItemDisplayParameters(
//                        FeatureFlagSet.of(),
//                        false,
//                        new HolderLookup.Provider() {
//                            @Override
//                            public <T> Optional<HolderLookup.RegistryLookup<T>> lookup(ResourceKey<? extends Registry<? extends T>> resourceKey) {
//                                return Optional.empty();
//                            }
//                        }
//                )
//        );
        var items = new ArrayList<Supplier<Item>>();
        ThaumcraftItemsRegistry.ITEMS.iterator().forEachRemaining(items::add);
        CreativeTabRegistry.appendBuiltinStack(tab,
                items.stream().map(s -> (Supplier<ItemStack>) () -> s.get().getDefaultInstance()
                ).toArray(Supplier[]::new));
        CreativeTabRegistry.appendBuiltinStack(tab,() -> {
            var wandResult = WAND_CASTING().getDefaultInstance();
            var tag = wandResult.getOrCreateTag();
            WAND_CAP_ACCESSOR.writeToCompoundTag(tag,IRON_WAND_CAP().getDefaultInstance());
            WAND_ROD_ACCESSOR.writeToCompoundTag(tag,WOOD_WAND_ROD().getDefaultInstance());
            WAND_CASTING().addAllCentiVis(wandResult,WAND_CASTING().getAllCentiVisCapacity(wandResult));
            return wandResult;
        });
        CreativeTabRegistry.appendBuiltinStack(tab,() -> {
            var wandResult = WAND_CASTING().getDefaultInstance();
            var tag = wandResult.getOrCreateTag();
            WAND_CAP_ACCESSOR.writeToCompoundTag(tag,GOLD_WAND_CAP().getDefaultInstance());
            WAND_ROD_ACCESSOR.writeToCompoundTag(tag,GREATWOOD_WAND_ROD().getDefaultInstance());
            WAND_CASTING().addAllCentiVis(wandResult,WAND_CASTING().getAllCentiVisCapacity(wandResult));
            return wandResult;
        });
        CreativeTabRegistry.appendBuiltinStack(tab,() -> {
            var wandResult = WAND_CASTING().getDefaultInstance();
            var tag = wandResult.getOrCreateTag();
            WAND_CAP_ACCESSOR.writeToCompoundTag(tag,THAUMIUM_WAND_CAP().getDefaultInstance());
            WAND_ROD_ACCESSOR.writeToCompoundTag(tag,SILVERWOOD_WAND_ROD().getDefaultInstance());
            WAND_CASTING().addAllCentiVis(wandResult,WAND_CASTING().getAllCentiVisCapacity(wandResult));
            return wandResult;
        });
    }
}
