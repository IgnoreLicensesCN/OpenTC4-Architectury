package thaumcraft.api.listeners.aspects.item.basic;

import com.linearity.opentc4.recipeclean.itemmatch.RecipeItemMatcher;
import com.linearity.opentc4.utils.collectionlike.SimplePair;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.aspectlists.AspectList;
import thaumcraft.api.aspects.aspectlists.unmodifiable.UnmodifiableAspectList;

import java.util.*;
import java.util.concurrent.atomic.AtomicReference;

import static com.linearity.opentc4.OpenTC4.*;

public class ItemBasicAspectRegistration {
    private static final Map<Item, UnmodifiableAspectList<Aspect>> REGISTERED_BASIC_ASPECTS_FOR_ITEMS = new HashMap<>(BuiltInRegistries.ITEM.size());
    static {
        REGISTERED_BASIC_ASPECTS_FOR_ITEMS.put(Items.AIR, UnmodifiableAspectList.EMPTY);
    }
    public static final Map<Item,UnmodifiableAspectList<Aspect>> REGISTERED_BASIC_ASPECT_FOR_ITEMS_VIEW = Collections.unmodifiableMap(REGISTERED_BASIC_ASPECTS_FOR_ITEMS);
    private static final List<SimplePair</*TagKey<Item>*/RecipeItemMatcher, UnmodifiableAspectList<Aspect>>> REGISTERED_BASIC_ASPECTS_FOR_MATCHERS/*TAGS*/ = new ArrayList<>();

    private static final Map<Item, UnmodifiableAspectList<Aspect>> BASIC_ASPECTS_CALCULATED_WITH_ADDITIONAL_COMPLETELY_FROM_REGISTERED_CACHE = new HashMap<>();
    private static final Set<Item> ITEMS_WITH_REGISTERED_BASIC_ASPECT_INTERNAL = new HashSet<>(BuiltInRegistries.ITEM.size()) {
    };
    public static final Set<Item> ITEMS_WITH_REGISTERED_BASIC_ASPECTS = Collections.unmodifiableSet(ITEMS_WITH_REGISTERED_BASIC_ASPECT_INTERNAL);

    @NotNull("null -> empty")
    @ApiStatus.Internal
    static UnmodifiableAspectList<Aspect> getCalculatedRegisteredBasicEssentia(@NotNull Item item) {
        return BASIC_ASPECTS_CALCULATED_WITH_ADDITIONAL_COMPLETELY_FROM_REGISTERED_CACHE.computeIfAbsent(
                item, i -> {
                    AtomicReference<UnmodifiableAspectList<Aspect>> basic = new AtomicReference<>(
                            REGISTERED_BASIC_ASPECTS_FOR_ITEMS.getOrDefault(item, UnmodifiableAspectList.EMPTY)
                    );
                    if (basic.get().isEmpty()) {
                        for (var entry : REGISTERED_BASIC_ASPECTS_FOR_MATCHERS) {
                            var matcher = entry.a();
                            var basicForTag = entry.b();
                            if (matcher.opentc4$matches(i.getDefaultInstance())) {
                                if (basic.get().isEmpty()) {
                                    basic.set(basicForTag);
                                } else if (!basicForTag.isEmpty()) {
                                    if (basic.get().visSize() > basicForTag.visSize()
                                            || (basic.get().visSize() == basicForTag.visSize() && basicForTag.size() > basic.get().size())//so it may supports varies
                                    ) {
                                        basic.set(basicForTag);
                                    }
                                }
                            }
                        }
                    }
                    return basic.get();
                }
        );
    }

    public static void registerItemBasicAspects(Item item, @NotNull AspectList<Aspect> aspects){
        registerItemBasicAspects(item,aspects,true);
    }
    public static void registerItemBasicAspects(Item item, @NotNull AspectList<Aspect> aspects,boolean addIntoRegistered/*when true it's like {"replace":false}*/) {
        var got =  REGISTERED_BASIC_ASPECTS_FOR_ITEMS.get(item);
        if (got != null && !got.isEmpty() && !addIntoRegistered) {
            if (throwDuplicate || logDuplicate) {
                var exception = new IllegalArgumentException("Item " + item + " is already registered");
                if (throwDuplicate) {
                    throw exception;
                } else {
                    LOGGER.error(exception);
                }
            }
        }
//        System.out.println(item + " adding owned: " + aspects);
        REGISTERED_BASIC_ASPECTS_FOR_ITEMS.put(item, (addIntoRegistered && got != null) ? got.addAllAsNew(aspects): UnmodifiableAspectList.of(aspects));
        ITEMS_WITH_REGISTERED_BASIC_ASPECT_INTERNAL.add(item);
    }

    public static void registerBasicAspectsForSomeItems(
            /*TagKey<Item> tag*/RecipeItemMatcher matcher,
                                @NotNull AspectList<Aspect> aspects
    ){
        registerBasicAspectsForSomeItems(matcher,aspects,BuiltInRegistries.ITEM.stream().filter(i -> matcher.opentc4$matches(i.getDefaultInstance())).toList());
    }
    public static void registerBasicAspectsForSomeItems(
            /*TagKey<Item> tag*/RecipeItemMatcher matcher,
                                @NotNull AspectList<Aspect> aspects,
                                Collection<Item> itemsMeetsMatcher
    ) {
//        if (REGISTERED_BASIC_ASPECTS_FOR_MATCHERS.containsKey(matcher)) {
//            if (throwDuplicate || logDuplicate) {
//                var exception = new RuntimeException(String.format("Tag %s already registered", matcher));
//                if (throwDuplicate) {
//                    throw exception;
//                } else {
//                    LOGGER.error(exception);
//                }
//            }
//        }
        REGISTERED_BASIC_ASPECTS_FOR_MATCHERS.add(new SimplePair<>(matcher,
                aspects instanceof UnmodifiableAspectList<?> unmodifiableAspectList
                        ? (UnmodifiableAspectList<Aspect>)unmodifiableAspectList
                        : UnmodifiableAspectList.of(aspects)
        ));
        itemsMeetsMatcher.forEach(
                i -> {
                    BASIC_ASPECTS_CALCULATED_WITH_ADDITIONAL_COMPLETELY_FROM_REGISTERED_CACHE.remove(i);
                    ITEMS_WITH_REGISTERED_BASIC_ASPECT_INTERNAL.add(i);
                }
        );
    }

    static void onDatapackReload() {
        BASIC_ASPECTS_CALCULATED_WITH_ADDITIONAL_COMPLETELY_FROM_REGISTERED_CACHE.clear();
        ITEMS_WITH_REGISTERED_BASIC_ASPECT_INTERNAL.clear();
        ThaumcraftItemBasicEssentia.registerBasicEssentiaForItem();
    }
}
