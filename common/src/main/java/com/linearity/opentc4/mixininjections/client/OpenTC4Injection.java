package com.linearity.opentc4.mixininjections.client;

import com.linearity.opentc4.KeyBindingEvents;
import com.linearity.opentc4.OpenTC4ClientProxy;
import com.linearity.opentc4.OpenTC4CommonProxy;
import dev.architectury.registry.client.level.entity.EntityRendererRegistry;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.renderer.entity.ItemEntityRenderer;
import net.minecraft.client.renderer.entity.SlimeRenderer;
import net.minecraft.client.renderer.entity.ZombieRenderer;
import thaumcraft.client.fx.migrated.Particles;
import thaumcraft.client.renderers.ThaumcraftRenderers;
import thaumcraft.client.renderers.entity.EmberRenderer;
import thaumcraft.client.renderers.item.RenderUtils;
import thaumcraft.common.blocks.ThaumcraftBlockAndItemColors;

import static thaumcraft.api.crafting.ThaumcraftRecipes.registerRecipesClient;
import static thaumcraft.common.entities.ThaumcraftEntities.Registry.*;

@Environment(EnvType.CLIENT)
public class OpenTC4Injection {
    public static void initializeClient() {
        Particles.init();
        OpenTC4CommonProxy.INSTANCE = new OpenTC4ClientProxy();
        RenderUtils.init();
        ThaumcraftBlockAndItemColors.init();
        ThaumcraftRenderers.init();
        registerRecipesClient();
        {
            EntityRendererRegistry.register(
                    SUPPLIER_EMBER, EmberRenderer::new
            );
        }
        EntityRendererRegistry.register(
                SUPPLIER_THAUMIC_SLIME, SlimeRenderer::new
        );
        EntityRendererRegistry.register(
                SUPPLIER_SPECIAL_ITEM, ItemEntityRenderer::new
        );
        EntityRendererRegistry.register(
                SUPPLIER_FOLLOWING_ITEM, ItemEntityRenderer::new
        );
        EntityRendererRegistry.register(
                SUPPLIER_BRAINY_ZOMBIE, ZombieRenderer::new
        );
        EntityRendererRegistry.register(
                SUPPLIER_GIANT_BRAINY_ZOMBIE, ZombieRenderer::new
        );
        KeyBindingEvents.init();

    }
}
