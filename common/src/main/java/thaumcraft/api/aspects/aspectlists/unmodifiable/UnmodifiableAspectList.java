package thaumcraft.api.aspects.aspectlists.unmodifiable;

import com.linearity.opentc4.utils.functionalinterface.ObjInt2BooleanFunction;
import com.mojang.serialization.Codec;
import it.unimi.dsi.fastutil.objects.Object2IntLinkedOpenHashMap;
import it.unimi.dsi.fastutil.objects.ObjectIntBiConsumer;
import it.unimi.dsi.fastutil.objects.ObjectIntPair;
import net.minecraft.network.chat.Component;
import net.minecraft.util.RandomSource;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.UnmodifiableView;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.Aspects;
import thaumcraft.api.aspects.CompoundAspect;
import thaumcraft.api.aspects.PrimalAspect;
import thaumcraft.api.aspects.aspectlists.AspectList;
import thaumcraft.api.aspects.aspectlists.AspectListUnmodifiableDefault;
import thaumcraft.api.aspects.aspectlists.baseimpl.LinkedHashAspectList;
import thaumcraft.codechicken.lib.util.Copyable;

import java.util.Iterator;
import java.util.List;
import java.util.Set;

//usually it's not considered as a view so it shouldn't been changed
public class UnmodifiableAspectList<A extends Aspect> implements AspectListUnmodifiableDefault<A>, Copyable<AspectList<A>> {
    public static final boolean SAFETY_CHECK = true;
    public static final UnmodifiableAspectList<Aspect> EMPTY =
            new UnmodifiableAspectList<>(new LinkedHashAspectList<>()) {
                @Override
                public boolean isEmpty() {
                    return true;
                }
            };

    public static <Asp extends Aspect> UnmodifiableAspectList<Asp> empty() {
        return (UnmodifiableAspectList<Asp>) EMPTY;
    }

    public static final UnmodifiableAspectList<PrimalAspect> EMPTY_PRIMAL =
            new UnmodifiableAspectList<>(new LinkedHashAspectList<>()) {
                @Override
                public boolean isEmpty() {
                    return true;
                }
            };
    public static final UnmodifiableAspectList<CompoundAspect> EMPTY_COMPOUND =
            new UnmodifiableAspectList<>(new LinkedHashAspectList<>()) {
                @Override
                public boolean isEmpty() {
                    return true;
                }
            };

    protected final AspectList<A> internalList;

    private final int hash;

    protected UnmodifiableAspectList(@NotNull AspectList<A> viewingList) {
        this.internalList = viewingList.copy();
        //init hash
        {
            int hashTemp = 0;

            for (var pair : internalList) {
                var asp = pair.left();
                var amt = pair.rightInt();
                hashTemp = (hashTemp * 31) + (asp.hashCode() + amt);
            }
            this.hash = hashTemp;
        }
    }

    protected UnmodifiableAspectList(@NotNull Object2IntLinkedOpenHashMap<A> aspects) {
        aspects.forEach((aspect, amount) -> AspectList.checkAspectNullOrEmpty(aspect));
        this.internalList = new LinkedHashAspectList<>(aspects).copy();
        //init hash
        {
            int hashTemp = 0;
            for (var pair : internalList) {
                var asp = pair.left();
                var amt = pair.rightInt();
                hashTemp = (hashTemp * 31) + asp.hashCode() + amt;
            }
            this.hash = hashTemp;
        }
    }

    public UnmodifiableAspectList<A> addAllAsNew(AspectList<A> aspects) {
        if (this.isEmpty() && aspects instanceof UnmodifiableAspectList<A> unmodifiable) {
            return unmodifiable;
        }
        if (aspects.isEmpty()) {
            return this;
        }
        Object2IntLinkedOpenHashMap<A> resultMap = addWithThisIntoOneMap(aspects);
        return new UnmodifiableAspectList<>(resultMap);
    }

    private @NotNull Object2IntLinkedOpenHashMap<A> addWithThisIntoOneMap(AspectList<A> aspects) {
        if (SAFETY_CHECK){
            for (var pair:aspects){
                AspectList.checkAspectNullOrEmpty(pair.left());
            }
        }
        return combineIntoMap(aspects,this);
    }

    public UnmodifiableAspectList<A> addAllAsNewKeepPositive(AspectList<A> aspects) {
        if (this.isEmpty() && aspects instanceof UnmodifiableAspectList<A> unmodifiable) {
            return unmodifiable;
        }
        if (aspects.isEmpty()) {
            return this;
        }
        Object2IntLinkedOpenHashMap<A> resultMap = addWithThisIntoOneMap(aspects);
        resultMap.object2IntEntrySet().removeIf(entry -> entry.getIntValue() <= 0);
        return new UnmodifiableAspectList<>(resultMap);
    }

    public UnmodifiableAspectList<A> multiplyAsNew(int multiplier) {
        if (multiplier == 0 || this.isEmpty()) {
            return UnmodifiableAspectList.empty();
        }
        Object2IntLinkedOpenHashMap<A> resultMap = new Object2IntLinkedOpenHashMap<>(this.size());
        for (var pair:this){
            var aspect = pair.left();
            var amount = pair.rightInt();
            resultMap.put(aspect, amount * multiplier);
        }
        return new UnmodifiableAspectList<>(resultMap);
    }

    public UnmodifiableAspectList<A> divideAndCeilAsNew(int divisor) {
        if (divisor == 0) {
            throw new IllegalArgumentException("divided by zero!");
        }
        Object2IntLinkedOpenHashMap<A> resultMap = new Object2IntLinkedOpenHashMap<>(this.size());
        for (var pair:this){
            var aspect = pair.left();
            var amount = pair.rightInt();
            resultMap.put(aspect, (amount + divisor - 1) / divisor);
        }
        return new UnmodifiableAspectList<>(resultMap);
    }

    public static <A extends Aspect> UnmodifiableAspectList<A> combine(
            AspectList<A> aspectsA,
            AspectList<A> aspectsB
    ) {
        if (aspectsA == null) {
            return new UnmodifiableAspectList<>(aspectsB);
        }
        if (aspectsB == null) {
            return new UnmodifiableAspectList<>(aspectsA);
        }

        return new UnmodifiableAspectList<>(combineIntoMap(aspectsA, aspectsB));
    }

    private static <A extends Aspect> @NotNull Object2IntLinkedOpenHashMap<A> combineIntoMap(
            AspectList<A> aspectsA,
            AspectList<A> aspectsB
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


    @Override
    public int hashCode() {
        return hash;
    }


    @Override
    public int getOrDefault(Aspect aspect, int defaultValue) {
        return internalList.getOrDefault(aspect, defaultValue);
    }

    @Override
    public AspectList<A> copy() {
        return internalList.copy();
    }

    @Override
    public @UnmodifiableView Set<A> keySet() {
        return internalList.keySet();
    }

    @Override
    public int size() {
        return internalList.size();
    }

    @Override
    public int visSize() {
        return internalList.visSize();
    }

    @Override
    public AspectList<PrimalAspect> getPrimalAspects() {
        return internalList.getPrimalAspects();
    }

    @Override
    public List<A> getAspectsSorted() {
        return internalList.getAspectsSorted();
    }

    @Override
    public List<A> getAspectsSortedAmount() {
        return internalList.getAspectsSortedAmount();
    }

    @Override
    public int get(Aspect key) {
        return internalList.get(key);
    }

    @Override
    public void forEach(ObjectIntBiConsumer<A> action) {
        internalList.forEach(action);
    }

    @Override
    public boolean forEachWithBreak(ObjInt2BooleanFunction<A> action) {
        return internalList.forEachWithBreak(action);
    }

    @Override
    public void acceptForIndex(int index, ObjectIntBiConsumer<A> action) {
        internalList.acceptForIndex(index, action);
    }

    @Override
    public @Nullable("if empty") A randomAspect(RandomSource randomSource) {
        return internalList.randomAspect(randomSource);
    }

    @Override
    public @Nullable("if empty") A randomWeightedAspect(RandomSource randomSource) {
        return internalList.randomWeightedAspect(randomSource);
    }

    @Override
    public boolean isEmpty() {
        return false;
    }

    @Override
    public @NotNull("empty -> empty(aspect)") A getFirstAspect() {
        return internalList.getFirstAspect();
    }

    @Override
    public boolean containsKey(Aspect aspect) {
        return internalList.containsKey(aspect);
    }

    @Override
    public String toString() {
        return "UnmodifiableAspectList{ " + internalList.toString() + " }";
    }


    @SuppressWarnings("unchecked")
    public static <Asp extends Aspect> UnmodifiableAspectList<Asp> of() {
        return (UnmodifiableAspectList<Asp>) UnmodifiableAspectList.EMPTY;
    }

    @SafeVarargs
    public static <Asp extends Aspect> UnmodifiableAspectList<Asp> of(Asp... aspects) {
        if (aspects.length == 1) {
            return of(aspects[0], 1);
        }
        AspectList<Asp> out = new LinkedHashAspectList<>();
        for (var aspect : aspects) {
            if (aspect != null) {
                out.addAll(aspect, 1);
            }
        }
        return new UnmodifiableAspectList<>(out);
    }

    public static <Asp extends Aspect> UnmodifiableAspectList<Asp> of(@NotNull AspectList<Asp> aspects) {
        if (aspects instanceof UnmodifiableAspectList<Asp> unmodifiableAspectList) {
            return unmodifiableAspectList;
        }
        if (aspects.isEmpty()) {
            return of();
        }
        return new UnmodifiableAspectList<>(aspects);
    }

    @SuppressWarnings("unchecked")
    public static <Asp extends Aspect> UnmodifiableAspectList<Asp> of(Asp aspect, int value) {
        return (UnmodifiableAspectList<Asp>) aspect.getAsAspectListWithAmount(value);
    }

    //you should cache it yourself now.
    public static <Asp extends Aspect> UnmodifiableAspectList<Asp> of(
            Asp aspect,
            int value,
            Asp aspect2,
            int value2
    ) {

        var map = new Object2IntLinkedOpenHashMap<Asp>();
        map.put(aspect, value);
        map.put(aspect2, value2);
        map.forEach((asp, amount) -> AspectList.checkAspectNullOrEmpty(asp));
        return new UnmodifiableAspectList<>(map);
    }

    public static <Asp extends Aspect> UnmodifiableAspectList<Asp> of(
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
        map.forEach((asp, amount) -> AspectList.checkAspectNullOrEmpty(asp));
        return new UnmodifiableAspectList<>(map);
    }

    public static <Asp extends Aspect> UnmodifiableAspectList<Asp> of(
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
        map.forEach((asp, amount) -> AspectList.checkAspectNullOrEmpty(asp));
        return new UnmodifiableAspectList<>(map);
    }

    public static <Asp extends Aspect> UnmodifiableAspectList<Asp> of(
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
        map.forEach((asp, amount) -> AspectList.checkAspectNullOrEmpty(asp));
        return new UnmodifiableAspectList<>(map);
    }

    public static <Asp extends Aspect> UnmodifiableAspectList<Asp> of(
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
        map.forEach((asp, amount) -> AspectList.checkAspectNullOrEmpty(asp));
        return new UnmodifiableAspectList<>(map);
    }

    public static <Asp extends Aspect> UnmodifiableAspectList<Asp> of(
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
        map.forEach((asp, amount) -> AspectList.checkAspectNullOrEmpty(asp));
        return new UnmodifiableAspectList<>(map);
    }

    public static <Asp extends Aspect> UnmodifiableAspectList<Asp> of(
            Asp aspect, int value,
            Asp aspect2, int value2,
            Asp aspect3, int value3,
            Asp aspect4, int value4,
            Asp aspect5, int value5,
            Asp aspect6, int value6,
            Asp aspect7, int value7,
            Asp aspect8, int value8
    ) {
        var map = new Object2IntLinkedOpenHashMap<Asp>();
        map.put(aspect, value);
        map.put(aspect2, value2);
        map.put(aspect3, value3);
        map.put(aspect4, value4);
        map.put(aspect5, value5);
        map.put(aspect6, value6);
        map.put(aspect7, value7);
        map.put(aspect8, value8);
        map.forEach((asp, amount) -> AspectList.checkAspectNullOrEmpty(asp));
        return new UnmodifiableAspectList<>(map);
    }


    public static final Codec<AspectList<Aspect>> CODEC = Codec.unboundedMap(
            Aspects.CODEC,
            Codec.INT
    ).xmap(
            a -> new UnmodifiableAspectList<>(new Object2IntLinkedOpenHashMap<>(a)),
            u -> {
                var result = new Object2IntLinkedOpenHashMap<Aspect>();
                u.forEach(result::put);
                result.forEach((asp, amount) -> AspectList.checkAspectNullOrEmpty(asp));
                return result;
            }
    );

    @ApiStatus.Internal
    public static <Asp extends Aspect> UnmodifiableAspectList<Asp> forInstance(Asp instance) {
        return forInstance(instance, 1);
    }

    @ApiStatus.Internal
    public static <Asp extends Aspect> UnmodifiableAspectList<Asp> forInstance(
            Asp instance,
            int amount
    ) {
        Object2IntLinkedOpenHashMap<Asp> map = new Object2IntLinkedOpenHashMap<>();
        map.put(instance, amount);
        return new UnmodifiableAspectList<>(map);
    }

    private Component aspectCacheToDisplay = null;

    @Override
    public Component getAspectsToDisplay() {
        if (aspectCacheToDisplay == null) {
            aspectCacheToDisplay = AspectListUnmodifiableDefault.super.getAspectsToDisplay();
        }
        return aspectCacheToDisplay;
    }

    @Override
    public @NotNull Iterator<ObjectIntPair<A>> iterator() {
        return internalList.iterator();
    }
}
