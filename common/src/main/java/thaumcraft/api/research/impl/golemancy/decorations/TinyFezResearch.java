package thaumcraft.api.research.impl.golemancy.decorations;

import com.linearity.opentc4.OpenTC4;
import com.linearity.opentc4.utils.CacheInstanceSupplier;
import dev.architectury.extensions.injected.InjectedRegistryEntryExtension;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.Unmodifiable;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.Aspects;
import thaumcraft.api.aspects.aspectlists.AspectList;
import thaumcraft.api.aspects.aspectlists.unmodifiable.UnmodifiableAspectList;
import thaumcraft.api.research.implexample.AspectUnlockableResearchWithParentsWithWarpAndTriggers;
import thaumcraft.common.lib.resourcelocations.ResearchItemResourceLocation;

import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

import static net.minecraft.tags.ItemTags.WOOL;
import static thaumcraft.api.research.ThaumcraftResearches.*;

public final class TinyFezResearch extends AspectUnlockableResearchWithParentsWithWarpAndTriggers {
    public static final CacheInstanceSupplier<Set<ResourceLocation>> WOOLS_SUPPLIER = new CacheInstanceSupplier<>(() -> BuiltInRegistries.ITEM.stream().filter(i -> i.getDefaultInstance().is(WOOL)).map(InjectedRegistryEntryExtension::arch$registryName).filter(Objects::nonNull).collect(Collectors.toUnmodifiableSet()));
    public static final ResearchItemResourceLocation ID = ResearchItemResourceLocation.of(OpenTC4.MOD_ID,"tiny_fez");
    public TinyFezResearch() {
        super(ID,GIVEN_ASPECTS, List.of(),0,
                Set::of,
                () -> Set.of(Aspects.CLOTH),
                WOOLS_SUPPLIER
        );
    }

    private static final @Unmodifiable AspectList<Aspect> GIVEN_ASPECTS = UnmodifiableAspectList.of(Aspects.CLOTH, 2, Aspects.ENERGY, 1, Aspects.GREED, 1);
}
