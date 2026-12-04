package thaumcraft.common.items.misc;

import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.*;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.material.Fluid;
import org.jetbrains.annotations.Nullable;
import thaumcraft.api.IWarpingGear;
import thaumcraft.common.blocks.liquid.ThaumcraftFluids;

import java.util.List;

public class DeathFluidBucketItem extends BucketItem implements IWarpingGear {
    public DeathFluidBucketItem(Fluid fluid, Properties properties) {
        super(fluid, properties);
    }
    public DeathFluidBucketItem() {
        super(ThaumcraftFluids.ThaumcraftFluidInstances.DEATH_FLUID(), new Item.Properties().craftRemainder(
                Items.BUCKET).stacksTo(1));
    }

    @Override
    public int getWarp(ItemStack itemstack, @Nullable Entity entityEquipped) {
        return 1;
    }

    
}
