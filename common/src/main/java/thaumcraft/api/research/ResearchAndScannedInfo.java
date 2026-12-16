package thaumcraft.api.research;

import net.minecraft.core.RegistryAccess;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import org.jetbrains.annotations.*;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.Aspects;
import thaumcraft.api.aspects.aspectlists.AspectList;
import thaumcraft.api.aspects.aspectlists.baseimpl.ArrayAspectList;
import thaumcraft.api.aspects.aspectlists.unmodifiable.UnmodifiableAspectList;
import thaumcraft.api.aspects.aspectlists.baseimpl.HashAspectList;
import thaumcraft.api.scan.ThaumcraftScannedTypes;
import thaumcraft.common.lib.network.playerdata.syncdata.scan.PacketSyncAllScannedS2C;
import thaumcraft.common.lib.network.playerdata.syncdata.PacketSyncResearchAspectsS2C;
import thaumcraft.common.lib.network.playerdata.syncdata.PacketSyncResearchCompletedS2C;
import thaumcraft.common.lib.network.playerdata.updatedata.PacketUpdateAspectS2C;
import thaumcraft.common.lib.network.playerdata.updatedata.PacketUpdateScannedS2C;
import thaumcraft.common.lib.resourcelocations.ClueResourceLocation;
import thaumcraft.common.lib.resourcelocations.ResearchItemResourceLocation;
import thaumcraft.common.lib.resourcelocations.ScannedTypeResourceLocation;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

import static thaumcraft.api.listeners.aspects.item.basic.getters.ItemBasicAspectGetter.getBasicAspects;

//i have to say this one is misunderstanding.
//It just like "Oh i need some string to record something"
// not all research need this,I can just say "you've picked PrimePearl >= 1(MC statics or whatever)"
// (or i may lookup items scanned for resource location) so research is unlocked
// (or some advancement?like twilight forest)
public class ResearchAndScannedInfo {
    public boolean infoOwnerScanning = false;
    @ApiStatus.Internal//idk if use public do you have other ideas than methods below?
    public final Collection<ResearchItemResourceLocation> completedResearches = ConcurrentHashMap.newKeySet();
    @ApiStatus.Internal
    public final Collection<ClueResourceLocation> completedClues = ConcurrentHashMap.newKeySet();
    @ApiStatus.Internal
    public /*client need ordered one to display so not final*/ @NotNull AspectList<Aspect> owningResearchAspect = new HashAspectList<>();
    {
        owningResearchAspect.addAll(INITIAL_ASPECTS);
    }
    public static final AspectList<Aspect> INITIAL_ASPECTS = new HashAspectList<>();
    static {
        INITIAL_ASPECTS.addAll(UnmodifiableAspectList.of(
                Aspects.EARTH,10,
                Aspects.WATER,10,
                Aspects.FIRE,10,
                Aspects.AIR,10,
                Aspects.ORDER,10,
                Aspects.ENTROPY,10
        ));
    }
    @ApiStatus.Internal/*only for serialization and de~*/
    public final Map<ScannedTypeResourceLocation, Set<ResourceLocation>> scannedThings = new ConcurrentHashMap<>(){
        @Override
        public void putAll(Map<? extends ScannedTypeResourceLocation, ? extends Set<ResourceLocation>> m) {
            super.putAll(m);
            scannedThingsView.clear();
        }

        @Override
        public Set<ResourceLocation> put(@NotNull ScannedTypeResourceLocation key, @NotNull Set<ResourceLocation> value) {
            scannedThingsView.remove(key);
            return super.put(key, value);
        }
    };
    protected final Map<ScannedTypeResourceLocation, Set<ResourceLocation>> scannedThingsView = new ConcurrentHashMap<>();
    protected static <T> Set<T> getNewEmptyInnerSet(){
        return ConcurrentHashMap.newKeySet();
    }
    public boolean hasResearchID(ResearchItemResourceLocation researchID){
        return completedResearches.contains(researchID);
    }

    public void addResearchID(ResearchItemResourceLocation researchID){
        completedResearches.add(researchID);
    }
    public boolean hasClue(ClueResourceLocation clueID){
        return completedClues.contains(clueID);
    }
    public void addClue(ClueResourceLocation clueID){
        completedClues.add(clueID);
    }
    public boolean hasResearchAspect(Aspect aspect){
        return owningResearchAspect.containsKey(aspect);
    }
    public int getResearchAspect(Aspect aspect){
        return owningResearchAspect.get(aspect);
    }
    public void addResearchAspect(Aspect aspect,int amount){
        owningResearchAspect.addAll(aspect,amount);
    }

    public void addResearchAspectAndTrySyncToPlayer(Aspect aspect, int amount, LivingEntity living){
        this.addResearchAspect(aspect, amount);
        if (living instanceof ServerPlayer serverPlayer){
            new PacketUpdateAspectS2C(aspect, amount, this.getResearchAspect(aspect)).opentc4$sendTo(serverPlayer);
        }
    }
    public void setResearchAspect(Aspect aspect,int amount){
        owningResearchAspect.set(aspect,amount);
    }
    public void addScannedForType(ScannedTypeResourceLocation scannedType,ResourceLocation thingsScanned){
        scannedThings.computeIfAbsent(scannedType,k -> getNewEmptyInnerSet()).add(thingsScanned);
    }
    public void addScannedForTypeAndTrySyncToPlayer(LivingEntity living, ScannedTypeResourceLocation scannedType, ResourceLocation thingsScanned){
        addScannedForType(scannedType,thingsScanned);
        if (living instanceof ServerPlayer serverPlayer){
            new PacketUpdateScannedS2C(scannedType,thingsScanned).opentc4$sendTo(serverPlayer);
        }
    }
    public boolean hasScannedForType(ScannedTypeResourceLocation scannedType,ResourceLocation thingsToKnowIfScanned){
        var scannedSet = scannedThings.get(scannedType);
        if (scannedSet == null){
            return false;
        }
        return scannedSet.contains(thingsToKnowIfScanned);
    }
    public @UnmodifiableView Set<ResourceLocation> getScannedForTypeView(ScannedTypeResourceLocation scannedType){
        var scannedSet = scannedThings.computeIfAbsent(scannedType,_ignored -> getNewEmptyInnerSet());
        var result = scannedThingsView.get(scannedType);
        if (result == null){
            result = Collections.unmodifiableSet(scannedSet);
            scannedThings.put(scannedType,result);
        }
        return result;
    }


    public @Nullable static ResearchAndScannedInfo getFromLiving(LivingEntity living){
        if (living instanceof IResearchAndScannedInfoOwnerLivingEntity owner){
            return owner.getResearchAndScannedInfo();
        }
        return null;
    }
    public @NotNull static ResearchAndScannedInfo getFromLiving(Player player){
        if (player instanceof IResearchAndScannedInfoOwnerLivingEntity owner){
            return Objects.requireNonNull(owner.getResearchAndScannedInfo());
        }
        throw new IllegalStateException("player should have ResearchAndScannedInfo instance!");
    }
    public static void setForLiving(LivingEntity living, ResearchAndScannedInfo researchAndScannedInfo){
        if (living instanceof IResearchAndScannedInfoOwnerLivingEntity owner){
            owner.setResearchAndScannedInfo(researchAndScannedInfo);
        }
    }
    public void syncAllSendPacket(ServerPlayer player){
        syncResearchSendPacket(player);
        syncClueSendPacket(player);
        syncOwningAspectSendPacket(player);
        syncScannedSendPacket(player);
    }
    public void syncResearchSendPacket(ServerPlayer player){
        new PacketSyncResearchCompletedS2C(this).opentc4$sendTo(player);
    }
    public void syncClueSendPacket(ServerPlayer player){
        new PacketSyncResearchCompletedS2C(this).opentc4$sendTo(player);
    }
    public void syncOwningAspectSendPacket(ServerPlayer player){
        new PacketSyncResearchAspectsS2C(owningResearchAspect).opentc4$sendTo(player);
    }
    public void syncScannedSendPacket(ServerPlayer player){
        new PacketSyncAllScannedS2C(scannedThings).opentc4$sendTo(player);
    }
    public void syncResearchClientSide(Collection<ResearchItemResourceLocation> researchIDs){
        this.completedResearches.clear();
        this.completedResearches.addAll(researchIDs);
    }
    public void syncClueClientSide(Collection<ClueResourceLocation> clueIDs){
        this.completedClues.clear();
        this.completedClues.addAll(clueIDs);
    }
    public void syncResearchAspectClientSide(AspectList<Aspect> aspects){
        AspectList<Aspect> owning = new ArrayAspectList<>();
        owning.addAll(aspects);
        this.owningResearchAspect = owning;
    }
    public void syncScannedClientSide(Map<ScannedTypeResourceLocation, Set<ResourceLocation>> things){
        this.scannedThings.clear();
        this.scannedThings.putAll(things);
    }
    public void syncScannedClientSide(ScannedTypeResourceLocation type,Set<ResourceLocation> things){
        this.scannedThings.remove(type);
        this.scannedThings.put(type,things);
    }

    //TODO:also do it for something else like entity?
    public boolean scannedHasAspect(Aspect aspect, boolean isClientSide, RegistryAccess registry){
        return scannedHasAspectForItem(aspect,isClientSide,registry);
    }
    public boolean scannedHasAspect(Set<Aspect> aspects, boolean isClientSide, RegistryAccess registry){
        return scannedHasAspectForItem(aspects,isClientSide,registry);
    }

    //result cache
    protected Set<Aspect> checkScannedAspect = getNewEmptyInnerSet();
    public boolean scannedHasAspectForItem(Aspect aspect,boolean isClientSide,RegistryAccess registry){
        if (aspect.isEmpty()){return true;}
        if (checkScannedAspect.contains(aspect)) {
            return true;
        }
        var reg = registry.registryOrThrow(Registries.ITEM);
        for (var itemResLoc:getScannedForTypeView(ThaumcraftScannedTypes.ITEM)){
            var item = reg.get(itemResLoc);
            if (item != null){
                var basicAspects = getBasicAspects(item,isClientSide).keySet();
                checkScannedAspect.addAll(basicAspects);
                if (basicAspects.contains(aspect)){
                    return true;
                }
            }
        }
        return false;
    }
    public boolean scannedHasAspectForItem(
            Collection<Aspect> aspects,
            boolean isClientSide,
            RegistryAccess registry
    ){
        if (checkScannedAspect.containsAll(aspects)) {
            return true;
        }
        aspects = new HashSet<>(aspects);
        var reg = registry.registryOrThrow(Registries.ITEM);
        for (var itemResLoc:getScannedForTypeView(ThaumcraftScannedTypes.ITEM)){
            var item = reg.get(itemResLoc);
            if (item != null){
                var basicAspects = getBasicAspects(item,isClientSide).keySet();
                checkScannedAspect.addAll(basicAspects);
                aspects.removeAll(basicAspects);
                if (aspects.isEmpty()){
                    return true;
                }
            }
        }
        return aspects.isEmpty();
    }

}
