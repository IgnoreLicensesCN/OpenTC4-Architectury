package thaumcraft.api.scan;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.LivingEntity;
import thaumcraft.api.research.impl.eldritch.PrimePearlResearch;
import thaumcraft.common.lib.network.playerdata.updatedata.PacketResearchCompleteS2C;

import java.util.function.Consumer;

public class ScanEvents {
    public static final Consumer<LivingEntity> LIVING_SCANNED_PRIME_PEARL_EVENT = (living) -> {
        if (living instanceof ServerPlayer serverPlayer) {
            new PacketResearchCompleteS2C(PrimePearlResearch.ID).opentc4$sendTo(
                    serverPlayer);
        }
    };
}
