package com.linearity.opentc4.mixin.client;

import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import com.google.gson.JsonPrimitive;
import com.linearity.opentc4.OpenTC4;
import com.linearity.opentc4.client.*;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.mojang.datafixers.util.Either;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.block.model.BlockElement;
import net.minecraft.client.renderer.block.model.BlockElementFace;
import net.minecraft.client.renderer.block.model.BlockModel;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.client.resources.model.Material;
import net.minecraft.client.resources.model.ModelBaker;
import net.minecraft.client.resources.model.ModelState;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

@Mixin(BlockModel.class)
public class BlockModelMixin {
    @WrapMethod(
            method = "bake(Lnet/minecraft/client/resources/model/ModelBaker;" +
                    "Lnet/minecraft/client/renderer/block/model/BlockModel;" +
                    "Ljava/util/function/Function;" +
                    "Lnet/minecraft/client/resources/model/ModelState;" +
                    "Lnet/minecraft/resources/ResourceLocation;" +
                    "Z)" +
                    "Lnet/minecraft/client/resources/model/BakedModel;"
    )
    private BakedModel opentc4$multiBake(ModelBaker modelBaker,
                                         BlockModel blockModel,
                                         Function<Material, TextureAtlasSprite> function,
                                         ModelState modelState,
                                         ResourceLocation resourceLocation,
                                         boolean bl,
                                         Operation<BakedModel> original){
        if (!(function instanceof IWrappedForMultiModelTextureGetter)){
            function = new WrappedForMultiModelTextureGetter(function);
        }
        return original.call(modelBaker, blockModel, function, modelState, resourceLocation, bl);
    }
    @WrapMethod(
            method = "bakeFace"
    )
    private static BakedQuad opentc4$multiBakeFace(
            BlockElement blockElement,
            BlockElementFace blockElementFace,
            TextureAtlasSprite textureAtlasSprite,
            Direction direction,
            ModelState modelState,
            ResourceLocation resourceLocation,
            Operation<BakedQuad> original){
        if (textureAtlasSprite instanceof MultiTextureAtlasSprite multiTextureAtlasSprite){

            List<BakedQuad> bakedQuads = new ArrayList<>(multiTextureAtlasSprite.sprites.size());
            for (var sprite:multiTextureAtlasSprite.sprites){
                bakedQuads.add(original.call(blockElement, blockElementFace, sprite, direction, modelState, resourceLocation));
            }
            return new MultiBakedQuad(bakedQuads);
        }

        return original.call(blockElement, blockElementFace, textureAtlasSprite, direction, modelState, resourceLocation);
    }

    @Mixin(BlockModel.Deserializer.class)
    public static class DeserializerMixin{
        @Shadow
        private static Either<Material, String> parseTextureLocationOrReference(ResourceLocation arg, String string) {
            throw new UnsupportedOperationException("Implemented via mixin");
        }

        @ModifyExpressionValue(
                method = "getTextureMap",
                at = @At(value = "INVOKE", target = "Ljava/util/Map$Entry;getValue()Ljava/lang/Object;")
        )
        private <V> V opentc4$getTextureMap$getAsString(V original){
            if (!(original instanceof JsonElement e)) {
                return original;
            }
            if (e.isJsonArray()) {
                return (V) new JsonPrimitive(e.getAsJsonArray().toString());
            }
            return original;
        }

        @WrapMethod(
                method = "parseTextureLocationOrReference"
        )
        private static Either<Material, String> opentc4$parseTextureLocationOrReference(
                ResourceLocation atlas,
                String string,
                Operation<Either<Material, String>> original){
            try {
                var parsed = JsonParser.parseString(string);
                if (parsed.isJsonArray()){
                    var list = parsed.getAsJsonArray().asList();
                    System.out.println("found arr " + list);
                    List<Material> list1 = new ArrayList<>(list.size());
                    for (var i = 0; i < list.size(); i++){
                        var o = list.get(i);
                        if (!o.isJsonPrimitive() || !o.getAsJsonPrimitive().isString()) {
                            return original.call(atlas,string);
                        }
                        var element = parseTextureLocationOrReference(atlas, o.getAsString());
                        var m = element.left().orElse(null);
                        var s = element.right().orElse(null);
                        if (m == null){
                            OpenTC4.LOGGER.warn("Texture ref isnt supported for array element now,skipping element: {}",s,new UnsupportedOperationException());
                        }
                        list1.add(m);
                    }
                    return Either.left(new MultiMaterial(list1,atlas));
                }
            }catch (Exception e){
//                OpenTC4.LOGGER.warn("",e);
            }

            return original.call(atlas,string);
        }
    }
}
