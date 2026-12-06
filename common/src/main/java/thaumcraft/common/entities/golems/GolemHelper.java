package thaumcraft.common.entities.golems;

import com.linearity.annotations.ReturnValueFieldOfSelf;
import com.linearity.opentc4.mixinattachments.ExtendedItemStack;
import it.unimi.dsi.fastutil.bytes.ByteArraySet;
import it.unimi.dsi.fastutil.bytes.ByteSet;
import it.unimi.dsi.fastutil.ints.IntIterator;
import it.unimi.dsi.fastutil.objects.ObjectArraySet;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import net.minecraft.core.Direction;
import net.minecraft.core.NonNullList;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.TagKey;
import net.minecraft.world.Container;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import thaumcraft.common.entities.goals.golem.transportresources.itemstackinteraction.GolemPlaceItemStackToHomeGoalWithItemStackTickMark;
import thaumcraft.common.lib.utils.InventoryUtils;

import java.lang.ref.WeakReference;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.BiPredicate;
import java.util.stream.Collectors;

import static com.linearity.opentc4.Consts.getEmptyWeakRef;
import static com.linearity.opentc4.utils.LevelBlockEntityAccessing.getExistingBlockEntity;

public class GolemHelper {
    public static final double ADJACENT_RANGE = 4.0F;

    public static void getItemsNeeded(Iterator<ItemStack> inventoryToSearch,BaseGolemEntity golem, boolean fuzzy, List<ItemStack> resultReceiver, BiPredicate<BaseGolemEntity,ItemStack> stackFilter){
        getItemsNeeded(inventoryToSearch,golem,fuzzy,resultReceiver,stackFilter,Integer.MAX_VALUE);
    }
    public static void getItemsNeeded(Iterator<ItemStack> inventoryToSearch,BaseGolemEntity golem, boolean fuzzy, List<ItemStack> resultReceiver, BiPredicate<BaseGolemEntity,ItemStack> stackFilter,int max) {

        while (inventoryToSearch.hasNext()) {
            var consideringStack = inventoryToSearch.next();
            if (consideringStack.isEmpty()){
                continue;
            }
            if (ItemStack.isSameItemSameTags(consideringStack, consideringStack)) {
                if (stackFilter.test(golem,consideringStack)){
                    resultReceiver.add(consideringStack);
                    max -= 1;
                    if (max <= 0){
                        break;
                    }
                }
            } else if (fuzzy) {
                var tags = getConsideringTagsForItem(consideringStack.getItem());
                var tagsForConsidering = getConsideringTagsForItem(consideringStack.getItem());
                if (!Collections.disjoint(tags, tagsForConsidering)){
                    if (stackFilter.test(golem,consideringStack)){
                        resultReceiver.add(consideringStack);
                        max -= 1;
                        if (max <= 0){
                            break;
                        }
                    }
                }
            }
        }
    }

    public interface Resettable {
        void reset();
    }

    //usage like fake field
    public static class ContainerInfo {
        public @NotNull WeakReference<Container> containerRef = getEmptyWeakRef();
        public @NotNull WeakReference<BlockEntity> blockEntityRef = getEmptyWeakRef();
        public Marker marker;

        public void reset() {
            this.containerRef = getEmptyWeakRef();
            this.blockEntityRef = getEmptyWeakRef();
            this.marker = null;
        }

        public void setTo(ContainerInfo info) {
            this.containerRef = info.containerRef;
            this.blockEntityRef = info.blockEntityRef;
            this.marker = info.marker;
        }

        //         public boolean validate(){
//            var container = this.container == null ? null : this.container.get();
//            var containerBE = this.blockEntity == null ? null : this.blockEntity.get();
//            if (container == null || containerBE == null || containerBE.isRemoved()) {
//               return false;
//            }
//            return true;
//         }
        public boolean verify() {
            var containerInstance = containerRef.get();
            if (containerInstance == null) {
                return false;
            }
            var beInstance = blockEntityRef.get();
            return beInstance != null && !beInstance.isRemoved();
        }

        public boolean verify(Container container, BlockEntity blockEntity, Marker marker) {
            return container != null && container == blockEntity && marker != null && !blockEntity.isRemoved();
        }
    }

    public static class MarkedContainerAndMarkerIterator implements Iterator<ContainerInfo>, Resettable {

        protected final BaseGolemEntity golem;
        protected @Nullable Iterator<Marker> markers;
        protected @NotNull ContainerInfo resultCache = new ContainerInfo();
        protected @NotNull ContainerInfo resultCacheOut = new ContainerInfo();
        public @NotNull BiPredicate<BaseGolemEntity /*the one above*/ , BlockEntity /*impl Container*/> containerPredicate;

        public MarkedContainerAndMarkerIterator(
                BaseGolemEntity golem,
                @NotNull BiPredicate<BaseGolemEntity /*the one above*/ ,
                        BlockEntity /*impl Container*/> containerPredicate
        ) {
            this.golem = golem;
            this.containerPredicate = containerPredicate;
            reset();
        }

        @Override
        public void reset() {
            markers = null;
            resultCache.containerRef = getEmptyWeakRef();
            resultCache.blockEntityRef = getEmptyWeakRef();
            resultCache.marker = null;
        }

        protected void initMarkersIfNull() {
            if (this.markers == null) {
                this.markers = golem.markers.iterator();
            }
        }

        @Override
        public boolean hasNext() {
            if (resultCache.verify()) {
                return true;
            }
            var level = golem.level();
            var levelResLoc = level.dimension().location();
            initMarkersIfNull();
            assert markers != null;
            while (this.markers.hasNext()) {
                var marker = this.markers.next();
                if (Objects.equals(marker.getDim(), levelResLoc)) {
                    var checkingBE = getExistingBlockEntity(level, marker.getPos().relative(marker.getSide().getOpposite()));
                    if (checkingBE instanceof Container container && !checkingBE.isRemoved()) {
                        if (containerPredicate.test(golem, checkingBE)) {
                            resultCache.containerRef = new WeakReference<>(container);
                            resultCache.blockEntityRef = new WeakReference<>(checkingBE);
                            resultCache.marker = marker;
                            return true;
                        }
                    }
                }
            }
            return false;
        }

        @Override
        @ReturnValueFieldOfSelf
        public ContainerInfo next() {
            if (!hasNext()) {
                throw new IllegalStateException("call hasNext() first!");
            }
            this.resultCacheOut.setTo(resultCache);
            resultCache.reset();
            return resultCacheOut;
        }
    }

    public static class MarkedContainerIterator implements Iterator<Container>, Resettable {
        protected final BaseGolemEntity golem;
        protected @Nullable Iterator<Marker> markers;
        protected Container nextContainerCache;
        public @NotNull BiPredicate<BaseGolemEntity /*the one above*/ , BlockEntity /*impl Container*/> containerPredicate;

        public MarkedContainerIterator(BaseGolemEntity golem, @NotNull BiPredicate<BaseGolemEntity /*the one above*/ , BlockEntity /*impl Container*/> containerPredicate) {
            this.golem = golem;
            this.containerPredicate = containerPredicate;
            reset();
        }

        @Override
        public void reset() {
            markers = null;
        }

        protected void initMarkersIfNull() {
            if (this.markers == null) {
                this.markers = golem.markers.iterator();
            }
        }

        @Override
        public boolean hasNext() {
            if (nextContainerCache != null) {
                return true;
            }
            var level = golem.level();
            var levelResLoc = level.dimension().location();
            initMarkersIfNull();
            assert markers != null;
            while (this.markers.hasNext()) {
                var marker = this.markers.next();
                if (Objects.equals(marker.getDim(), levelResLoc)) {
                    var checkingBE = getExistingBlockEntity(level, marker.getPos().relative(marker.getSide().getOpposite()));
                    if (checkingBE instanceof Container container) {
                        if (containerPredicate.test(golem, checkingBE)) {
                            nextContainerCache = container;
                            return true;
                        }
                    }
                }
            }
            return false;
        }

        @Override
        public Container next() {
            if (nextContainerCache == null && !hasNext()) {
                throw new IllegalStateException("No more containers!call hasNext() first!");
            }
            var result = nextContainerCache;
            nextContainerCache = null;
            return result;
        }
    }

    public static void getMarkedContainers(
            Collection<Container> results,
            BaseGolemEntity golem,
            @NotNull BiPredicate<BaseGolemEntity /*the one above*/ , BlockEntity /*impl Container*/> containerPredicate) {
        var level = golem.level();
        var levelResLoc = level.dimension().location();
        for (var marker : golem.markers) {
            if (Objects.equals(marker.getDim(), levelResLoc)) {
                var checkingBE = getExistingBlockEntity(level, marker.getPos().relative(marker.getSide().getOpposite()));
                if (checkingBE instanceof Container container) {
                    if (containerPredicate.test(golem, checkingBE)) {
                        results.add(container);
                    }
                }
            }
        }
    }

    public static void getMarkedContainersAsBlockEntity(
            Collection<BlockEntity> results,
            BaseGolemEntity golem,
            @NotNull BiPredicate<BaseGolemEntity /*the one above*/ , BlockEntity /*impl Container*/> containerPredicate) {
        var level = golem.level();
        var levelResLoc = level.dimension().location();
        for (var marker : golem.markers) {
            if (Objects.equals(marker.getDim(), levelResLoc)) {
                var checkingBE = getExistingBlockEntity(level, marker.getPos().relative(marker.getSide().getOpposite()));
                if (checkingBE instanceof Container container) {
                    if (containerPredicate.test(golem, checkingBE)) {
                        results.add(checkingBE);
                    }
                }
            }
        }
    }

    public static List<Container> getMarkedContainers(
            BaseGolemEntity golem,
            @NotNull BiPredicate<BaseGolemEntity /*the one above*/, BlockEntity /*impl Container*/> containerPredicate) {
        List<Container> results = new ArrayList<>();
        getMarkedContainers(results, golem, containerPredicate);
        return results;
    }

    public static List<BlockEntity> getMarkedContainersAsBlockEntity(
            BaseGolemEntity golem,
            @NotNull BiPredicate<BaseGolemEntity /*the one above*/, BlockEntity /*impl Container*/> containerPredicate) {
        List<BlockEntity> results = new ArrayList<>();
        getMarkedContainersAsBlockEntity(results, golem, containerPredicate);
        return results;
    }

    public static final BiPredicate<BaseGolemEntity, BlockEntity> DEFAULT_DISTANCE_PREDICATE = (golem, be) -> golem.distanceToSqr(be.getBlockPos().getCenter()) < 4;

    public static void getMarkedContainersWithinDefaultRange(
            Collection<Container> results,
            BaseGolemEntity golem) {
        getMarkedContainers(results, golem, DEFAULT_DISTANCE_PREDICATE);
    }

    public static void getMarkedContainersWithinDefaultRangeAsBlockEntity(
            Collection<BlockEntity> results,
            BaseGolemEntity golem) {
        getMarkedContainersAsBlockEntity(results, golem, DEFAULT_DISTANCE_PREDICATE);
    }

    public static ByteSet getColorsMatching(BaseGolemEntity golem, ItemStack stackMatching) {
        ByteSet result = new ByteArraySet(17);
        getColorsMatching(result, golem, stackMatching);
        return result;
    }

    public static void getColorsMatching(ByteSet colors, BaseGolemEntity golem, ItemStack stackMatching) {
        var colorsOfGolem = golem.getInventoryColors();
        if (colorsOfGolem.length < golem.inventory.size()) {
            return;
        }
        boolean allEmpty = true;

        var matcher = golem.getItemStackMatcher();
        var golemItemInHand = golem.getMainHandItem();
        for (int a = 0; a < golem.inventory.size(); ++a) {
            if (!golem.inventory.get(a).isEmpty()) {
                allEmpty = false;
            }
            if (matcher.test(golemItemInHand, stackMatching)) {
                colors.add(colorsOfGolem[a]);
            }
            if (colors.size() == 17) {//color limit:any color(0) and 1~16
                break;
            }
        }

        if (allEmpty) {
            for (var colorExisting : colorsOfGolem) {
                colors.add(colorExisting);
            }
        }
    }


    public static class ContainersWithRoomIterator implements Iterator<ContainerInfo>, Resettable {
        protected final BaseGolemEntity golem;
        protected MarkedContainerAndMarkerIterator markedContainerIterator;
        protected ContainerInfo resultCache = new ContainerInfo();
        protected ContainerInfo resultCacheOut = new ContainerInfo();
        //      protected byte matchingColor = INVALID_MARKER_COLOR;
        protected WeakReference<ItemStack> matchingStackRef = new WeakReference<>(ItemStack.EMPTY);

        public ContainersWithRoomIterator(BaseGolemEntity golem) {
            this.golem = golem;
            this.markedContainerIterator = new MarkedContainerAndMarkerIterator(golem, (what, ever) -> true);
        }

        public void reset() {
            markedContainerIterator.reset();
            matchingStackRef = null;
//         matchingColor = 0;
            resultCache.reset();
            resultCacheOut.reset();
        }

//      public void resetWith(byte color){
//         markedContainerIterator.reset();
//         matchingStackRef = null;
//         matchingColor = color;
//      }

        public void resetWith(ItemStack stackToMatch/*,byte color*/) {
            reset();
            markedContainerIterator.reset();
            matchingStackRef = new WeakReference<>(stackToMatch);
//         matchingColor = color;
        }

        @Override
        public boolean hasNext() {
            if (resultCache.verify()) {
                return true;
            }
            while (markedContainerIterator.hasNext()) {
                var containerInfo = markedContainerIterator.next();
                var container = containerInfo.containerRef.get();
                var containerBE = containerInfo.blockEntityRef.get();
                if (container == null || containerBE == null || containerBE.isRemoved()) {
                    continue;
                }
                var marker = containerInfo.marker;
//            if (!marker.colorEqualsFuzzy(matchingColor)){
//               continue;
//            }
                var matchingStack = matchingStackRef == null ? null : matchingStackRef.get();
                if (matchingStack == null) {
                    matchingStack = golem.getMainHandItem();
                }
                ItemStack result = InventoryUtils.placeItemStackIntoInventory(matchingStack, container, marker.getSide().getOpposite(), false);
                if (!ItemStack.matches(result, matchingStack)) {
                    resultCache.containerRef = containerInfo.containerRef;
                    resultCache.blockEntityRef = containerInfo.blockEntityRef;
                    resultCache.marker = marker;
                    return true;
                }
            }
            return false;
        }

        @Override
        @ReturnValueFieldOfSelf
        public ContainerInfo next() {
            if (!hasNext()) {
                throw new IllegalStateException("call hasNext() first!");
            }
            this.resultCacheOut.setTo(resultCache);
            resultCache.reset();
            return resultCacheOut;
        }
    }

    public static Set<Direction> getMarkedSides(BaseGolemEntity golem, BlockEntity tile, byte color) {
        var pos = tile.getBlockPos();
        return getMarkedSides(golem, pos.getX(), pos.getY(), pos.getZ(), golem.level().dimension().location(), color);
    }

    public static void getMarkedSides(Set<Direction> markedSides, BaseGolemEntity golem, BlockEntity tile, byte color) {
        var pos = tile.getBlockPos();
        getMarkedSides(markedSides, golem, pos.getX(), pos.getY(), pos.getZ(), golem.level().dimension().location(), color);
    }

    public static void getMarkedSides(Set<Direction> markedSides, BaseGolemEntity golem, int x, int y, int z, ResourceLocation dimResLoc, byte color) {
        for (var marker : golem.markers) {
            if (marker.equalsFuzzy(x, y, z, dimResLoc, null, color)) {
                markedSides.add(marker.getSide());
            }
        }
    }

    public static Set<Direction> getMarkedSides(BaseGolemEntity golem, int x, int y, int z, ResourceLocation dimResLoc, byte color) {
        var out = new ObjectArraySet<Direction>();
        for (var marker : golem.markers) {
            if (marker.equalsFuzzy(x, y, z, dimResLoc, null, color)) {
                out.add(marker.getSide());
            }
        }
        return out;
    }

    public static final Map<Item, Set<TagKey<Item>>> consideringTagsForItem = new ConcurrentHashMap<>();

    public static void onDatapackReload() {
        consideringTagsForItem.clear();
    }

    @SuppressWarnings("deprecation")
    public static Set<TagKey<Item>> getConsideringTagsForItem(Item item) {
        return consideringTagsForItem.computeIfAbsent(item, i ->
                i.builtInRegistryHolder()
                        .tags()
                        .filter(GolemHelper::shouldConsiderItemTag)
                        .collect(Collectors.toUnmodifiableSet())
        );
    }

    //probably mixin point?
    public static boolean shouldConsiderItemTag(TagKey<Item> tag) {
        return true;
    }

    public static int getAmountNeededSmart(NonNullList<ItemStack> inventory, ItemStack stackInSlot, boolean fuzzy) {
        int amt = 0;

        for (ItemStack consideringStack : inventory) {
            if (!consideringStack.isEmpty()) {
                if (ItemStack.isSameItemSameTags(consideringStack, stackInSlot)) {
                    amt += consideringStack.getCount();
                } else if (fuzzy) {
                    var tags = getConsideringTagsForItem(stackInSlot.getItem());
                    var tagsForConsidering = getConsideringTagsForItem(consideringStack.getItem());
                    if (!Collections.disjoint(tags, tagsForConsidering)){
                        amt += consideringStack.getCount();
                    }
                }
            }
        }

        return amt;
    }

    public static int getGolemCarrySpace(BaseGolemEntity golem, int stackCount, int maxStackCount) {
        return Math.min(golem.getCarryPower() - stackCount,
                maxStackCount - stackCount);
    }

    @AllArgsConstructor
    @RequiredArgsConstructor
    public static class IntRangeIterator implements IntIterator {
        public int currentIndex = 0;
        public final int maxIndex;

        @Override
        public int nextInt() {
            currentIndex += 1;
            return currentIndex;
        }

        @Override
        public boolean hasNext() {
            return currentIndex < maxIndex;
        }
    }
    @RequiredArgsConstructor
    public static class IntArrayIterator implements IntIterator {
        public int currentIndex = 0;
        public final int[] array;

        @Override
        public int nextInt() {
            currentIndex += 1;
            return array[currentIndex];
        }

        @Override
        public boolean hasNext() {
            return currentIndex < array.length;
        }
    }

    public static ItemStack extractStackFromContainerWithTimeout(BaseGolemEntity golem,Container container, int slot,@Nullable Direction side,boolean doit) {
        var consideringStack = container.getItem(slot);
        if (!consideringStack.isEmpty()) {
            if (GolemPlaceItemStackToHomeGoalWithItemStackTickMark.ItemStackSortingTickMarkFakeField.isOnTimeOut(golem, consideringStack)) {
                return ItemStack.EMPTY;
            }

            var stack1 = ExtendedItemStack.copyAndShareTag(consideringStack);
            stack1.setCount(getGolemCarrySpace(golem,stack1.getCount(),stack1.getMaxStackSize()));
            var extracted = InventoryUtils.attemptExtraction(
                    container,
                    stack1,
                    slot,
                    side,
                    golem.getItemStackMatcher(),
                    doit);
            if (!extracted.isEmpty()) {
                if (doit){
                    extracted = extracted.copy();
                }
                return extracted;
            }
        }
        return ItemStack.EMPTY;
    }

    public static void dropFakePlayerContentsBelongsToGolem(BaseGolemEntity golem, ServerPlayer fakePlayer) {
        if (fakePlayer.getItemInHand(InteractionHand.MAIN_HAND) == golem.getMainHandItem()) {
            fakePlayer.setItemInHand(InteractionHand.MAIN_HAND, ItemStack.EMPTY);
        }
        for (var stack:fakePlayer.getInventory().items){
            if (!stack.isEmpty()){
                fakePlayer.spawnAtLocation(ExtendedItemStack.splitAll(stack));
            }
        }
    }
}
