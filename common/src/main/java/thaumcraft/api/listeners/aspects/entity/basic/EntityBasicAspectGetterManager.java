package thaumcraft.api.listeners.aspects.entity.basic;

import com.linearity.opentc4.utils.collectionlike.ListenerManager;
import net.minecraft.world.entity.Entity;
import org.jetbrains.annotations.Unmodifiable;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.aspectlists.AspectList;
import thaumcraft.api.aspects.aspectlists.unmodifiable.UnmodifiableAspectList;
import thaumcraft.api.aspects.aspectlists.unmodifiable.UnmodifiableAspectView;
import thaumcraft.api.aspects.aspectlists.baseimpl.HashAspectList;

public class EntityBasicAspectGetterManager {

    public static final ListenerManager<EntityBasicAspectGetter> ENTITY_BASIC_ASPECT_GETTERS = new ListenerManager<>();
    static {
        for (var e:EntityBasicAspectGetters.values()){
            ENTITY_BASIC_ASPECT_GETTERS.registerListener(e.listener);
        }
    }
    //TODO:[maybe wont finished]Entity bonus aspects
    public static @Unmodifiable UnmodifiableAspectList<Aspect> getAspectsForEntity(Entity entity){
        var result = UnmodifiableAspectList.of();
        for (var getter:ENTITY_BASIC_ASPECT_GETTERS.getListeners()){
            result = getter.onGetBasicAspect(entity,result);
        }
        return result;
    }
}
