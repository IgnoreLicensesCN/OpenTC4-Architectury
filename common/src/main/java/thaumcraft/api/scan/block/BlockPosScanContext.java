package thaumcraft.api.scan.block;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.block.state.BlockState;
import thaumcraft.api.scan.ScanThingsResult;

import java.util.ArrayList;
import java.util.List;

public class BlockPosScanContext {
    public final LivingEntity livingScanning;
    public final BlockState bState;
    public final BlockPos pos;
    public final List<ScanThingsResult> scanThingsResults = new ArrayList<>();

    protected BlockPosScanContext(LivingEntity livingScanning, BlockState bState, BlockPos pos) {
        this.livingScanning = livingScanning;
        this.bState = bState;
        this.pos = pos;
    }

}
