package thaumcraft.common.items.equipment.specialtool;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.item.ArrowItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;
import thaumcraft.api.aspects.Aspects;
import thaumcraft.common.entities.projectile.AspectArrowEntity;

//TODO:[maybe wont finished]dispense behavior
public class EarthArrowItem extends AspectArrowItem {
    public EarthArrowItem(Properties properties) {
        super(properties, Aspects.EARTH);
    }
    public EarthArrowItem() {
        this(new Properties());
    }
}
