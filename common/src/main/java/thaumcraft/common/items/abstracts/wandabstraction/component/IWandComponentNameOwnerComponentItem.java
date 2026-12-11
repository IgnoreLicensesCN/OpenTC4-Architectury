package thaumcraft.common.items.abstracts.wandabstraction.component;

import com.linearity.annotations.InterfaceShouldAttachTo;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;

@InterfaceShouldAttachTo(Item.class)
public interface IWandComponentNameOwnerComponentItem {

    default Component getComponentName() {
        var item = (Item)this;
        return item.getName(item.getDefaultInstance());
    }
}
