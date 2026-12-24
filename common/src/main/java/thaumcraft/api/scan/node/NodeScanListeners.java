package thaumcraft.api.scan.node;

import it.unimi.dsi.fastutil.objects.ObjectIntBiConsumer;
import lombok.AllArgsConstructor;
import net.minecraft.network.chat.Component;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.aspectlists.AspectList;
import thaumcraft.api.aspects.aspectlists.baseimpl.HashAspectList;
import thaumcraft.api.nodes.NodeInfo;
import thaumcraft.api.nodes.modifiers.NodeModifiers;
import thaumcraft.api.nodes.types.NodeTypes;
import thaumcraft.api.scan.ScanThingsResult;

import java.util.ArrayList;
import java.util.List;

import static thaumcraft.api.scan.ThaumcraftScannedTypes.AURA_NODE;

@AllArgsConstructor
public enum NodeScanListeners {
    COMMON(new NodeScanListener(100) {
        @Override
        public void onScanAuraNode(NodeScanContext ctx) {
            NodeScanListeners.onScanAuraNode(ctx);
        }
    })
    ;
    public final NodeScanListener listener;

    public static AspectList<Aspect> getNodeScanAspectsForNodeInfo(NodeInfo info){
        var nodeBase = info.nodeAspectsBase;
        AspectList<Aspect> result = new HashAspectList<>();
        for (var pair:nodeBase){
            var aspect = pair.left();
            var amount = pair.rightInt();
            result.mergeWithHighest(aspect, Math.max(4, amount / 10));
        }
        info.nodeType.getScanAdditionalAspects().forEach((ObjectIntBiConsumer<Aspect>) result::mergeWithHighest);
        return result;
    }
    public static void onScanAuraNode(NodeScanContext ctx){
        List<Component> displayInfo = new ArrayList<>();
        var nodeInfo = ctx.nodeInfo;
        if (nodeInfo.nodeType != NodeTypes.EMPTY){
            displayInfo.add(nodeInfo.nodeType.getNodeTypeName());
        }
        if (nodeInfo.nodeModifier != NodeModifiers.EMPTY){
            displayInfo.add(nodeInfo.nodeModifier.getNodeModifierName());
        }
        displayInfo.add(nodeInfo.nodeAspectsBase.getAspectsToDisplay());
        displayInfo.add(nodeInfo.nodeAspects.getAspectsToDisplay());
        ctx.scanThingsResultList.add(
                new ScanThingsResult(
                        AURA_NODE,
                        nodeInfo.nodeId,
                        getNodeScanAspectsForNodeInfo(ctx.nodeInfo),
                        displayInfo
                )
        );
    }
}
