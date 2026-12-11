package thaumcraft.common.items.equipment.specialtool;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.item.ArrowItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Unmodifiable;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.aspectlists.AspectList;
import thaumcraft.api.aspects.aspectlists.unmodifiable.UnmodifiableAspectList;
import thaumcraft.api.listeners.aspects.item.bonus.IBonusAspectOwnerItem;
import thaumcraft.common.entities.projectile.AspectArrowEntity;

public abstract class AspectArrowItem extends ArrowItem implements IBonusAspectOwnerItem<Aspect> {
    public final Aspect owningAspect;
    public AspectArrowItem(Properties properties,Aspect owningAspect) {
        super(properties);
        this.owningAspect = owningAspect;
    }

    @Override
    public @Unmodifiable @NotNull AspectList<Aspect> opentc4$getOwningBonusAspects(ItemStack stack) {
        return UnmodifiableAspectList.of(owningAspect);
    }

    @Override
    public @NotNull AbstractArrow createArrow(Level level, ItemStack itemStack, LivingEntity livingEntity) {
        return new AspectArrowEntity(level, owningAspect);
    }
}
