package thaumcraft.common.tiles.crafted.essentiabe.pipes;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.UnmodifiableView;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.Aspects;
import thaumcraft.api.aspects.IAspectDisplayBlockEntity;
import thaumcraft.api.aspects.IAspectFilterAccessibleBlockEntity;
import thaumcraft.api.aspects.aspectlists.AspectList;
import thaumcraft.api.aspects.aspectlists.unmodifiable.UnmodifiableSingleAspectListFromSupplier;
import thaumcraft.common.tiles.ThaumcraftBlockEntities;

import static com.linearity.opentc4.Consts.EssentiaTubeFilterBlockEntityTagAccessors.ASPECT_FILTER;

public class EssentiaTubeFilterBlockEntity
        extends EssentiaTubeBlockEntity
        implements IAspectFilterAccessibleBlockEntity,
        IAspectDisplayBlockEntity<Aspect>,
        UnmodifiableSingleAspectListFromSupplier.SingleAspectAndAmountSupplier<Aspect> {
    private @NotNull("null -> empty") Aspect filter = Aspects.EMPTY;
    public EssentiaTubeFilterBlockEntity(BlockEntityType<? extends EssentiaTubeFilterBlockEntity> blockEntityType, BlockPos blockPos, BlockState blockState) {
        super(blockEntityType, blockPos, blockState);
    }

    public EssentiaTubeFilterBlockEntity(BlockPos blockPos, BlockState blockState) {
        this(ThaumcraftBlockEntities.BlockEntityTypeInstances.ESSENTIA_TUBE_FILTER(),blockPos, blockState);
    }

    @Override
    public @NotNull Aspect getAspectFilter() {
        return filter;
    }

    @Override
    public boolean setAspectFilter(@NotNull Aspect aspectFilter) {
        this.filter = aspectFilter;
        return true;
    }

    @Override
    public void readCustomNBT(CompoundTag compoundTag) {
        super.readCustomNBT(compoundTag);
        this.filter = ASPECT_FILTER.readFromCompoundTag(compoundTag);
    }

    @Override
    public void writeCustomNBT(CompoundTag compoundTag) {
        super.writeCustomNBT(compoundTag);
        ASPECT_FILTER.writeToCompoundTag(compoundTag, this.filter);
    }

    @Override
    public int addEssentia(@NotNull Aspect aspect, int amount, @NotNull Direction fromDirection) {
        if (aspect != this.filter && !this.filter.isEmpty()){
            return 0;
        }
        return super.addEssentia(aspect, amount, fromDirection);
    }

    @Override
    public void setSuction(@NotNull Aspect aspect, int amount) {
        if (aspect != this.filter && !this.filter.isEmpty()){
            return;
        }
        super.setSuction(aspect, amount);
    }

    @Override
    public @NotNull Aspect getEssentiaType(@NotNull Direction face) {
        var defaultResult = super.getEssentiaType(face);
        if (defaultResult.isEmpty()){
            return this.filter;
        }
        return defaultResult;
    }

    @Override
    public @NotNull @UnmodifiableView AspectList<Aspect> getAspectsToDisplay() {
        return aspToDisplay;
    }
    private final UnmodifiableSingleAspectListFromSupplier<Aspect> aspToDisplay = new UnmodifiableSingleAspectListFromSupplier<>(
            this
    );

    @Override
    public Aspect getAspectAsSupplier() {
        return this.owningAspect.isEmpty()?this.filter:this.owningAspect;
    }

    @Override
    public int getAmountAsSupplier() {
        return this.owningAspect.isEmpty()?0:1;
    }
}
