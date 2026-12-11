package thaumcraft.api.crafting.vanillarecipes;

import net.minecraft.core.RegistryAccess;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.inventory.CraftingContainer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.CraftingBookCategory;
import net.minecraft.world.item.crafting.CustomRecipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.IAspectDyeableItem;
import thaumcraft.api.aspects.IEssentiaContainerItem;

import static com.linearity.opentc4.Consts.WandCastingCompoundTagAccessors.WAND_CAP_ACCESSOR;
import static com.linearity.opentc4.Consts.WandCastingCompoundTagAccessors.WAND_ROD_ACCESSOR;
import static com.linearity.opentc4.SomeRecipeItemMatchers.WOODEN_STICK_MATCHER;
import static thaumcraft.api.crafting.ThaumcraftRecipes.RecipeSerializers.ASPECT_DYEABLE_RECIPE;
import static thaumcraft.common.items.ThaumcraftItemInstances.*;

public class IronCapWoodWandRodRecipe extends CustomRecipe {
    public IronCapWoodWandRodRecipe(ResourceLocation resourceLocation, CraftingBookCategory craftingBookCategory) {
    super(resourceLocation, craftingBookCategory);
}

    @Override
    public boolean matches(CraftingContainer container, Level level) {
        var h = container.getHeight();
        var w = container.getWidth();
        if (h >= 3 && w >= 3) {
            var c = container.getItems().stream().filter(i -> !i.isEmpty()).count();
            if (c == 3){
                var capA = container.getItems().get(w*0 + 2);
                var rod = container.getItems().get(w*1 + 1);
                var capB = container.getItems().get(w*2);
                if (capA.getItem() == capB.getItem() && capB.getItem() == IRON_WAND_CAP()){
                    if (WOODEN_STICK_MATCHER.opentc4$matches(rod)){
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override
    public @NotNull ItemStack assemble(CraftingContainer container, RegistryAccess registryAccess) {
        var wandResult = WAND_CASTING().getDefaultInstance();
        var tag = wandResult.getOrCreateTag();
        WAND_CAP_ACCESSOR.writeToCompoundTag(tag,IRON_WAND_CAP().getDefaultInstance());
        WAND_ROD_ACCESSOR.writeToCompoundTag(tag,WOOD_WAND_ROD().getDefaultInstance());
        return wandResult.copy();
    }

    @Override
    public boolean canCraftInDimensions(int i, int j) {
        return i*j>=2;
    }

    @Override
    public @NotNull RecipeSerializer<?> getSerializer() {
        return ASPECT_DYEABLE_RECIPE.get();
    }
}
