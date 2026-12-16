package com.linearity.opentc4;

import com.linearity.opentc4.chatcomponent.ComponentParsing;
import com.linearity.opentc4.utils.CacheInstanceSupplier;
import com.linearity.opentc4.utils.collectionlike.ListenerManager;
import com.linearity.opentc4.utils.collectionlike.coordlookups.CoordLookup;
import com.linearity.opentc4.utils.vanilla1710.BiomeWithTypes;
import dev.architectury.event.events.common.LifecycleEvent;
import dev.architectury.registry.CreativeTabRegistry;
import dev.architectury.registry.client.level.entity.EntityRendererRegistry;
import dev.architectury.registry.registries.DeferredRegister;
import net.minecraft.client.renderer.entity.*;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.flag.FeatureFlagSet;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import thaumcraft.api.crafting.ThaumcraftRecipes;
import thaumcraft.api.listeners.wandconsumption.ThaumcraftWandConsumptionTypes;
import thaumcraft.common.blocks.multipartcomponent.infernalfurnace.InfernalFurnaceLavaBlock;
import thaumcraft.common.entities.championmod.ChampionModifierManager;
import thaumcraft.common.entities.golems.GolemEssentiaJarSearchingHelper;
import thaumcraft.common.entities.golems.GolemHelper;
import thaumcraft.common.items.abstracts.IRepairableItem;
import thaumcraft.api.aspects.Aspects;
import thaumcraft.api.listeners.EventListeners;
import thaumcraft.api.listeners.aspects.item.basic.ItemBasicAspectCalculator;
import thaumcraft.api.listeners.aspects.item.basic.getters.ItemBasicAspectGetter;
import thaumcraft.api.research.ThaumcraftResearches;
import thaumcraft.api.wands.focus.upgrade.ThaumcraftFocusUpgradeTypes;
import thaumcraft.client.fx.migrated.Particles;
import thaumcraft.client.renderers.ThaumcraftRenderers;
import thaumcraft.client.renderers.item.RenderUtils;
import thaumcraft.common.aspects.ThaumcraftItemAspects;
import thaumcraft.common.blocks.ThaumcraftBlockAndItemColors;
import thaumcraft.common.blocks.ThaumcraftBlocks;
import thaumcraft.common.entities.ThaumcraftEntities;
import thaumcraft.common.items.ThaumcraftItemsRegistry;
import thaumcraft.common.lib.effects.ThaumcraftEffects;
import thaumcraft.common.lib.network.PacketHandler;
import thaumcraft.common.lib.network.gamedata.PacketRequestSyncItemAspectsC2S;
import thaumcraft.common.lib.network.gamedata.PacketSyncPaletteS2C;
import thaumcraft.common.lib.network.gamedata.PacketSyncRecipesS2C;
import thaumcraft.common.lib.utils.CropUtils;
import thaumcraft.common.lib.world.HolderCache;
import thaumcraft.common.lib.world.ThaumcraftWorlds;
import thaumcraft.common.lib.world.biomes.ThaumcraftBiomeTags;
import thaumcraft.common.lib.world.dim.cell.properties.CellStateProperties;
import thaumcraft.common.lootbag.ThaumcraftLootBags;
import thaumcraft.common.menu.ThaumcraftGUI;
import thaumcraft.common.items.ThaumcraftItems;
import thaumcraft.common.items.dispensebehavior.ThaumcraftDispenseBehaviors;
import thaumcraft.common.lib.enchantment.ThaumcraftEnchantments;
import thaumcraft.common.lib.events.CommandThaumcraft;
import thaumcraft.common.lib.events.EventHandlerEntity;
import thaumcraft.common.lib.utils.EntityUtils;
import thaumcraft.common.lib.world.registries.ThaumcraftStructures;
import thaumcraft.common.lib.world.registries.ThaumcraftWorldGen;
import thaumcraft.common.lib.world.biomes.ThaumcraftBiomes;
import thaumcraft.common.runicshield.ThaumcraftRunicShieldTypes;
import thaumcraft.common.tiles.ThaumcraftBlockEntities;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.function.Supplier;

import static com.linearity.opentc4.Consts.WandCastingCompoundTagAccessors.WAND_CAP_ACCESSOR;
import static com.linearity.opentc4.Consts.WandCastingCompoundTagAccessors.WAND_ROD_ACCESSOR;
import static com.linearity.opentc4.playerdata.AdditionalPlayerDataManager.syncDataForJoinedPlayer;
import static dev.architectury.event.events.common.LifecycleEvent.SERVER_STARTED;
import static dev.architectury.event.events.common.PlayerEvent.PLAYER_JOIN;
import static thaumcraft.api.crafting.ThaumcraftRecipes.registerRecipesClient;
import static thaumcraft.common.entities.ThaumcraftEntities.Registry.*;
import static thaumcraft.common.items.ThaumcraftItemInstances.*;
import static thaumcraft.common.lib.network.gamedata.PacketRequestSyncItemAspectsC2S.syncAspectsToPlayer;

public final class OpenTC4 {
    //changed:throw duplicate -> log error(maybe override by kjs so i will need to provide a way)
    //remember to change flag for your need and change it back if possible
    public static boolean logDuplicate = false;
    public static boolean throwDuplicate = false;

    public static boolean DEBUG_FLAG = true;
    public static class DebugFlags {
        public static boolean VALIDATE_MARKER_COLOR = true;
        public static boolean CHECK_RESEARCH_RENDER_LOCATION_SAME_FLAG = true;
        public static boolean CHECK_TAG_ACCESSOR_WHEN_DEBUG = true;
        public static boolean CANT_FILL_BACK_FLUID_WARN = true;
    }

    public static final String MOD_ID = "thaumcraft";
    public static final String MOD_NAME = "OpenTC4";
    public static PlatformUniqueUtils platformUtils;
    public static final Logger LOGGER = LogManager.getLogger(MOD_NAME);

    public static void init(PlatformUniqueUtils utils) {
        OpenTC4.platformUtils = utils;

        utils.registerCommand(CommandThaumcraft::register);


    }



    public static void onInitialize() {

        SERVER_STARTED.register(instance -> onDatapackReload());
        Aspects.init();
        //oh i can see someone want it "Da---ta---Dri---ven" cause of lazy to write researchItem in java
        //but i wont provide all Json2ResearchItem parser,you have to make it yourself
        //and i dont recommend json loads aspect since there could be typo easily
        ThaumcraftResearches.init();
        ThaumcraftWandConsumptionTypes.init();

        ThaumcraftRunicShieldTypes.init();
        ThaumcraftBlocks.init();
        ThaumcraftItems.init();
        ThaumcraftBlockEntities.init();
        ThaumcraftFocusUpgradeTypes.init();
        ThaumcraftEntities.init();
        ThaumcraftDispenseBehaviors.init();
        BiomeWithTypes.init();
        EventHandlerEntity.init();
        EntityUtils.init();
//        ThaumcraftBiomes.init();
        ThaumcraftBiomeTags.init();
        ThaumcraftEnchantments.init();
        ThaumcraftWorldGen.init();
        ThaumcraftStructures.init();
        ThaumcraftWorlds.init();
        ThaumcraftGUI.init();

        EventListeners.init();
        ThaumcraftItemAspects.init();

        ChampionModifierManager.init();

        CropUtils.init();
        GolemEssentiaJarSearchingHelper.init();
        CellStateProperties.init();
        ThaumcraftRecipes.init();

        CoordLookup.Default.init();
        PacketHandler.init();
        ThaumcraftEffects.init();
        ThaumcraftCreativeTab.init();

        platformUtils.init();
        PLAYER_JOIN.register(player -> {
            new PacketSyncPaletteS2C().opentc4$sendTo(player);
            syncAspectsToPlayer(player);//i mean server (item owned) aspects
            new PacketSyncRecipesS2C().sendTo(player);
            syncDataForJoinedPlayer(player);
        });

        ComponentParsing.init();

    }
    public static void onInitializeClient() {
        Particles.init();
        OpenTC4CommonProxy.INSTANCE = new OpenTC4ClientProxy();
        RenderUtils.init();
        ThaumcraftBlockAndItemColors.init();
        ThaumcraftRenderers.init();
        registerRecipesClient();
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
    }

    public static void onCommonSetup(){

    }

    public static void onClientStarted() {
    }

    public static void onDatapackReload(){
        //caches
        {
            HolderCache.onDatapackReload();
            IRepairableItem.onDatapackReload();
        }

        ThaumcraftLootBags.onDatapackReload();

        ThaumcraftItemsRegistry.onDatapackReload();
        GolemHelper.onDatapackReload();

        ThaumcraftRecipes.onDatapackReload();
        InfernalFurnaceLavaBlock.InfernalFurnaceSmeltingBonusManager.onDatapackReload();
        BiomeWithTypes.onDatapackReload();


        afterOnDatapackReload();
    }

    public static void afterOnDatapackReload() {
        PacketRequestSyncItemAspectsC2S.resultToSync.clear();
        ItemBasicAspectCalculator.onDatapackReload();
        ItemBasicAspectGetter.onDatapackReload();
        platformUtils.getServer().getAllLevels().forEach(level -> {
            level.players().forEach(PacketRequestSyncItemAspectsC2S::syncAspectsToPlayer);
        });
    }
}
