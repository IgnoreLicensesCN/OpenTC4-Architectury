package thaumcraft.api.scan.itemstack;

import com.linearity.opentc4.OpenTC4;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import thaumcraft.api.aspects.aspectlists.unmodifiable.UnmodifiableAspectList;
import thaumcraft.api.listeners.aspects.item.basic.getters.ItemBasicAspectGetter;
import thaumcraft.api.nodes.INodeInfoProviderItem;
import thaumcraft.api.scan.ScanManager;
import thaumcraft.api.scan.ScanThingsResult;
import thaumcraft.api.scan.block.BlockPosScanContext;
import thaumcraft.common.blocks.ThaumcraftBlocks;
import thaumcraft.common.items.ThaumcraftItems;

import java.util.List;

import static thaumcraft.api.listeners.aspects.item.bonus.consts.HelperConsts.ENCHANTMENT_ASPECT_MAP;
import static thaumcraft.api.scan.ThaumcraftScannedTypes.ENCHANTMENT;
import static thaumcraft.api.scan.ThaumcraftScannedTypes.ITEM;

public enum ItemStackScanListeners {
    SCAN_ITEM_COMMON(new ItemStackScanListener(0) {
        @Override
        public void onItemStackScan(ItemStackScanContext context) {
            scanItemCommon(context);
        }
    }),
    SCAN_ITEM_ENCHANTMENT(new ItemStackScanListener(100) {
        @Override
        public void onItemStackScan(ItemStackScanContext context) {
            scanEnchantments(context);
        }
    }),
    SCAN_NODE_INFO_PROVIDER(new ItemStackScanListener(200) {
        @Override
        public void onItemStackScan(ItemStackScanContext context) {
            scanNodeInfoProvider(context);
        }
    }),
    SCAN_MIRROR(new ItemStackScanListener(300) {
        @Override
        public void onItemStackScan(ItemStackScanContext context) {
            mirrorScan(context);
        }
    })
    ;

    public static void mirrorScan(ItemStackScanContext context) {
        var stack = context.stack;
        if (stack.is(ThaumcraftItems.ItemTags.REFLECTS_SELF)){
            context.scanThingsResultList.addAll(ScanManager.onScanEntity(context.livingScanning,context.livingScanning,false));
        }
    }

    public static final boolean LOG_SCANNING_NULL_ITEM = false;
    public static void scanItemCommon(ItemStackScanContext context) {
        ItemStack stack = context.stack;
        var item = stack.getItem();
        var itemID = item.arch$registryName();
        if (itemID == null) {
            if (LOG_SCANNING_NULL_ITEM) {
                OpenTC4.LOGGER.warn(
                        "trying to scanning null item,ctx:" + context
                );
            }
            return;
        }
        context.scanThingsResultList.add(
                new ScanThingsResult(
                        ITEM,
                        itemID,
                        ItemBasicAspectGetter.getBasicAspects(item,context.livingScanning.level().isClientSide),
                        List.of(stack.getDisplayName())
                )
        );
    }

    public static void scanNodeInfoProvider(ItemStackScanContext context) {
        var item = context.stack.getItem();
        if (item instanceof INodeInfoProviderItem provider){
            var nodeInfo = provider.getNodeInfo(context.stack);
            context.scanThingsResultList.addAll(ScanManager.onScanAuraNode(context.livingScanning,nodeInfo));
        }
    }

    public static void scanEnchantments(ItemStackScanContext ctx){
        var stack = ctx.stack;
        if (!stack.hasTag()){
            return;
        }
        var enchs = EnchantmentHelper.getEnchantments(stack);
        if (enchs.isEmpty()){
            return;
        }
        for (var entry:enchs.entrySet()){
            var ench = entry.getKey();
            var amount = entry.getValue();
            var oneLevelAspect = ENCHANTMENT_ASPECT_MAP.getOrDefault(ench,UnmodifiableAspectList.empty());
            ctx.scanThingsResultList.add(new ScanThingsResult(
                    ENCHANTMENT,
                    BuiltInRegistries.ENCHANTMENT.getKey(ench),
                    oneLevelAspect.multiplyAsNew(amount),
                    List.of(ench.getFullname(amount))
            ));
        }
    }

    public final ItemStackScanListener listener;
    ItemStackScanListeners(ItemStackScanListener listener){
        this.listener = listener;
    }
}
