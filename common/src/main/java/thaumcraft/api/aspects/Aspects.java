package thaumcraft.api.aspects;

import com.linearity.colorannotation.annotation.RGBColor;
import com.linearity.opentc4.OpenTC4;
import com.mojang.serialization.Codec;
import dev.architectury.registry.registries.RegistrySupplier;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectMaps;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.objects.Object2IntMap;
import it.unimi.dsi.fastutil.objects.Object2IntMaps;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.UnmodifiableView;
import thaumcraft.common.items.ThaumcraftItemsRegistry;
import thaumcraft.common.items.displayhelper.AspectItem;
import thaumcraft.common.lib.resourcelocations.AspectResourceLocation;

import java.util.*;

public class Aspects {
    public static final LinkedHashMap<AspectResourceLocation, Aspect> ALL_ASPECTS = new LinkedHashMap<>();
    static final Object2IntMap<AspectResourceLocation> ASPECT_WRITE_PALETTE = new Object2IntOpenHashMap<>();
    public static final Object2IntMap<AspectResourceLocation> ASPECT_WRITE_PALETTE_VIEW = Object2IntMaps.unmodifiable(ASPECT_WRITE_PALETTE);
    static final Int2ObjectMap<AspectResourceLocation> ASPECT_READ_PALETTE = new Int2ObjectOpenHashMap<>();
    public static final Int2ObjectMap<AspectResourceLocation> ASPECT_READ_PALETTE_VIEW = Int2ObjectMaps.unmodifiable(ASPECT_READ_PALETTE);
    public static final LinkedHashMap<AspectResourceLocation, PrimalAspect> PRIMAL_ASPECTS = new LinkedHashMap<>();
    public static final List<PrimalAspect> PRIMAL_ASPECT_LIST = new ArrayList<>(6);
    public static final LinkedHashMap<AspectResourceLocation, CompoundAspect> COMPOUND_ASPECTS = new LinkedHashMap<>();

    //PRIMAL
    public static final PrimalAspect AIR = new PrimalAspect(AspectResourceLocation.of(OpenTC4.MOD_ID, "aer"), 0xffff7e, "e", 1);
    public static final PrimalAspect EARTH = new PrimalAspect(AspectResourceLocation.of(OpenTC4.MOD_ID, "terra"), 0x56c000, "2", 1);
    public static final PrimalAspect FIRE = new PrimalAspect(AspectResourceLocation.of(OpenTC4.MOD_ID, "ignis"), 0xff5a01, "c", 1);
    public static final PrimalAspect WATER = new PrimalAspect(AspectResourceLocation.of(OpenTC4.MOD_ID, "aqua"), 0x3cd4fc, "3", 1);
    public static final PrimalAspect ORDER = new PrimalAspect(AspectResourceLocation.of(OpenTC4.MOD_ID, "ordo"), 0xd5d4ec, "7", 1);
    public static final PrimalAspect ENTROPY = new PrimalAspect(AspectResourceLocation.of(OpenTC4.MOD_ID, "perditio"), 0x404040, "8", 771);

    //SECONDARY  	
    public static final CompoundAspect VOID = new CompoundAspect(AspectResourceLocation.of(OpenTC4.MOD_ID, "vacuos"), 0x888888, CompoundAspectComponent.of(AIR, ENTROPY), 771);
    public static final CompoundAspect LIGHT = new CompoundAspect(AspectResourceLocation.of(OpenTC4.MOD_ID, "lux"), 0xfff663, CompoundAspectComponent.of(AIR, FIRE));
    public static final CompoundAspect WEATHER = new CompoundAspect(AspectResourceLocation.of(OpenTC4.MOD_ID, "tempestas"), 0xFFFFFF, CompoundAspectComponent.of(AIR, WATER));
    public static final CompoundAspect MOTION = new CompoundAspect(AspectResourceLocation.of(OpenTC4.MOD_ID, "motus"), 0xcdccf4, CompoundAspectComponent.of(AIR, ORDER));
    public static final CompoundAspect COLD = new CompoundAspect(AspectResourceLocation.of(OpenTC4.MOD_ID, "gelum"), 0xe1ffff, CompoundAspectComponent.of(FIRE, ENTROPY));
    public static final CompoundAspect CRYSTAL = new CompoundAspect(AspectResourceLocation.of(OpenTC4.MOD_ID, "vitreus"), 0x80ffff, CompoundAspectComponent.of(EARTH, ORDER));
    public static final CompoundAspect LIFE = new CompoundAspect(AspectResourceLocation.of(OpenTC4.MOD_ID, "victus"), 0xde0005, CompoundAspectComponent.of(WATER, EARTH));
    public static final CompoundAspect POISON = new CompoundAspect(AspectResourceLocation.of(OpenTC4.MOD_ID, "venenum"), 0x89f000, CompoundAspectComponent.of(WATER, ENTROPY));
    public static final CompoundAspect ENERGY = new CompoundAspect(AspectResourceLocation.of(OpenTC4.MOD_ID, "potentia"), 0xc0ffff, CompoundAspectComponent.of(ORDER, FIRE));
    public static final CompoundAspect EXCHANGE = new CompoundAspect(AspectResourceLocation.of(OpenTC4.MOD_ID, "permutatio"), 0x578357, CompoundAspectComponent.of(ENTROPY, ORDER));
//		public static final CompoundAspect ?? = new CompoundAspect("??",0xcdccf4, CompoundAspectComponent.of(AIR, EARTH));
//		public static final CompoundAspect ?? = new CompoundAspect("??",0xcdccf4, CompoundAspectComponent.of(FIRE, EARTH));
//		public static final CompoundAspect ?? = new CompoundAspect("??",0xcdccf4, CompoundAspectComponent.of(FIRE, WATER));
//		public static final CompoundAspect ?? = new CompoundAspect("??",0xcdccf4, CompoundAspectComponent.of(ORDER, WATER));
//		public static final CompoundAspect ?? = new CompoundAspect("??",0xcdccf4, CompoundAspectComponent.of(EARTH, ENTROPY));

    //TERTIARY  			
    public static final CompoundAspect METAL = new CompoundAspect(AspectResourceLocation.of(OpenTC4.MOD_ID, "metallum"), 0xb5b5cd, CompoundAspectComponent.of(EARTH, CRYSTAL));
    public static final CompoundAspect DEATH = new CompoundAspect(AspectResourceLocation.of(OpenTC4.MOD_ID, "mortuus"), 0x887788, CompoundAspectComponent.of(LIFE, ENTROPY));
    public static final CompoundAspect FLIGHT = new CompoundAspect(AspectResourceLocation.of(OpenTC4.MOD_ID, "volatus"), 0xe7e7d7, CompoundAspectComponent.of(AIR, MOTION));
    public static final CompoundAspect DARKNESS = new CompoundAspect(AspectResourceLocation.of(OpenTC4.MOD_ID, "tenebrae"), 0x222222, CompoundAspectComponent.of(VOID, LIGHT));
    public static final CompoundAspect SOUL = new CompoundAspect(AspectResourceLocation.of(OpenTC4.MOD_ID, "spiritus"), 0xebebfb, CompoundAspectComponent.of(LIFE, DEATH));
    public static final CompoundAspect HEAL = new CompoundAspect(AspectResourceLocation.of(OpenTC4.MOD_ID, "sano"), 0xff2f34, CompoundAspectComponent.of(LIFE, ORDER));
    public static final CompoundAspect TRAVEL = new CompoundAspect(AspectResourceLocation.of(OpenTC4.MOD_ID, "iter"), 0xe0585b, CompoundAspectComponent.of(MOTION, EARTH));
    public static final CompoundAspect ELDRITCH = new CompoundAspect(AspectResourceLocation.of(OpenTC4.MOD_ID, "alienis"), 0x805080, CompoundAspectComponent.of(VOID, DARKNESS));
    public static final CompoundAspect MAGIC = new CompoundAspect(AspectResourceLocation.of(OpenTC4.MOD_ID, "praecantatio"), 0x9700c0, CompoundAspectComponent.of(VOID, ENERGY));
    public static final CompoundAspect AURA = new CompoundAspect(AspectResourceLocation.of(OpenTC4.MOD_ID, "auram"), 0xffc0ff, CompoundAspectComponent.of(MAGIC, AIR));
    public static final CompoundAspect TAINT = new CompoundAspect(AspectResourceLocation.of(OpenTC4.MOD_ID, "vitium"), 0x800080, CompoundAspectComponent.of(MAGIC, ENTROPY));
    public static final CompoundAspect SLIME = new CompoundAspect(AspectResourceLocation.of(OpenTC4.MOD_ID, "limus"), 0x01f800, CompoundAspectComponent.of(LIFE, WATER));
    public static final CompoundAspect PLANT = new CompoundAspect(AspectResourceLocation.of(OpenTC4.MOD_ID, "herba"), 0x01ac00, CompoundAspectComponent.of(LIFE, EARTH));
    public static final CompoundAspect TREE = new CompoundAspect(AspectResourceLocation.of(OpenTC4.MOD_ID, "arbor"), 0x876531, CompoundAspectComponent.of(AIR, PLANT));
    public static final CompoundAspect BEAST = new CompoundAspect(AspectResourceLocation.of(OpenTC4.MOD_ID, "bestia"), 0x9f6409, CompoundAspectComponent.of(MOTION, LIFE));
    public static final CompoundAspect FLESH = new CompoundAspect(AspectResourceLocation.of(OpenTC4.MOD_ID, "corpus"), 0xee478d, CompoundAspectComponent.of(DEATH, BEAST));
    public static final CompoundAspect UNDEAD = new CompoundAspect(AspectResourceLocation.of(OpenTC4.MOD_ID, "exanimis"), 0x3a4000, CompoundAspectComponent.of(MOTION, DEATH));
    public static final CompoundAspect MIND = new CompoundAspect(AspectResourceLocation.of(OpenTC4.MOD_ID, "cognitio"), 0xffc2b3, CompoundAspectComponent.of(FIRE, SOUL));
    public static final CompoundAspect SENSES = new CompoundAspect(AspectResourceLocation.of(OpenTC4.MOD_ID, "sensus"), 0x0fd9ff, CompoundAspectComponent.of(AIR, SOUL));
    public static final CompoundAspect MAN = new CompoundAspect(AspectResourceLocation.of(OpenTC4.MOD_ID, "humanus"), 0xffd7c0, CompoundAspectComponent.of(BEAST, MIND));
    public static final CompoundAspect CROP = new CompoundAspect(AspectResourceLocation.of(OpenTC4.MOD_ID, "messis"), 0xe1b371, CompoundAspectComponent.of(PLANT, MAN));
    public static final CompoundAspect MINE = new CompoundAspect(AspectResourceLocation.of(OpenTC4.MOD_ID, "perfodio"), 0xdcd2d8, CompoundAspectComponent.of(MAN, EARTH));
    public static final CompoundAspect TOOL = new CompoundAspect(AspectResourceLocation.of(OpenTC4.MOD_ID, "instrumentum"), 0x4040ee, CompoundAspectComponent.of(MAN, ORDER));
    public static final CompoundAspect HARVEST = new CompoundAspect(AspectResourceLocation.of(OpenTC4.MOD_ID, "meto"), 0xeead82, CompoundAspectComponent.of(CROP, TOOL));
    public static final CompoundAspect WEAPON = new CompoundAspect(AspectResourceLocation.of(OpenTC4.MOD_ID, "telum"), 0xc05050, CompoundAspectComponent.of(TOOL, FIRE));
    public static final CompoundAspect ARMOR = new CompoundAspect(AspectResourceLocation.of(OpenTC4.MOD_ID, "tutamen"), 0x00c0c0, CompoundAspectComponent.of(TOOL, EARTH));
    public static final CompoundAspect HUNGER = new CompoundAspect(AspectResourceLocation.of(OpenTC4.MOD_ID, "fames"), 0x9a0305, CompoundAspectComponent.of(LIFE, VOID));
    public static final CompoundAspect GREED = new CompoundAspect(AspectResourceLocation.of(OpenTC4.MOD_ID, "lucrum"), 0xe6be44, CompoundAspectComponent.of(MAN, HUNGER));
    public static final CompoundAspect CRAFT = new CompoundAspect(AspectResourceLocation.of(OpenTC4.MOD_ID, "fabrico"), 0x809d80, CompoundAspectComponent.of(MAN, TOOL));
    public static final CompoundAspect CLOTH = new CompoundAspect(AspectResourceLocation.of(OpenTC4.MOD_ID, "pannus"), 0xeaeac2, CompoundAspectComponent.of(TOOL, BEAST));
    public static final CompoundAspect MECHANISM = new CompoundAspect(AspectResourceLocation.of(OpenTC4.MOD_ID, "machina"), 0x8080a0, CompoundAspectComponent.of(MOTION, TOOL));
    public static final CompoundAspect TRAP = new CompoundAspect(AspectResourceLocation.of(OpenTC4.MOD_ID, "vinculum"), 0x9a8080, CompoundAspectComponent.of(MOTION, ENTROPY));
    public static final Aspect EMPTY = Aspect.EMPTY;
    public static final CompoundAspect EMPTY_COMPOUND = CompoundAspect.EMPTY;
    public static final PrimalAspect EMPTY_PRIMAL = PrimalAspect.EMPTY;

    public static final Map<ResourceLocation, AspectItem> ASPECT_RESOURCE_LOCATION_TO_ITEM_MAP = new HashMap<>();
    public static final Map<ResourceLocation, RegistrySupplier<AspectItem>> ASPECT_RESOURCE_LOCATION_TO_ITEM_SUPPLIER_MAP = new HashMap<>();

    public static void init() {
        //you can surly call it many times.
        for (var aspectResAndInstanceLoc : ALL_ASPECTS.entrySet()) {
            var aspectResLoc = aspectResAndInstanceLoc.getKey();
            if (!aspectResLoc.getNamespace().equals(OpenTC4.MOD_ID)) {
                continue;
            }
            var aspectInstance = aspectResAndInstanceLoc.getValue();
            ASPECT_RESOURCE_LOCATION_TO_ITEM_MAP.computeIfAbsent(aspectResLoc,
                    aspResLocation -> {
                        var supplier = ASPECT_RESOURCE_LOCATION_TO_ITEM_SUPPLIER_MAP.computeIfAbsent(
                                aspResLocation, aspResLocationToCompute -> ThaumcraftItemsRegistry.ITEMS.register(
                                        aspResLocationToCompute, () -> new AspectItem(aspectInstance)
                                )
                        );
                        return supplier.get();
                    }
            );
        }
    }

    /// ////////////////////////////
    @SuppressWarnings("unchecked cast") //a bit wild but i need this(maybe).
    @UnmodifiableView
    public static Collection<Aspect> getPrimalAspectsCasted() {
        return (Collection<Aspect>) (Collection<?>) getPrimalAspects();
    }

    @SuppressWarnings("unchecked cast")
    @UnmodifiableView
    public static Collection<Aspect> getCompoundAspectsCasted() {
        return (Collection<Aspect>) (Collection<?>) getCompoundAspects();
    }

    @UnmodifiableView
    public static Collection<PrimalAspect> getPrimalAspects() {
        return PRIMAL_ASPECTS.values();
    }

    @UnmodifiableView
    public static Collection<CompoundAspect> getCompoundAspects() {
        return COMPOUND_ASPECTS.values();
    }


    public static final Codec<Aspect> CODEC = AspectResourceLocation.CODEC.xmap(
            ALL_ASPECTS::get,
            Aspect::getAspectKey
    );
    private static final Aspect[] EMPTY_ARRAY = new Aspect[0];
    public static final Codec<Set<Aspect>> ASPECT_SET_CODEC = CODEC.listOf()
            .xmap(a -> Set.of(a.toArray(EMPTY_ARRAY)), List::copyOf);
}
