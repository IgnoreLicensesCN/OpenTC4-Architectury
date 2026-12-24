package thaumcraft.common.tiles.abstracts;

import com.linearity.annotations.UtilityLikeAbstraction;
import com.linearity.opentc4.OpenTC4;
import com.linearity.opentc4.mixinattachments.CoordLookupOwnerLevel;
import com.linearity.opentc4.utils.LevelBlockEntityAccessing;
import com.linearity.opentc4.utils.collectionlike.coordlookups.CoordLookup;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.HitResult.Type;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import thaumcraft.api.nodes.modifiers.NodeModifier;
import thaumcraft.api.nodes.modifiers.NodeModifiers;
import thaumcraft.api.nodes.types.NodeType;
import thaumcraft.api.nodes.types.NodeTypes;
import thaumcraft.common.lib.resourcelocations.NodeIDResourceLocation;
import thaumcraft.common.tiles.TileThaumcraft;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.aspectlists.AspectList;
import thaumcraft.api.aspects.aspectlists.baseimpl.LinkedHashAspectList;
import thaumcraft.api.aspects.PrimalAspect;
import thaumcraft.api.nodes.*;
import thaumcraft.common.items.abstracts.wandabstraction.wand.ICentiVisContainerItem;
import thaumcraft.common.items.abstracts.wandabstraction.wand.IWandComponentsOwnerItem;
import thaumcraft.common.items.abstracts.wandabstraction.wandinteractable.IWandInteractableBlockOrBlockEntity;
import thaumcraft.api.nodes.NodeInfo;
import thaumcraft.common.lib.network.fx.PacketFXBlockZapS2C;
import thaumcraft.common.lib.resourcelocations.NodeLockResourceLocation;
import thaumcraft.common.lib.utils.EntityUtils;

import java.util.*;
import java.util.List;

import static com.linearity.opentc4.Consts.NodeBlockEntityCompoundTagAccessors.*;

import com.linearity.opentc4.Color;

import static thaumcraft.common.items.abstracts.wandabstraction.wand.ICentiVisContainerItem.CENTIVIS_MULTIPLIER;
import static thaumcraft.api.research.ThaumcraftResearches.*;

//i think it would be suitable to abstract this since we have 3 types.
@UtilityLikeAbstraction
public abstract class AbstractNodeBlockEntity extends TileThaumcraft
        implements
        INodeBlockEntity,
        IWandInteractableBlockOrBlockEntity,
        ICoordLookupOwnerBlockEntity<AbstractNodeBlockEntity> {
//    public static final Map<Level, CoordLookup<AbstractNodeBlockEntity>> ALL_NODES = new MapMaker().weakKeys().makeMap();
    public static final CoordLookupOwnerLevel.CoordLookupTypeKey<AbstractNodeBlockEntity> COORD_LOOKUP_KEY_FOR_NODE = new CoordLookupOwnerLevel.CoordLookupTypeKey<>();

    long lastActiveMillis = 0L;
    protected AspectList<Aspect> aspects = new LinkedHashAspectList<>();
    protected AspectList<Aspect> aspectsBase = new LinkedHashAspectList<>();
    private @NotNull NodeType nodeType;
    private @NotNull NodeModifier nodeModifier;
    int tickCount;
    public int regenerationTickPeriod;
    int wait;
    public ResourceLocation id;
    public @Nullable NodeLockResourceLocation nodeLockId;
    boolean catchUp;
    public int drainColor;
    public Color targetColor;
    public Color color;
    //for renderers
    public Entity drainEntity;
    public HitResult drainCollision;

    @Override
    public int getTickCount() {
        return tickCount;
    }

    public AbstractNodeBlockEntity(BlockEntityType blockEntityType, BlockPos blockPos, BlockState blockState) {
        super(blockEntityType, blockPos, blockState);
        this.nodeType = NodeTypes.NORMAL;
        this.nodeModifier = NodeModifiers.EMPTY;
        this.tickCount = 0;
        this.regenerationTickPeriod = -1;
        this.wait = 0;
        this.id = null;
        this.nodeLockId = null;
        this.catchUp = false;
        this.drainEntity = null;
        this.drainCollision = null;
        this.drainColor = 0XFFFFFF;
        this.targetColor = new Color(0XFFFFFF);
        this.color = new Color(0XFFFFFF);
    }

    @Override
    public ResourceLocation getId() {
        if (this.id == null) {
            this.id = this.generateId();
        }

        return this.id;
    }

    public ResourceLocation generateId() {
        var pos = this.getBlockPos();
        var level = this.level;
        var levelResLoc = level == null ? new ResourceLocation(OpenTC4.MOD_ID,"unknown") : level.dimension().location();
        this.id = NodeIDResourceLocation.of(
                levelResLoc.getNamespace() + "_" + levelResLoc.getPath(),
                String.valueOf(pos.getX()).replace('-','_')
                        + "_" + String.valueOf(pos.getY()).replace('-','_')
                        + "_" + String.valueOf(pos.getZ()).replace('-','_')
        );

        return this.id;
    }

    @Override
    public void setRemoved() {
        unregisterFromWeakLookup(this.level);

        super.setRemoved();
    }

    @Override
    public void setLevel(Level level) {
        this.registerToCubeLookup(level, this.level);
        super.setLevel(level);
    }

    public static void serverTick(AbstractNodeBlockEntity thiz) {
        if (thiz.id == null) {
            thiz.generateId();
        }

        boolean change = false;
        ++thiz.tickCount;
        thiz.checkLock();

        var nodeLock = thiz.getCurrentNodeLock();
        if (nodeLock != null) {
            change |= nodeLock.nodeLockTick(thiz);
        }
        change |= thiz.handleAttackAnotherNode();
        change |= thiz.handleRecharge();
        change |= thiz.getNodeType().nodeTypeTick(thiz);
        if (change) {
            thiz.markDirtyAndUpdateSelf();
        }
    }

    @Override
    public void clientAnimateTickByBlockHandle() {
        if (this.id == null) {
            this.generateId();
        }

        ++this.tickCount;
        this.checkLock();

    }


    @Override
    public void nodeChange() {
        this.regenerationTickPeriod = -1;
        markDirtyAndUpdateSelf();
    }

    @Override
    public @NotNull InteractionResult useOnWandInteractable(UseOnContext useOnContext) {
        var usingStack = useOnContext.getItemInHand();
        var usingItem = usingStack.getItem();
        var player = useOnContext.getPlayer();
        if (usingItem instanceof ICentiVisContainerItem<?> && player != null) {
            if (!player.isUsingItem()){
                player.startUsingItem(useOnContext.getHand());
            }
            return InteractionResult.CONSUME;
        }
        return InteractionResult.PASS;
    }

    @Override
    public void interactOnWandInteractable(Level level, LivingEntity livingEntity, ItemStack usingWand, int useRemainingCount) {
        boolean mfu = false;
        if (!(livingEntity instanceof Player player)) {
            return;
        }
        if (this.level == null) {
            player.stopUsingItem();
            return;
        }
        if (!(usingWand.getItem() instanceof ICentiVisContainerItem<?> visContainerNotCasted)
                || !(usingWand.getItem() instanceof IWandComponentsOwnerItem componentsOwner)
        ) {
            return;
        }
        var visContainer = (ICentiVisContainerItem<Aspect>) visContainerNotCasted;
        HitResult hitResult = EntityUtils.getHitResultFromPlayer(this.level, player, true);
        if (hitResult.getType() != Type.BLOCK) {
            player.stopUsingItem();
            return;
        }
        var hitPos = hitResult.getLocation();
        var hitBlockPos = new BlockPos((int) hitPos.x, (int) hitPos.y, (int) hitPos.z);

        var pos = this.getBlockPos();

        int i = hitBlockPos.getX();
        int j = hitBlockPos.getY();
        int k = hitBlockPos.getZ();
        if (i != pos.getX() || j != pos.getY() || k != pos.getZ()) {
            player.stopUsingItem();
            return;
        }

        if (tickCount % 5 == 0) {
            int amountToDrain = 1;
            //TODO:[maybe wont finished]NodeDrainAPI?
            if (NODE_TAKE_IT_ALL.isLivingEntityCompletedResearch(player)) {
                ++amountToDrain;
            }

            if (MASTER_NODE_TRAPPING.isLivingEntityCompletedResearch(player)
            ) {
                ++amountToDrain;
            }

            boolean isNodeHarmful =
                    componentsOwner.isWandNodeHarmful(usingWand);

            boolean preserve =
                    !player.isShiftKeyDown()
                            && NODE_PRESERVE.isLivingEntityCompletedResearch(player)
                            && !isNodeHarmful;
            boolean success = false;
            Aspect aspect;
            if ((aspect = this.chooseRandomFilteredFromSource(
                    visContainer.getAspectsWithRoomRemaining(usingWand), preserve)) != null) {
                int amountCanDrain = this.getAspects()
                        .get(aspect);
                if (amountToDrain > amountCanDrain) {
                    amountToDrain = amountCanDrain;
                }

                if (preserve && amountToDrain == amountCanDrain) {
                    --amountToDrain;
                }

                if (amountToDrain > 0) {
                    var serverFlag = !this.level.isClientSide;
                    int remainingCentiVis = visContainer.addCentiVis(
                            usingWand, aspect, amountToDrain * CENTIVIS_MULTIPLIER, serverFlag);
                    if (remainingCentiVis < amountToDrain) {
                        this.drainColor = aspect.getColor();
                        if (serverFlag) {
                            this.takeFromContainer(aspect, amountToDrain - remainingCentiVis);
                            mfu = true;
                        }

                        success = true;
                    }
                }
            }

            if (success) {
                this.drainEntity = player;
                this.drainCollision = hitResult;
                this.targetColor = new Color(this.drainColor);
            } else {
                this.drainEntity = null;
                this.drainCollision = null;
            }

            if (mfu) {
                markDirtyAndUpdateSelf();
            }
        }

        if ((this.level.isClientSide)) {
            int r = this.targetColor.getRed();
            int g = this.targetColor.getGreen();
            int b = this.targetColor.getBlue();
            int r2 = this.color.getRed() * 4;
            int g2 = this.color.getGreen() * 4;
            int b2 = this.color.getBlue() * 4;
            this.color = new Color((r + r2) / 5, (g + g2) / 5, (b + b2) / 5);
        }
    }

    @Override
    public AspectList<Aspect> getAspects() {
        return this.aspects;
    }

    @Override
    public AspectList<Aspect> getAspectsBase() {
        return this.aspectsBase;
    }

    @Override
    public void setAspectsWithBase(AspectList<Aspect> aspects) {
        this.aspects = aspects;
        this.aspectsBase = aspects.copy();
    }

    @Override
    public void setAspectsBase(AspectList<Aspect> aspects) {
        this.aspectsBase = aspects.copy();
    }

    @Override
    public int addToContainer(Aspect aspect, int amount) {
        int left = amount + this.aspects.get(aspect) - this.aspectsBase.get(aspect);
        left = Math.max(left, 0);
        this.aspects.addAll(aspect, amount - left);
        return left;
    }

    @Override
    public boolean takeFromContainer(Aspect aspect, int amount) {
        return this.aspects.tryReduce(aspect, amount);
    }

    @Override
    public Aspect takeRandomPrimalFromSource() {
        AspectList<PrimalAspect> primals = this.aspects.getPrimalAspects();
        Aspect asp = primals.randomAspect(this.level != null ? this.level.random : RandomSource.createNewThreadLocalInstance());//[this.level.random.nextInt(primals.length)];
        return asp != null && this.aspects.tryReduce(asp, 1) ? asp : null;
    }

    public Aspect chooseRandomFilteredFromSource(AspectList<Aspect> filter, boolean preserve) {
        int min = preserve ? 1 : 0;
        ArrayList<Aspect> validaspects = new ArrayList<>();

        for (var pair : this.aspects) {
            var prim = pair.left();
            var amount = pair.rightInt();
            if (filter.get(prim) > 0 && amount > min) {
                validaspects.add(prim);
            }
        }

        if (this.level != null && !validaspects.isEmpty()) {
            Aspect asp = validaspects.get(this.level.random.nextInt(validaspects.size()));
            if (asp != null && this.aspects.get(asp) > min) {
                return asp;
            }
        }
        return null;
    }

    @Override
    public @NotNull NodeType getNodeType() {
        return this.nodeType;
    }

    @Override
    public void setNodeType(@NotNull NodeType nodeType) {
        this.nodeType = nodeType;
    }

    @Override
    public void setNodeModifier(@Nullable("null -> empty") NodeModifier nodeModifier) {
        if (nodeModifier == null){
            nodeModifier = NodeModifiers.EMPTY;
        }
        this.nodeModifier = nodeModifier;
    }

    @Override
    public @NotNull NodeModifier getNodeModifier() {
        return this.nodeModifier;
    }

    @Override
    public int getNodeVisBase(Aspect aspect) {
        return this.aspectsBase.get(aspect);
    }

    @Override
    public void setNodeVisBase(Aspect aspect, short nodeVisBase) {
        if (this.aspectsBase.get(aspect) < nodeVisBase) {
            this.aspectsBase.mergeWithHighest(aspect, nodeVisBase);
        } else {
            this.aspectsBase.tryReduce(aspect, this.aspectsBase.get(aspect) - nodeVisBase);
        }

    }

    public void readNodeInfo(NodeInfo nodeInfo) {
        this.id = nodeInfo.getNodeId();
        this.nodeType = nodeInfo.getNodeType();
        this.nodeModifier = nodeInfo.getNodeModifier();
        this.aspects = nodeInfo.getNodeAspects();
        this.aspectsBase = nodeInfo.getNodeAspectsBase();
    }
    @Override
    public NodeInfo getNodeInfo() {
        return new NodeInfo(this.id, this.nodeType, this.nodeModifier, this.aspects, this.aspectsBase);
    }

    @Override
    public void readCustomNBT(CompoundTag tag) {
        var nodeInfo = NODE_INFO.readFromCompoundTag(tag);
        readNodeInfo(nodeInfo);
        this.lastActiveMillis = NODE_LAST_ACTIVE_ACCESSOR.readLongFromCompoundTag(tag);

        var modifier = this.getNodeModifier();
        int regen = modifier.getRegenValue(this);

        long ct = System.currentTimeMillis();
        int inc = regen * 75;
        if (regen > 0 && this.lastActiveMillis > 0L && ct > this.lastActiveMillis + (long) inc) {
            this.catchUp = true;
        }
    }


    @Override
    public void writeCustomNBT(CompoundTag tag) {
        if (this.id == null) {
            this.id = this.generateId();
        }
        NODE_INFO.writeToCompoundTag(tag, getNodeInfo());
        NODE_LAST_ACTIVE_ACCESSOR.writeLongToCompoundTag(tag, this.lastActiveMillis);
    }

    //attack another node(zap~),take vis from there.
    private boolean handleAttackAnotherNode() {
        if (level == null) return false;
        var nodeLock = this.getCurrentNodeLock();
        var pos = this.getBlockPos();
        var nodeType = this.getNodeType();
        var nodeModifier = this.getNodeModifier();
        if (nodeLock != null && !nodeLock.allowToAttackAnotherNode(level, this.getNodeLockPos())) {
            return false;
        }
        if (nodeModifier.allowToAttackAnotherNode(this)) {
            return false;
        }

        float nodeTypeAttackBiggerNodeChanceModifier = nodeType.getAttackBiggerNodeChanceModifier();
        float nodeModifierAttackBiggerNodeChanceModifier = nodeModifier.getAttackBiggerNodeChanceModifier();
        float attackBiggerNodeChanceModifier = Math.max(nodeTypeAttackBiggerNodeChanceModifier, nodeModifierAttackBiggerNodeChanceModifier);
        int attackPeriod;
        attackPeriod = Math.min(nodeType.getAttackAnotherNodePeriod(this), nodeModifier.getAttackAnotherNodePeriod(this));

        if (this.tickCount % attackPeriod != 0) {
            return false;
        }
        int xOffset = this.level.random.nextInt(5) - this.level.random.nextInt(5);
        int yOffset = this.level.random.nextInt(5) - this.level.random.nextInt(5);
        int zOffset = this.level.random.nextInt(5) - this.level.random.nextInt(5);
        if (xOffset == 0 && yOffset == 0 && zOffset == 0) {
            return false;
        }

        var pos2 = new BlockPos(pos.getX() + xOffset, pos.getY() + yOffset, pos.getZ() + zOffset);
        BlockEntity probablyAnotherNode = LevelBlockEntityAccessing.getExistingBlockEntity(this.level, pos2);
        if (probablyAnotherNode instanceof INodeBlockEntity anotherNode
                && this.level.getBlockState(pos2).getBlock() instanceof INodeBlock nodeBlock
                && !nodeBlock.preventAttackFromAnotherNode()
        ) {
            var anotherNodeLock = anotherNode.getCurrentNodeLock();
            if (anotherNodeLock != null) {
                var probablyAnotherLockPos = anotherNode.getNodeLockPos();
                if (anotherNodeLock.allowBeingAttackedFromAnotherNode(level, probablyAnotherLockPos)) {
                    return false;
                }
            }

            int visSizeAvgOfAnotherNode = (anotherNode.getAspects().visSize() + anotherNode.getAspectsBase().visSize())
                    / 2;
            int visSizeAvgOfThisNode = (this.getAspects().visSize() + this.getAspectsBase().visSize())
                    / 2;
            boolean anotherNodeHaveVis = !anotherNode.getAspects()
                    .isEmpty();
            if (visSizeAvgOfAnotherNode < visSizeAvgOfThisNode
                    && anotherNodeHaveVis
            ) {
                Aspect aspectToTake = anotherNode.getAspects()
                        .randomAspect(this.level.getRandom());
                int canTakeAmountOfAnother = this.getAspects().get(aspectToTake);
                int aspectCapacityAmountOfThis = this.getNodeVisBase(aspectToTake);

                boolean didAttackNode = false;
                boolean canTakeVisFromNode = anotherNode.takeFromContainer(aspectToTake, 1);
                if (canTakeAmountOfAnother < aspectCapacityAmountOfThis
                        && canTakeVisFromNode
                ) {
                    this.addToContainer(aspectToTake, 1);
                    didAttackNode = true;
                } else if (canTakeVisFromNode) {
                    if (this.level.random.nextInt(1 + (int) ((double) aspectCapacityAmountOfThis / attackBiggerNodeChanceModifier)) == 0) {
                        this.aspectsBase.addAll(aspectToTake, 1);
                        nodeModifier.onAttackAnotherNode(this, anotherNode, aspectToTake);
                    }
                    didAttackNode = true;
                }

                if (didAttackNode) {
                    anotherNode.setWait(anotherNode.getRegenerationTickPeriod() / 2);
                    probablyAnotherNode.setChanged();
                    if (probablyAnotherNode.hasLevel() && probablyAnotherNode.getLevel() != null) {
                        probablyAnotherNode.getLevel()
                                .sendBlockUpdated(
                                        probablyAnotherNode.getBlockPos(), probablyAnotherNode.getBlockState(),
                                        probablyAnotherNode.getBlockState(), Block.UPDATE_ALL
                                );
                    }
                    if (level instanceof ServerLevel serverLevel) {
                        float cx = pos.getX() + 0.5f;
                        float cy = pos.getY() + 0.5f;
                        float cz = pos.getZ() + 0.5f;
                        float nodeBeingAttackedX = cx + xOffset;
                        float nodeBeingAttackedY = cy + yOffset;
                        float nodeBeingAttackedZ = cz + zOffset;
                        double rangeSq = 32.0 * 32.0;

                        PacketFXBlockZapS2C packet = new PacketFXBlockZapS2C(
                                nodeBeingAttackedX,
                                nodeBeingAttackedY,
                                nodeBeingAttackedZ,
                                cx,
                                cy,
                                cz
                        );
                        packet.sendToAllAround(serverLevel, pos, rangeSq);
                    }
                    return true;
                }
            }
        }


        return false;
    }

    @Override
    public void setWait(int wait) {
        this.wait = wait;
    }

    private boolean handleRecharge() {
        if (level == null) return false;
        var modifier = this.getNodeModifier();
        var nodeLock = this.getCurrentNodeLock();
        if (this.regenerationTickPeriod < 0) {

            this.regenerationTickPeriod = modifier.getRegenValue(this);
            if (nodeLock != null) {
                this.regenerationTickPeriod *= nodeLock.nodeRegenerationDelayMultiplier(level, this.getNodeLockPos());
            }
        }

        if (this.catchUp) {
            this.catchUp = false;
            long currentMillis = System.currentTimeMillis();
            int regenPeriod = this.regenerationTickPeriod * 75;
            int regenCounts = regenPeriod > 0 ? (int) ((currentMillis - this.lastActiveMillis) / (long) regenPeriod) : 0;
            if (regenCounts > 0) {
                for (int a = 0; a < Math.min(regenCounts, this.aspectsBase.visSize()); ++a) {
                    List<Aspect> aspectCanRegen = getVisCanRegen();
                    if (!aspectCanRegen.isEmpty()) {
                        this.addToContainer(aspectCanRegen.get(this.level.random.nextInt(aspectCanRegen.size())), 1);
                    }
                }
            }
        }

        if (this.tickCount % 1200 == 0) {
            this.getAspects().forEachWithBreak(
                    ((aspect, amount) -> {
                        if (amount <= 0) {
                            //so if we're unlucky to meet this period,aspect size will -1!
                            this.setNodeVisBase(aspect, (short) (this.getNodeVisBase(aspect) - 1));
                            if (this.level.random.nextInt(20) == 0 || this.getNodeVisBase(aspect) <= 0) {
                                this.getAspects().remove(aspect);
                                this.getNodeModifier().onPeriodicReduceSize(this);
                                this.nodeChange();
                                return true;
                            }
                            this.nodeChange();
                        }
                        return false;
                    })
            );

            if (this.getAspects()
                    .size() <= 0) {
                removeNode();
                this.setRemoved();
            }
        }

        if (this.wait > 0) {
            --this.wait;
        }

        if (this.regenerationTickPeriod > 0
                && this.wait == 0
                && this.tickCount % this.regenerationTickPeriod == 0) {
            this.lastActiveMillis = System.currentTimeMillis();
            List<Aspect> aspectCanRegen = getVisCanRegen();
            if (!aspectCanRegen.isEmpty()) {
                this.addToContainer(aspectCanRegen.get(this.level.random.nextInt(aspectCanRegen.size())), 1);
                return true;
            }
        }

        return false;
    }

    private List<Aspect> getVisCanRegen() {
        List<Aspect> result = new ArrayList<>(this.getAspects().size());
        for (var pair : this.getAspects()) {
            var aspect = pair.left();
            var amount = pair.rightInt();
            if (amount < this.getNodeVisBase(aspect)) {
                result.add(aspect);
            }
        }
        return result;
    }


    //If you are silverTree log or something contains a node,override it
    public abstract void removeNode();


    @Override
    public NodeLockResourceLocation getLockId() {
        return this.nodeLockId;
    }

    public abstract boolean nodeLockApplicable();

    public void checkLock() {
        var pos = this.getBlockPos();
        if ((this.tickCount <= 1 || this.tickCount % 50 == 0) && pos.getY() > 0
                && nodeLockApplicable()
        ) {
            var oldLock = this.nodeLockId;
            this.nodeLockId = null;
            if (this.level != null) {
                if (!this.level.hasNeighborSignal(this.getNodeLockPos())) {//i have to say if it has activated it shouldn't be charged.
                    var block = this.level.getBlockState(this.getNodeLockPos()).getBlock();
                    if (block instanceof INodeLockBlock nodeLockCurrent) {
                        this.nodeLockId = nodeLockCurrent.getNodeLockId();
                    }
                }
            }

            if (oldLock != this.nodeLockId) {
                this.regenerationTickPeriod = -1;
            }
        }

    }

    @Override
    public @Nullable INodeLockBlock getCurrentNodeLock() {
        return INodeLockBlock.getNodeLock(this.getLockId());
    }

    @Override
    public @NotNull BlockPos getNodeLockPos() {
        return this.getBlockPos().below();
    }

    @Override
    public @NotNull AbstractNodeBlockEntity getStoreItemForLookup() {
        return this;
    }

    @Override
    public @NotNull CoordLookup<AbstractNodeBlockEntity> getSelfLookupInLevel(Level level) {
        for (var result: ((CoordLookupOwnerLevel)level).opentc4$getCoordLookupsForType(COORD_LOOKUP_KEY_FOR_NODE)){return result;}
        throw new IllegalStateException("Where is my lookup?this should not happen!");
    }

    @Override
    public void setRegenerationTickPeriod(int regenerationTickPeriod) {
        this.regenerationTickPeriod = regenerationTickPeriod;
    }

    @Override
    public int getRegenerationTickPeriod() {
        return regenerationTickPeriod;
    }
}
