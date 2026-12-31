package thaumcraft.api.aspects.aspectlists.unmodifiable;

import com.mojang.serialization.Codec;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.objects.Object2IntLinkedOpenHashMap;
import it.unimi.dsi.fastutil.objects.Object2IntMap;
import net.minecraft.network.chat.Component;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Unmodifiable;
import org.jetbrains.annotations.UnmodifiableView;
import oshi.annotation.concurrent.NotThreadSafe;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.Aspects;
import thaumcraft.api.aspects.CompoundAspect;
import thaumcraft.api.aspects.PrimalAspect;
import thaumcraft.api.aspects.aspectlists.AspectList;
import thaumcraft.api.aspects.aspectlists.AspectListUnmodifiableDefault;
import thaumcraft.api.aspects.aspectlists.CentiVisList;
import thaumcraft.api.aspects.aspectlists.baseimpl.centivis.LinkedHashCentiVisList;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@UnmodifiableView
public class UnmodifiableCentiVisList<Asp extends Aspect> extends UnmodifiableAspectList<Asp> implements CentiVisList<Asp> {
    Codec<UnmodifiableCentiVisList<Aspect>> CODEC =
            Codec.unboundedMap(Aspects.CODEC, Codec.INT).xmap(
                    aspectIntegerMap -> {
                        LinkedHashCentiVisList<Aspect> list = new LinkedHashCentiVisList<>();
                        aspectIntegerMap.forEach(list::addAll);

                        return of(list);
                    },
                    list -> {
                        Object2IntMap<Aspect> map = new Object2IntLinkedOpenHashMap<>();
                        for (var pair : list) {
                            map.put(pair.left(), pair.rightInt());
                        }
                        return map;
                    }
            );
    public static final UnmodifiableCentiVisList<Aspect> EMPTY =
            new UnmodifiableCentiVisList<>(new Object2IntLinkedOpenHashMap<>()) {
                @Override
                public boolean isEmpty() {
                    return true;
                }
            };

    public static <Asp extends Aspect> UnmodifiableCentiVisList<Asp> empty() {
        return (UnmodifiableCentiVisList<Asp>) EMPTY;
    }

    public static final UnmodifiableCentiVisList<PrimalAspect> EMPTY_PRIMAL =
            new UnmodifiableCentiVisList<>(new Object2IntLinkedOpenHashMap<>()) {
                @Override
                public boolean isEmpty() {
                    return true;
                }
            };
    public static final UnmodifiableCentiVisList<CompoundAspect> EMPTY_COMPOUND =
            new UnmodifiableCentiVisList<>(new Object2IntLinkedOpenHashMap<>()) {
                @Override
                public boolean isEmpty() {
                    return true;
                }
            };

    protected UnmodifiableCentiVisList(@NotNull CentiVisList<Asp> viewingList) {
        super(viewingList);
    }

    protected UnmodifiableCentiVisList(@NotNull AspectList<Asp> viewingList) {
        super(viewingList);
    }

    protected UnmodifiableCentiVisList(@NotNull Object2IntLinkedOpenHashMap<Asp> aspects) {
        super(aspects);
    }

    private static final Map<Aspect, UnmodifiableCentiVisList<Aspect>> aspectMapOfSingleAspect =
            new HashMap<>();

    //reducing CME in case someone wants multi-threading
    static {
        Aspects.ALL_ASPECTS.forEach((aspectKey, aspect) -> {
            var map = new Object2IntLinkedOpenHashMap<Aspect>();
            map.put(aspect, 1);
            var listToPut = new UnmodifiableCentiVisList<>(map);
            aspectMapOfSingleAspect.put(aspect, listToPut);
        });
    }

    @NotThreadSafe
//at least for writing unless you've already created those instances in someway like during loading?
    @SuppressWarnings("unchecked")
    public static <Asp extends Aspect> UnmodifiableCentiVisList<Asp> ofSingle(Asp aspect) {
        return (UnmodifiableCentiVisList<Asp>) aspectMapOfSingleAspect.computeIfAbsent(
                aspect, asp -> {
                    var map = new Object2IntLinkedOpenHashMap<Aspect>();
                    map.put(asp, 1);
                    return new UnmodifiableCentiVisList<>(map);
                }
        );
    }

    private static final Map<Aspect, Int2ObjectMap<UnmodifiableCentiVisList<Aspect>>>
            aspectMapOfSingleAspectMultiValue = new ConcurrentHashMap<>();

    @SuppressWarnings("unchecked")
    public static <Asp extends Aspect> UnmodifiableCentiVisList<Asp> of() {
        return (UnmodifiableCentiVisList<Asp>) UnmodifiableCentiVisList.EMPTY;
    }

    @SafeVarargs
    public static <Asp extends Aspect> UnmodifiableCentiVisList<Asp> of(Asp... aspects) {
        if (aspects.length == 1) {
            return ofSingle(aspects[0]);
        }
        CentiVisList<Asp> out = new LinkedHashCentiVisList<>();
        for (var aspect : aspects) {
            if (aspect != null) {
                out.addAll(aspect, 1);
            }
        }
        return new UnmodifiableCentiVisList<>(out);
    }

    public static <Asp extends Aspect> UnmodifiableCentiVisList<Asp> of(@NotNull CentiVisList<Asp> aspects) {
        if (aspects instanceof UnmodifiableCentiVisList<Asp> UnmodifiableCentiVisList) {
            return UnmodifiableCentiVisList;
        }
        if (aspects.isEmpty()) {
            return of();
        }
        return new UnmodifiableCentiVisList<>(aspects);
    }

    public static <Asp extends Aspect> UnmodifiableCentiVisList<Asp> ofShouldMultiplied(@NotNull AspectList<Asp> aspects){

        if (aspects instanceof UnmodifiableCentiVisList<Asp> UnmodifiableCentiVisList) {
            return UnmodifiableCentiVisList;
        }
        if (aspects.isEmpty()) {
            return of();
        }
        var map = new Object2IntLinkedOpenHashMap<Asp>();
        for (var asp : aspects) {
            map.put(asp.left(),asp.rightInt()*100);
        }
        return new UnmodifiableCentiVisList<>(map);
    }
    public static <Asp extends Aspect> UnmodifiableCentiVisList<Asp> ofDirectly(@NotNull AspectList<Asp> aspects) {
        if (aspects instanceof UnmodifiableCentiVisList<Asp> UnmodifiableCentiVisList) {
            return UnmodifiableCentiVisList;
        }
        if (aspects.isEmpty()) {
            return of();
        }
        return new UnmodifiableCentiVisList<>(aspects);
    }

    @NotThreadSafe//unless you've already created those instances via this.
    @SuppressWarnings("unchecked")
    public static <Asp extends Aspect> UnmodifiableCentiVisList<Asp> of(Asp aspect, int value) {
        return (UnmodifiableCentiVisList<Asp>) aspect.getAsCentiVisListWithAmount(value);
    }

    @Override
    public String toString() {
        return "UnmodifiableCentiVisList{ " + internalList.toString() + " }";
    }


    //you should cache it yourself now.
    public static <Asp extends Aspect> UnmodifiableCentiVisList<Asp> of(
            Asp aspect,
            int value,
            Asp aspect2,
            int value2
    ) {

        var map = new Object2IntLinkedOpenHashMap<Asp>();
        map.put(aspect, value);
        map.put(aspect2, value2);
        return new UnmodifiableCentiVisList<>(map);
    }

    public static <Asp extends Aspect> UnmodifiableCentiVisList<Asp> of(
            Asp aspect,
            int value,
            Asp aspect2,
            int value2,
            Asp aspect3,
            int value3
    ) {

        var map = new Object2IntLinkedOpenHashMap<Asp>();
        map.put(aspect, value);
        map.put(aspect2, value2);
        map.put(aspect3, value3);
        return new UnmodifiableCentiVisList<>(map);
    }

    public static <Asp extends Aspect> UnmodifiableCentiVisList<Asp> of(
            Asp aspect, int value,
            Asp aspect2, int value2,
            Asp aspect3, int value3,
            Asp aspect4, int value4
    ) {
        var map = new Object2IntLinkedOpenHashMap<Asp>();
        map.put(aspect, value);
        map.put(aspect2, value2);
        map.put(aspect3, value3);
        map.put(aspect4, value4);
        return new UnmodifiableCentiVisList<>(map);
    }

    public static <Asp extends Aspect> UnmodifiableCentiVisList<Asp> of(
            Asp aspect, int value,
            Asp aspect2, int value2,
            Asp aspect3, int value3,
            Asp aspect4, int value4,
            Asp aspect5, int value5
    ) {
        var map = new Object2IntLinkedOpenHashMap<Asp>();
        map.put(aspect, value);
        map.put(aspect2, value2);
        map.put(aspect3, value3);
        map.put(aspect4, value4);
        map.put(aspect5, value5);
        return new UnmodifiableCentiVisList<>(map);
    }

    public static <Asp extends Aspect> UnmodifiableCentiVisList<Asp> of(
            Asp aspect, int value,
            Asp aspect2, int value2,
            Asp aspect3, int value3,
            Asp aspect4, int value4,
            Asp aspect5, int value5,
            Asp aspect6, int value6
    ) {
        var map = new Object2IntLinkedOpenHashMap<Asp>();
        map.put(aspect, value);
        map.put(aspect2, value2);
        map.put(aspect3, value3);
        map.put(aspect4, value4);
        map.put(aspect5, value5);
        map.put(aspect6, value6);
        return new UnmodifiableCentiVisList<>(map);
    }

    public static <Asp extends Aspect> UnmodifiableCentiVisList<Asp> of(
            Asp aspect, int value,
            Asp aspect2, int value2,
            Asp aspect3, int value3,
            Asp aspect4, int value4,
            Asp aspect5, int value5,
            Asp aspect6, int value6,
            Asp aspect7, int value7
    ) {
        var map = new Object2IntLinkedOpenHashMap<Asp>();
        map.put(aspect, value);
        map.put(aspect2, value2);
        map.put(aspect3, value3);
        map.put(aspect4, value4);
        map.put(aspect5, value5);
        map.put(aspect6, value6);
        map.put(aspect7, value7);
        return new UnmodifiableCentiVisList<>(map);
    }

    public static <Asp extends Aspect> UnmodifiableCentiVisList<Asp> of(Object2IntLinkedOpenHashMap<Asp> aspects) {
        return new UnmodifiableCentiVisList<>(aspects);
    }
//    public static <Asp extends Aspect> UnmodifiableCentiVisList<Asp> viewOf(CentiVisList<Asp> aspects) {
//        return new UnmodifiableCentiVisList<>(aspects.aspects);
//    }

    @Override
    public CentiVisList<Asp> copy() {
        return UnmodifiableCentiVisList.ofDirectly(internalList.copy());
    }


    public UnmodifiableCentiVisList<Asp> addAllAsNew(CentiVisList<Asp> aspects) {
        return new UnmodifiableCentiVisList<>(combineIntoMap(aspects, this));
    }

    @Override
    public UnmodifiableCentiVisList<Asp> multiplyAsNew(int multiplier) {
        if (multiplier == 0 || this.isEmpty()) {
            return UnmodifiableCentiVisList.empty();
        }
        Object2IntLinkedOpenHashMap<Asp> resultMap = new Object2IntLinkedOpenHashMap<>(this.size());
        for (var pair : this) {
            var aspect = pair.left();
            var amount = pair.rightInt();
            resultMap.put(aspect, amount * multiplier);
        }
        return new UnmodifiableCentiVisList<>(resultMap);
    }

    @Override
    public UnmodifiableCentiVisList<Asp> divideAndCeilAsNew(int divisor) {
        if (divisor == 0) {
            throw new IllegalArgumentException("divided by zero!");
        }
        Object2IntLinkedOpenHashMap<Asp> resultMap = new Object2IntLinkedOpenHashMap<>(this.size());
        for (var pair : this) {
            var aspect = pair.left();
            var amount = pair.rightInt();
            resultMap.put(aspect, (amount + divisor - 1) / divisor);
        }
        return new UnmodifiableCentiVisList<>(resultMap);
    }

    public static <A extends Aspect> UnmodifiableCentiVisList<A> combine(
            CentiVisList<A> aspectsA,
            CentiVisList<A> aspectsB
    ) {
        if (aspectsA == null) {
            return new UnmodifiableCentiVisList<>(aspectsB);
        }
        if (aspectsB == null) {
            return new UnmodifiableCentiVisList<>(aspectsA);
        }
        Object2IntLinkedOpenHashMap<A> resultMap = combineIntoMap(aspectsA, aspectsB);

        return new UnmodifiableCentiVisList<>(resultMap);
    }

    private static <A extends Aspect> @NotNull Object2IntLinkedOpenHashMap<A> combineIntoMap(
            CentiVisList<A> aspectsA,
            CentiVisList<A> aspectsB
    ) {
        Object2IntLinkedOpenHashMap<A> resultMap =
                new Object2IntLinkedOpenHashMap<>(aspectsA.size() + aspectsB.size());
        for (var pair : aspectsA) {
            var aspect = pair.left();
            var amount = pair.rightInt();
            resultMap.mergeInt(aspect, amount, Integer::sum);
        }
        for (var pair : aspectsB) {
            var aspect = pair.left();
            var amount = pair.rightInt();
            resultMap.mergeInt(aspect, amount, Integer::sum);
        }
        return resultMap;
    }

    @ApiStatus.Internal
    public static <Asp extends Aspect> UnmodifiableCentiVisList<Asp> forInstance(Asp instance) {
        return forInstance(instance, 1);
    }

    @ApiStatus.Internal
    public static <Asp extends Aspect> UnmodifiableCentiVisList<Asp> forInstance(
            Asp instance,
            int amount
    ) {
        Object2IntLinkedOpenHashMap<Asp> map = new Object2IntLinkedOpenHashMap<>();
        map.put(instance, amount);
        return new UnmodifiableCentiVisList<>(map);
    }

    private Component aspectCacheToDisplay = null;

    @Override
    public Component getAspectsToDisplay() {
        if (aspectCacheToDisplay == null) {
            aspectCacheToDisplay = CentiVisList.super.getAspectsToDisplay();
        }
        return aspectCacheToDisplay;
    }
}
