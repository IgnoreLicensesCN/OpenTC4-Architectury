package thaumcraft.common.lib.network;

import com.linearity.opentc4.mixinattachments.IObjectCacheableFakeFieldOwner;
import net.minecraft.server.level.ServerPlayer;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;

import static com.linearity.opentc4.mixinattachments.IObjectCacheableFakeFieldOwner.opentc4$getOrCreateCachedObjectFrom;

//TODO:[maybe wont finished]reduce packets with this
public abstract class ThaumcraftSendNextTickS2CMessage<M extends ThaumcraftSendNextTickS2CMessage<M>> extends ThaumcraftBaseS2CMessage /*implements IMessageCollapser<M>*/{
    protected abstract IMessageCollapser<M> getMessageCollapser();

    public static class SendToNextTickMessagesFakeField implements IObjectCacheableFakeFieldOwner.FakeFieldAttachable<ServerPlayer>{
        protected final Map<Class<? extends ThaumcraftSendNextTickS2CMessage<?>>, List<? extends ThaumcraftSendNextTickS2CMessage<?>>> messagesMayCollapse = new IdentityHashMap<>();
        public void collapseMessages(){
            for (var messagesEntry: messagesMayCollapse.entrySet()){
                List<? extends ThaumcraftSendNextTickS2CMessage> messages = messagesEntry.getValue();
                if (!messages.isEmpty()){
                    var collapsed = collapseMessageList(messages);
                    if (collapsed == null) continue;
                    messages.clear();
                    messagesEntry.setValue(collapsed);
                }
            }
        }

        protected static @Nullable <T extends ThaumcraftSendNextTickS2CMessage<T>> List<T> collapseMessageList(List<T> messages) {
            var iterator = messages.iterator();
            if (!iterator.hasNext()){
                return null;
            }
            List<T> collapsed = new ArrayList<>();
            T prevMessage = null;
            while (iterator.hasNext()){
                var currentMessage = iterator.next();
                if (prevMessage == null){
                    prevMessage = currentMessage;
                    continue;
                }
                var collapser = prevMessage.getMessageCollapser();
                if (collapser.canCollapseMessage(prevMessage,currentMessage)){
                    prevMessage = collapser.collapseMessage(prevMessage,currentMessage);
                } else {
                    collapsed.add(prevMessage);
                    prevMessage = currentMessage;
                }
            }
            if (prevMessage != null){
                collapsed.add(prevMessage);
            }
            return collapsed;
        }

        public <T extends ThaumcraftSendNextTickS2CMessage<?>> void addMessage(T msg){
            List<T> msgs = (List<T>) messagesMayCollapse.computeIfAbsent(
                    (Class<T>)msg.getClass(),
                    (clz) -> new ArrayList<T>());
            msgs.add(msg);
        }
        public void sendMessage(ServerPlayer player){
            for (var msgs:messagesMayCollapse.values()){
                for (var msg:msgs){
                    msg.sendTo(player);
                }
            }
            messagesMayCollapse.clear();
        }
    }
    @Override
    public void opentc4$sendTo(ServerPlayer player) {
        opentc4$getOrCreateCachedObjectFrom(player,SendToNextTickMessagesFakeField.class,SendToNextTickMessagesFakeField::new).addMessage(this);//schedule
    }

}
