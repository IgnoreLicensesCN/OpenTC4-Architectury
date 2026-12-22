package thaumcraft.api.scan;

import com.linearity.opentc4.OpenTC4;
import thaumcraft.common.lib.resourcelocations.ScannedTypeResourceLocation;

public class ThaumcraftScannedTypes {
    public static final ScannedTypeResourceLocation ITEM = ScannedTypeResourceLocation.of(OpenTC4.MOD_ID,"item");
    public static final ScannedTypeResourceLocation BLOCK = ScannedTypeResourceLocation.of(OpenTC4.MOD_ID,"block");
    public static final ScannedTypeResourceLocation FLUID = ScannedTypeResourceLocation.of(OpenTC4.MOD_ID,"fluid");
    public static final ScannedTypeResourceLocation ENTITY = ScannedTypeResourceLocation.of(OpenTC4.MOD_ID,"entity");
    public static final ScannedTypeResourceLocation AURA_NODE = ScannedTypeResourceLocation.of(OpenTC4.MOD_ID,"aura_node");
    public static final ScannedTypeResourceLocation PLAYER = ScannedTypeResourceLocation.of(OpenTC4.MOD_ID,"player");
    public static final ScannedTypeResourceLocation ENCHANTMENT = ScannedTypeResourceLocation.of(OpenTC4.MOD_ID,"enchantment");
}
