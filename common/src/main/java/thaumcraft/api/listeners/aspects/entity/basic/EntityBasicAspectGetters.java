package thaumcraft.api.listeners.aspects.entity.basic;

import com.google.common.collect.MapMaker;
import com.linearity.annotations.ShouldNotModify;
import com.mojang.authlib.GameProfile;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.player.Player;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Unmodifiable;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.Aspects;
import thaumcraft.api.aspects.aspectlists.AspectList;
import thaumcraft.api.aspects.aspectlists.unmodifiable.UnmodifiableAspectList;
import thaumcraft.api.aspects.aspectlists.unmodifiable.UnmodifiableAspectView;
import thaumcraft.api.aspects.aspectlists.baseimpl.HashAspectList;

import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;

import static thaumcraft.common.entities.ThaumcraftEntities.ThaumcraftEntityTypeInstances.*;
import static thaumcraft.common.entities.ThaumcraftEntities.ThaumcraftEntityTypeInstances.CULTIST_CLERIC;

public enum EntityBasicAspectGetters {
    ENTITY_BASIC(
            new EntityBasicAspectGetter(0) {
                @Override
                public UnmodifiableAspectList<Aspect> onGetBasicAspect(Entity entityToGetAspect, UnmodifiableAspectList<Aspect> aspects) {
                    return onEntityBasic(entityToGetAspect, aspects);
                }
            }
    ),
    PLAYER_BASIC(
            new EntityBasicAspectGetter(100) {
                @Override
                public UnmodifiableAspectList<Aspect> onGetBasicAspect(Entity entityToGetAspect, UnmodifiableAspectList<Aspect> aspects) {
                    return onPlayerBasic(entityToGetAspect, aspects);
                }
            }
    ),
    ;

    private static UnmodifiableAspectList<Aspect> onEntityBasic(Entity entityToGetAspect, UnmodifiableAspectList<Aspect> aspects) {
        return aspects.addAllAsNew(EntityBasicAspectGetters.getBasicAspectsForEntityType(entityToGetAspect.getType()));
    }

    private static UnmodifiableAspectList<Aspect> onPlayerBasic(Entity entityToGetAspect, UnmodifiableAspectList<Aspect> aspects) {
        if (entityToGetAspect instanceof Player player) {
            aspects = aspects.addAllAsNew(EntityBasicAspectGetters.getAspectsForPlayer(player));
        }
        return aspects;
    }

    private static final Map<EntityType<?>,@Unmodifiable AspectList<Aspect>> ENTITY_TYPE_TO_ASPECTS = new ConcurrentHashMap<>();
    private static final Map<TagKey<EntityType<?>>,@Unmodifiable AspectList<Aspect>> ADDITIONAL_ENTITY_TYPE_ASPECTS = new ConcurrentHashMap<>();
    private static final Map<EntityType<?>,@Unmodifiable AspectList<Aspect>> CALCULATED_RESULT = new ConcurrentHashMap<>();
    private static final Map<String,@Unmodifiable AspectList<Aspect>> ASPECTS_FOR_PLAYER = new MapMaker().weakKeys().makeMap();
    private static final Map<String,@Unmodifiable AspectList<Aspect>> ASPECTS_FOR_PLAYER_SPECIAL_NAMES = new ConcurrentHashMap<>();

    static {
        ASPECTS_FOR_PLAYER_SPECIAL_NAMES.put("azanor",UnmodifiableAspectList.of(Aspects.ELDRITCH, 20, Aspects.MAN, 4));//Greetings!
        ASPECTS_FOR_PLAYER_SPECIAL_NAMES.put("direwolf20",UnmodifiableAspectList.of(Aspects.BEAST, 20, Aspects.MAN, 4));//https://www.youtube.com/user/direwolf20
        ASPECTS_FOR_PLAYER_SPECIAL_NAMES.put("pahimar",UnmodifiableAspectList.of(Aspects.EXCHANGE, 20, Aspects.MAN, 4));//ee3 author?idk
        ASPECTS_FOR_PLAYER_SPECIAL_NAMES.put("acdeasdff",UnmodifiableAspectList.of(Aspects.MECHANISM, 20, Aspects.MAN, 4));//yeah this is just for me XD
    }

    public final EntityBasicAspectGetter listener;
    EntityBasicAspectGetters(EntityBasicAspectGetter listener) {
        this.listener = listener;
    }

    public static @Unmodifiable AspectList<Aspect> getBasicAspectsForEntityType(EntityType<?> entityType){
        return CALCULATED_RESULT.computeIfAbsent(
                entityType,
                type -> {
                    var result = new HashAspectList<>();
                    result.addAll(ENTITY_TYPE_TO_ASPECTS.getOrDefault(type, UnmodifiableAspectList.EMPTY));

                    for (var entry : ADDITIONAL_ENTITY_TYPE_ASPECTS.entrySet()) {
                        if (type.is(entry.getKey())){
                            result.addAll(entry.getValue());
                        }
                    }

                    return new UnmodifiableAspectView<>(result);
                }
        );
    }

    public static void addAspectsForEntityTag(TagKey<EntityType<?>> tag, @ShouldNotModify AspectList<Aspect> aspects, boolean overrideAllBefore){
        if (overrideAllBefore){
            ADDITIONAL_ENTITY_TYPE_ASPECTS.put(tag,aspects);
        }else {
            var toPut = new HashAspectList<>();
            toPut.addAll(aspects);
            toPut.addAll(ADDITIONAL_ENTITY_TYPE_ASPECTS.getOrDefault(tag, UnmodifiableAspectList.EMPTY));
            ADDITIONAL_ENTITY_TYPE_ASPECTS.put(tag,new UnmodifiableAspectView<>(toPut));
        }
        CALCULATED_RESULT.clear();
    }

    public static void addBasicAspectsForEntity(EntityType<?> entityType, @Unmodifiable AspectList<Aspect> aspects){
        var result = new HashAspectList<>();
        result.addAll(aspects);
        result.addAll(ENTITY_TYPE_TO_ASPECTS.getOrDefault(entityType,UnmodifiableAspectList.EMPTY));
        ENTITY_TYPE_TO_ASPECTS.put(entityType,result);
    }

    public static void onDatapackReload(){
        CALCULATED_RESULT.clear();
    }

    public static @Unmodifiable AspectList<Aspect> getAspectsForPlayer(Player player){
        return getAspectsForGameProfile(player.getGameProfile());
    }
    public static @Unmodifiable AspectList<Aspect> getAspectsForGameProfile(GameProfile profile){
        return getAspectsForPlayerName(getSafeStringForResourceLocation(profile.getName()));
    }
    public static @Unmodifiable AspectList<Aspect> getAspectsForPlayerName(String playerName){
        var specialCase = ASPECTS_FOR_PLAYER_SPECIAL_NAMES.getOrDefault(playerName,UnmodifiableAspectList.EMPTY);
        if (!specialCase.isEmpty()){
            return specialCase;
        }
        return ASPECTS_FOR_PLAYER.computeIfAbsent(playerName,n -> {
            Random rand = new Random(n.hashCode());
            Aspect[] posa = Aspects.ALL_ASPECTS.values()
                    .toArray(new Aspect[0]);
            return UnmodifiableAspectList.of(
                    Aspects.MAN, 4,
                    posa[rand.nextInt(posa.length)], 4,
                    posa[rand.nextInt(posa.length)], 4,
                    posa[rand.nextInt(posa.length)], 4
            );
        });
    }

    //oh i dont like chinese name but i may have to do this in case?
    public static @NotNull String getSafeStringForResourceLocation(@NotNull String input) {
        input = input.toLowerCase(Locale.ROOT);
        if (input.isEmpty()) return "default";

        StringBuilder sb = new StringBuilder();

        for (char c : input.toCharArray()) {
            char lowerC = Character.toLowerCase(c);
            if ((lowerC >= 'a' && lowerC <= 'z') ||
                    (lowerC >= '0' && lowerC <= '9') ||
                    lowerC == '_') {
                sb.append(lowerC);
            }
            else {
                int letterIndex = Math.abs(c) % 26;
                sb.append((char) ('a' + letterIndex));
            }
        }

        return sb.toString();
    }

    public static void init(){
        addBasicAspectsForEntity(EntityType.ZOMBIE,
                UnmodifiableAspectList.of(Aspects.UNDEAD, 2, Aspects.MAN, 1, Aspects.EARTH, 1)
        );
        addBasicAspectsForEntity(
                EntityType.GIANT,
                UnmodifiableAspectList.of(Aspects.UNDEAD, 4, Aspects.MAN, 3,Aspects.EARTH, 3)
        );
        addBasicAspectsForEntity(
                EntityType.SKELETON,
                UnmodifiableAspectList.of(Aspects.UNDEAD, 3, Aspects.MAN, 1,Aspects.EARTH, 1)
        );
        addBasicAspectsForEntity(
                EntityType.WITHER_SKELETON,
                UnmodifiableAspectList.of(Aspects.UNDEAD, 4, Aspects.MAN, 1,Aspects.FIRE, 2)
        );
        addBasicAspectsForEntity(
                EntityType.CREEPER,
                UnmodifiableAspectList.of(Aspects.PLANT, 2, Aspects.FIRE, 2)
        );
//        TODO:[maybe wont finished]powered bonus aspects
//        addBasicAspectsForEntity(
//                UnmodifiableAspectList.of(Aspects.PLANT, 3, Aspects.FIRE, 3,Aspects.ENERGY, 3), new ThaumcraftApi.EntityTagsNBT("powered", (byte) 1)
//        );
        addBasicAspectsForEntity(
                EntityType.HORSE,
                UnmodifiableAspectList.of(Aspects.BEAST, 4, Aspects.EARTH, 1,Aspects.AIR, 1)
        );
        addBasicAspectsForEntity(
                EntityType.PIG,
                UnmodifiableAspectList.of(Aspects.BEAST, 2, Aspects.EARTH, 2)
        );
        addBasicAspectsForEntity(
                EntityType.EXPERIENCE_ORB,
                UnmodifiableAspectList.of(Aspects.MIND, 5)
        );
        addBasicAspectsForEntity(
                EntityType.SHEEP,
                UnmodifiableAspectList.of(Aspects.BEAST, 2, Aspects.EARTH, 2)
        );
        addBasicAspectsForEntity(
                EntityType.COW,
                UnmodifiableAspectList.of(Aspects.BEAST, 3, Aspects.EARTH, 3)
        );
        addBasicAspectsForEntity(
                EntityType.MOOSHROOM,
                UnmodifiableAspectList.of(Aspects.BEAST, 3, Aspects.PLANT, 1,Aspects.EARTH, 2)
        );
        addBasicAspectsForEntity(
                EntityType.SNOW_GOLEM,
                UnmodifiableAspectList.of(Aspects.COLD, 3, Aspects.WATER, 1)
        );
        addBasicAspectsForEntity(
                EntityType.OCELOT,
                UnmodifiableAspectList.of(Aspects.BEAST, 3, Aspects.ENTROPY, 3)
        );
        addBasicAspectsForEntity(
                EntityType.CHICKEN,
                UnmodifiableAspectList.of(Aspects.BEAST, 2, Aspects.FLIGHT, 2,Aspects.AIR, 1)
        );
        addBasicAspectsForEntity(
                EntityType.SQUID,
                UnmodifiableAspectList.of(Aspects.BEAST, 2, Aspects.WATER, 2)
        );
        addBasicAspectsForEntity(
                EntityType.WOLF,
                UnmodifiableAspectList.of(Aspects.BEAST, 3, Aspects.EARTH, 3)
        );
        addBasicAspectsForEntity(
                EntityType.BAT,
                UnmodifiableAspectList.of(Aspects.BEAST, 1, Aspects.FLIGHT, 1,Aspects.AIR, 1)
        );
        addBasicAspectsForEntity(
                EntityType.BOAT,
                UnmodifiableAspectList.of(Aspects.MECHANISM, 2, Aspects.WATER, 2)
        );
        addBasicAspectsForEntity(
                EntityType.CHEST_BOAT,
                UnmodifiableAspectList.of(Aspects.MECHANISM, 2, Aspects.WATER, 2,Aspects.VOID,4)
        );
        addBasicAspectsForEntity(
                EntityType.SPIDER,
                UnmodifiableAspectList.of(Aspects.BEAST, 3, Aspects.ENTROPY, 2)
        );
        addBasicAspectsForEntity(
                EntityType.SLIME,
                UnmodifiableAspectList.of(Aspects.SLIME, 2, Aspects.WATER, 2)
        );
        addBasicAspectsForEntity(
                EntityType.GHAST,
                UnmodifiableAspectList.of(Aspects.UNDEAD, 3, Aspects.FIRE, 2)
        );
        addBasicAspectsForEntity(
                EntityType.ZOMBIFIED_PIGLIN,
                UnmodifiableAspectList.of(Aspects.UNDEAD, 4, Aspects.FIRE, 2)
        );
        addBasicAspectsForEntity(
                EntityType.PIGLIN,
                UnmodifiableAspectList.of(Aspects.FIRE, 2,Aspects.MAN, 3, Aspects.AIR, 2,Aspects.GREED,2)
        );
        addBasicAspectsForEntity(
                EntityType.ENDERMAN,
                UnmodifiableAspectList.of(Aspects.ELDRITCH, 4, Aspects.TRAVEL, 2,Aspects.AIR, 2)
        );
        addBasicAspectsForEntity(
                EntityType.CAVE_SPIDER,
                UnmodifiableAspectList.of(Aspects.BEAST, 2, Aspects.POISON, 2,Aspects.EARTH, 1)
        );
        addBasicAspectsForEntity(
                EntityType.SILVERFISH,
                UnmodifiableAspectList.of(Aspects.BEAST, 1, Aspects.EARTH, 1)
        );
        addBasicAspectsForEntity(
                EntityType.BLAZE,
                UnmodifiableAspectList.of(Aspects.ELDRITCH, 4, Aspects.FIRE, 1)
        );
        addBasicAspectsForEntity(
                EntityType.MAGMA_CUBE,
                UnmodifiableAspectList.of(Aspects.SLIME, 3, Aspects.FIRE, 2)
        );
        addBasicAspectsForEntity(
                EntityType.ENDER_DRAGON,
                UnmodifiableAspectList.of(Aspects.ELDRITCH, 20, Aspects.BEAST, 20,Aspects.ENTROPY, 20)
        );
        addBasicAspectsForEntity(
                EntityType.WITHERBOSS,
                UnmodifiableAspectList.of(Aspects.UNDEAD, 20, Aspects.ENTROPY, 20,Aspects.FIRE, 15)
        );
        addBasicAspectsForEntity(
                EntityType.WITCH,
                UnmodifiableAspectList.of(Aspects.MAN, 3, Aspects.MAGIC, 2,Aspects.FIRE, 1)
        );
        addBasicAspectsForEntity(
                EntityType.VILLAGER,
                UnmodifiableAspectList.of(Aspects.MAN, 3, Aspects.AIR, 2)
        );
        addBasicAspectsForEntity(
                EntityType.IRON_GOLEM,
                UnmodifiableAspectList.of(Aspects.METAL, 4, Aspects.EARTH, 3)
        );
        addBasicAspectsForEntity(
                EntityType.MINECART,
                UnmodifiableAspectList.of(Aspects.MECHANISM, 3, Aspects.AIR, 2)
        );
        addBasicAspectsForEntity(
                EntityType.CHEST_MINECART,
                UnmodifiableAspectList.of(Aspects.MECHANISM, 3, Aspects.AIR, 1,Aspects.VOID, 1)
        );
        addBasicAspectsForEntity(
                EntityType.FURNACE_MINECART,
                UnmodifiableAspectList.of(Aspects.MECHANISM, 3, Aspects.AIR, 1,Aspects.FIRE, 1)
        );
        addBasicAspectsForEntity(
                EntityType.TNT_MINECART,
                UnmodifiableAspectList.of(Aspects.MECHANISM, 3, Aspects.AIR, 1,Aspects.FIRE, 1)
        );
        addBasicAspectsForEntity(
                EntityType.HOPPER_MINECART,
                UnmodifiableAspectList.of(Aspects.MECHANISM, 3, Aspects.AIR, 1,Aspects.EXCHANGE, 1)
        );
        addBasicAspectsForEntity(
                EntityType.SPAWNER_MINECART,
                UnmodifiableAspectList.of(Aspects.MECHANISM, 3, Aspects.AIR, 1,Aspects.MAGIC, 1)
        );
        addBasicAspectsForEntity(
                EntityType.END_CRYSTAL,
                UnmodifiableAspectList.of(Aspects.ELDRITCH, 3, Aspects.MAGIC, 3,Aspects.HEAL, 3)
        );
        addBasicAspectsForEntity(
                EntityType.ITEM_FRAME,
                UnmodifiableAspectList.of(Aspects.SENSES, 3, Aspects.CLOTH, 1)
        );
        addBasicAspectsForEntity(
                EntityType.PAINTING,
                UnmodifiableAspectList.of(Aspects.SENSES, 5, Aspects.CLOTH, 3)
        );
        addBasicAspectsForEntity(
                PRIMAL_ORB(),
                UnmodifiableAspectList.of(Aspects.AIR, 5, Aspects.ENTROPY, 10,Aspects.MAGIC, 10, Aspects.ENERGY, 10)
        );
        addBasicAspectsForEntity(
                FIRE_BAT(),
                UnmodifiableAspectList.of(Aspects.BEAST, 2, Aspects.FLIGHT, 1,Aspects.FIRE, 2)
        );
        addBasicAspectsForEntity(
                PECH_FORAGER(),
                UnmodifiableAspectList.of(Aspects.MAN, 2, Aspects.MAGIC, 2,Aspects.EXCHANGE, 2, Aspects.GREED, 2)
        );
        addBasicAspectsForEntity(
                PECH_STALKER(),
                UnmodifiableAspectList.of(Aspects.MAN, 2, Aspects.MAGIC, 2,Aspects.EXCHANGE, 2, Aspects.WEAPON, 2)
        );
        addBasicAspectsForEntity(
                PECH_MAGE(),
                UnmodifiableAspectList.of(Aspects.MAN, 2, Aspects.MAGIC, 4,Aspects.EXCHANGE, 2)
        );
        addBasicAspectsForEntity(
                THAUMIC_SLIME(),
                UnmodifiableAspectList.of(Aspects.SLIME, 2,Aspects.MAGIC, 1, Aspects.WATER, 1)
        );
        addBasicAspectsForEntity(
                BRAINY_ZOMBIE(),
                UnmodifiableAspectList.of(Aspects.UNDEAD, 3,Aspects.MAN, 1, Aspects.MIND, 1,Aspects.EARTH, 1)
        );
        addBasicAspectsForEntity(
                GIANT_BRAINY_ZOMBIE(),
                UnmodifiableAspectList.of(Aspects.UNDEAD, 4,Aspects.MAN, 2, Aspects.MIND, 1,Aspects.EARTH, 2)
        );
        addBasicAspectsForEntity(
                TAINTACLE(),
                UnmodifiableAspectList.of(Aspects.TAINT, 3, Aspects.WATER, 2)
        );
        addBasicAspectsForEntity(
                SMALL_TAINTACLE(),
                UnmodifiableAspectList.of(Aspects.TAINT, 1,Aspects.WATER, 1)
        );
        addBasicAspectsForEntity(
                TAINTED_SPIDER(),
                UnmodifiableAspectList.of(Aspects.TAINT, 1,Aspects.EARTH, 1)
        );
        addBasicAspectsForEntity(
                TAINT_SPORE(),
                UnmodifiableAspectList.of(Aspects.TAINT, 2,Aspects.AIR, 2)
        );
        addBasicAspectsForEntity(
                TAINT_SPORE_SWARMER(),
                UnmodifiableAspectList.of(Aspects.TAINT, 2,Aspects.AIR, 2)
        );
        addBasicAspectsForEntity(
                TAINTED_SWARM(),
                UnmodifiableAspectList.of(Aspects.TAINT, 3,Aspects.AIR, 3)
        );
        addBasicAspectsForEntity(
                TAINTED_PIG(),
                UnmodifiableAspectList.of(Aspects.TAINT, 2,Aspects.EARTH, 2)
        );
        addBasicAspectsForEntity(
                TAINTED_SHEEP(),
                UnmodifiableAspectList.of(Aspects.TAINT, 2,Aspects.EARTH, 2)
        );
        addBasicAspectsForEntity(
                TAINTED_COW(),
                UnmodifiableAspectList.of(Aspects.TAINT, 3,Aspects.EARTH, 3)
        );
        addBasicAspectsForEntity(
                TAINTED_CHICKEN(),
                UnmodifiableAspectList.of(Aspects.TAINT, 2,Aspects.FLIGHT, 2, Aspects.AIR, 1)
        );
        addBasicAspectsForEntity(
                TAINTED_VILLAGER(),
                UnmodifiableAspectList.of(Aspects.TAINT, 3,Aspects.AIR, 2)
        );
        addBasicAspectsForEntity(
                TAINTED_CREEPER(),
                UnmodifiableAspectList.of(Aspects.TAINT, 2,Aspects.FIRE, 2)
        );
        addBasicAspectsForEntity(
                MIND_SPIDER(),
                UnmodifiableAspectList.of(Aspects.TAINT, 2,Aspects.FIRE, 2)
        );
        addBasicAspectsForEntity(
                ELDRITCH_GUARDIAN(),
                UnmodifiableAspectList.of(Aspects.ELDRITCH, 4,Aspects.DEATH, 2, Aspects.UNDEAD, 4)
        );
        addBasicAspectsForEntity(
                ELDRITCH_ORB(),
                UnmodifiableAspectList.of(Aspects.ELDRITCH, 2,Aspects.DEATH, 2)
        );
        addBasicAspectsForEntity(
                CULTIST_KNIGHT(),
                UnmodifiableAspectList.of(Aspects.ELDRITCH, 1,Aspects.MAN, 2,Aspects.ENTROPY, 1)
        );
        addBasicAspectsForEntity(
                CULTIST_CLERIC(),
                UnmodifiableAspectList.of(Aspects.ELDRITCH, 1,Aspects.MAN, 2,Aspects.ENTROPY, 1)
        );


        //TODO:[maybe wont finished]wisp bonus aspect
        addBasicAspectsForEntity(
                WISP(),
                UnmodifiableAspectList.of(Aspects.MAGIC, 1, Aspects.AIR, 1)
        );
//        addBasicAspectsForEntity(
//                EntityType.THAUMCRAFT.WISP,
//                UnmodifiableAspectList.of(tag, 2, Aspects.MAGIC, 1, Aspects.AIR, 1
//                ), new ThaumcraftApi.EntityTagsNBT("Type", tag.getAspectKey())
//        );

        //TODO:[maybe wont finished]golem entity aspects
//        addBasicAspectsForEntity(
//                WOOD_GOLEM(),
//                UnmodifiableAspectList.of(Aspects.AIR, 2, Aspects.EARTH, 2,Aspects.MAGIC, 2)
//        );
//        addBasicAspectsForEntity(
//                ADVANCED_WOOD_GOLEM(),
//                UnmodifiableAspectList.of(Aspects.AIR, 2, Aspects.EARTH, 2,Aspects.MAGIC, 2)
//        );
    }
}
