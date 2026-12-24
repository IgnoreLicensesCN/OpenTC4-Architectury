package thaumcraft.common.items.misc;

import net.minecraft.client.Minecraft;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.level.Level;
import thaumcraft.client.gui.thaumonomicon.ThaumonomiconScreen;
import thaumcraft.common.ThaumcraftSounds;

public class ThaumonomiconItem extends Item {
    public ThaumonomiconItem(Properties properties) {
        super(properties);
    }
    public ThaumonomiconItem() {
        this(new Properties().stacksTo(1).rarity(Rarity.UNCOMMON));
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand interactionHand) {
        if (level.isClientSide) {
            //TODO:Thaumonomicon GUI(maybe you can open it in some other ways?)
            Minecraft.getInstance().setScreen(
                    new ThaumonomiconScreen()
            );
        }
        level.playSound(null,player.blockPosition(), ThaumcraftSounds.PAGE,player.getSoundSource(),1.0F,1.0F);
        return new InteractionResultHolder<>(InteractionResult.SUCCESS, new ItemStack(this));
    }
}
