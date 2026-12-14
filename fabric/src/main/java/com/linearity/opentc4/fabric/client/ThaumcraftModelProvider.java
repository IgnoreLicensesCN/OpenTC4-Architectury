package com.linearity.opentc4.fabric.client;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import dev.felnull.specialmodelloader.api.data.SpecialModelDataGenHelper;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricModelProvider;
import net.minecraft.data.models.BlockModelGenerators;
import net.minecraft.data.models.ItemModelGenerators;
import net.minecraft.data.models.blockstates.BlockStateGenerator;
import net.minecraft.data.models.model.ModelLocationUtils;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.level.block.Block;
import thaumcraft.common.blocks.ThaumcraftBlocks;
import thaumcraft.common.items.ThaumcraftItemsRegistry;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

import static thaumcraft.common.items.ThaumcraftItemInstances.THAUMOMETER;


public class ThaumcraftModelProvider extends FabricModelProvider {

    public static final List<Consumer<ItemModelGenerators>> itemModelGenerators = new ArrayList<>(40){
        @Override
        public boolean add(Consumer<ItemModelGenerators> itemModelGeneratorsConsumer) {
            if (itemModelGeneratorInstance != null) {
                itemModelGeneratorsConsumer.accept(itemModelGeneratorInstance);
            }
            return super.add(itemModelGeneratorsConsumer);
        }
    };
    public static ThaumcraftModelProvider INSTANCE;
    public ThaumcraftModelProvider(FabricDataOutput output) {
        super(output);
        INSTANCE = this;
    }

    @Override
    public void generateBlockStateModels(BlockModelGenerators blockModelGenerators) {
        //TODO?
        for (var rs: ThaumcraftItemsRegistry.ITEMS) {
            var i = rs.get();
            var itemID = rs.getId();
            if (i instanceof BlockItem) {

                ResourceLocation itemModelId = new ResourceLocation(
                        itemID.getNamespace(),
                        "item/" + itemID.getPath()
                );
                blockModelGenerators.modelOutput.accept(itemModelId, () -> {
                    JsonObject itemModel = new JsonObject();
                    itemModel.addProperty("parent", "thaumcraft:block/"+ itemID.getPath());
                    return itemModel;
                });
            }
            else if(i != THAUMOMETER()){
                ResourceLocation itemModelId = new ResourceLocation(
                        itemID.getNamespace(),
                        "item/" + itemID.getPath()
                );
                blockModelGenerators.modelOutput.accept(itemModelId, () -> {
                    JsonObject itemModel = new JsonObject();
                    itemModel.addProperty("parent", "minecraft:item/generated");
                    var layerJson = new JsonObject();
                    layerJson.addProperty("layer0",itemModelId.toString());
                    itemModel.add("textures", layerJson);
                    return itemModel;
                });
            }
        }
        for (var rs : ThaumcraftBlocks.Registry.BLOCKS) {
            Block b = rs.get();
            if (b.getStateDefinition().getPossibleStates().size() == 1) {
                ResourceLocation blockId = rs.getId();
                ResourceLocation blockModelId = new ResourceLocation(
                        blockId.getNamespace(),
                        "block/" + blockId.getPath()
                );
                ResourceLocation itemModelId = new ResourceLocation(
                        blockId.getNamespace(),
                        "item/" + blockId.getPath()
                );

                // 1. 生成固定的单变体 blockstate JSON
                blockModelGenerators.blockStateOutput.accept(new BlockStateGenerator() {
                    @Override
                    public Block getBlock() {
                        return b;
                    }

                    @Override
                    public JsonElement get() {
                        JsonObject variant = new JsonObject();
                        variant.addProperty("model", blockModelId.toString());

                        JsonObject variants = new JsonObject();
                        variants.add("", variant);

                        JsonObject root = new JsonObject();
                        root.add("variants", variants);
                        return root;
                    }
                });

                // 2. 生成物品模型，parent 指向对应的 block 模型（继承 block 里的材质与结构）
//                blockModelGenerators.modelOutput.accept(itemModelId, () -> {
//                    JsonObject itemModel = new JsonObject();
//                    itemModel.addProperty("parent", blockModelId.toString());
//                    return itemModel;
//                });
            }
        }
    }
    public static ItemModelGenerators itemModelGeneratorInstance;
    @Override
    public void generateItemModels(ItemModelGenerators itemModelGenerator) {
        itemModelGeneratorInstance = itemModelGenerator;
        for (Consumer<ItemModelGenerators> itemModelGeneratorConsumer : itemModelGenerators) {
            itemModelGeneratorConsumer.accept(itemModelGenerator);
        }
    }


}