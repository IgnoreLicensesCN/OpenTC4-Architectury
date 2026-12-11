package thaumcraft.common.items.equipment.specialtool;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.item.ArrowItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;
import thaumcraft.api.aspects.Aspects;
import thaumcraft.common.entities.projectile.AspectArrowEntity;

public class OrderArrowItem extends AspectArrowItem {
    public OrderArrowItem(Properties properties) {
        super(properties, Aspects.ORDER);
    }
    public OrderArrowItem() {
        this(new Properties());
    }
}
