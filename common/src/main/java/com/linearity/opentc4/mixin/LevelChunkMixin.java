package com.linearity.opentc4.mixin;

import com.linearity.opentc4.mixinattachments.CoordLookupOwnerLevel;
import com.linearity.opentc4.utils.collectionlike.coordlookups.CoordLookup;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.chunk.LevelChunk;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

@Mixin(LevelChunk.class)
public class LevelChunkMixin implements CoordLookupOwnerLevel{

    //TODO:[maybe wont finished]find out why this passes to blockEntity
    @Shadow
    @Final
    Level level;

    @Override
    public <T> void opentc4$registerCoordLookupForLevel(CoordLookupTypeKey<T> type, CoordLookup<T> coordLookup) {
        ((CoordLookupOwnerLevel)level).opentc4$registerCoordLookupForLevel(type, coordLookup);
    }

    @Override
    public <T> Collection<CoordLookup<T>> opentc4$getCoordLookupsForType(CoordLookupTypeKey<T> type) {
        return ((CoordLookupOwnerLevel)level).opentc4$getCoordLookupsForType(type);
    }
}
