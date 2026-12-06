package thaumcraft.api.crafting;

import com.linearity.opentc4.recipeclean.itemmatch.RecipeItemMatcher;
import com.linearity.opentc4.recipeclean.itemmatch.TagItemMatcher;
import thaumcraft.api.crafting.crucible.CrucibleRecipe;
import thaumcraft.api.crafting.infusion.InfusionRecipe;
import thaumcraft.common.lib.network.gamedata.PacketSyncRecipesS2C;

import static com.linearity.opentc4.OpenTC4.platformUtils;

public class ThaumcraftRecipes {


    public static void init(){
        RecipeItemMatcher.init();
        InfusionRecipe.init();

        ThaumcraftSimpleRecipesReloadListeners.init();
    }

    public static void onDatapackReload() {
        var server = platformUtils.getServer();
        if (server != null) {
            server.getAllLevels().forEach(
                    level -> new PacketSyncRecipesS2C().sendTo(level.players())
            );
        }
        TagItemMatcher.onDatapackReload();
        CrucibleRecipe.onDatapackReload();
    }

}
