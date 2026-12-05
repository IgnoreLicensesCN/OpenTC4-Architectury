package thaumcraft.common.lib.network;

public interface IMessageCollapser<MessageClass> {
    boolean canCollapseMessage(MessageClass a, MessageClass b);
    MessageClass collapseMessage(MessageClass a, MessageClass b);
}
