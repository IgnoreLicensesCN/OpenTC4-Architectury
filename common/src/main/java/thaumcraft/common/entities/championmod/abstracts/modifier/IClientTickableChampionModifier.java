package thaumcraft.common.entities.championmod.abstracts.modifier;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.world.entity.LivingEntity;

@Environment(EnvType.CLIENT)
public interface IClientTickableChampionModifier {
    void opentc4$onClientTick(LivingEntity living);
}
