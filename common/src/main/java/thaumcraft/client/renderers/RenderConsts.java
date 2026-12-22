package thaumcraft.client.renderers;

import com.mojang.math.Axis;
import net.minecraft.util.Mth;
import org.joml.Quaternionf;

public class RenderConsts {
    public static final Quaternionf ROT_X90 = Axis.XP.rotationDegrees(90);
    public static final Quaternionf ROT_Z90 = Axis.ZP.rotationDegrees(90);
    public static final Quaternionf ROT_Z30 = Axis.ZP.rotationDegrees(30);
    public static final float DEG_45_RAD = 45.0F * Mth.DEG_TO_RAD;
    public static final float DEG_35_RAD = 35.0F * Mth.DEG_TO_RAD;
    public static final float DEG_36_RAD = 36.0F * Mth.DEG_TO_RAD;
    public static final float DEG_90_RAD = 90f* Mth.DEG_TO_RAD;
    public static final float DEG_180_RAD = 180f* Mth.DEG_TO_RAD;
    public static final float DEG_N90_RAD = -90f* Mth.DEG_TO_RAD;
}
