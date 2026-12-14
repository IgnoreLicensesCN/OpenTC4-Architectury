package thaumcraft.common.items.displayhelper;

import com.linearity.annotations.JEILikeOnly;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import org.apache.commons.lang3.StringUtils;
import org.jetbrains.annotations.Nullable;
import thaumcraft.api.aspects.Aspect;

import java.util.List;

//sorry guys i'm lazy in rendering(in some cases) so i made this--i want mojang help me rendering.
@JEILikeOnly //oh i can put icon into "textures/gui" just need to tell atlases
public class AspectItem extends Item {
    public final Aspect aspect;
    public AspectItem(Properties properties,Aspect aspect) {
        super(properties);
        this.aspect = aspect;
    }
    public AspectItem(Aspect aspect) {
        this(new Item.Properties(),aspect);
    }

    @Override
    public Component getName(ItemStack itemStack) {
        return aspect.getLatinNameColoredFor(null);
    }

    @Override
    public void appendHoverText(ItemStack itemStack, @Nullable Level level, List<Component> list, TooltipFlag tooltipFlag) {
        super.appendHoverText(itemStack, level, list, tooltipFlag);
        list.add(aspect.getNameFor(null));
    }

}
