package thaumcraft.api.scan;

import com.linearity.opentc4.OpenTC4;
import thaumcraft.common.lib.resourcelocations.ScannedTypeResourceLocation;

public class ThaumcraftScannedTypes {
    public static final ScannedTypeResourceLocation ITEM = ScannedTypeResourceLocation.of(OpenTC4.MOD_ID,"item");
    public static final ScannedTypeResourceLocation BLOCK = ScannedTypeResourceLocation.of(OpenTC4.MOD_ID,"block");
    public static final ScannedTypeResourceLocation ENTITY = ScannedTypeResourceLocation.of(OpenTC4.MOD_ID,"entity");
    public static final ScannedTypeResourceLocation VIS_NODE = ScannedTypeResourceLocation.of(OpenTC4.MOD_ID,"vis_node");
    public static final ScannedTypeResourceLocation PLAYER = ScannedTypeResourceLocation.of(OpenTC4.MOD_ID,"player");
}
