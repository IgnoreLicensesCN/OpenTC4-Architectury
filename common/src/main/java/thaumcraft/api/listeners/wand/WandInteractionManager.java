package thaumcraft.api.listeners.wand;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

public class WandInteractionManager {

    public static boolean/*triggered*/ tryTriggerEventForInteractAtBlockPos(Level level, ItemStack wand, @Nullable LivingEntity wandUser, BlockPos pos, Direction side){
        for (var l:WandInteractAtBlockPosEvent.WAND_INTERACT_BLOCK_POS_EVENTS.getListeners()){
            if (l.tryTriggerEventAt(level,wand,wandUser,pos,side)){
                return true;
            }
        }
        return false;
    }
    public static void init(){
        WandInteractAtBlockPosEvent.init();
    }
}
