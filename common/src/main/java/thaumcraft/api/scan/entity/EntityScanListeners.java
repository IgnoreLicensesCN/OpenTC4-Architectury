package thaumcraft.api.scan.entity;

import io.wispforest.accessories.api.AccessoriesCapability;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import thaumcraft.api.listeners.aspects.entity.basic.EntityBasicAspectGetters;
import thaumcraft.api.scan.ScanManager;
import thaumcraft.api.scan.ScanThingsResult;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import static thaumcraft.api.listeners.aspects.entity.basic.EntityBasicAspectGetters.getSafeStringForResourceLocation;
import static thaumcraft.api.scan.ThaumcraftScannedTypes.ENTITY;
import static thaumcraft.api.scan.ThaumcraftScannedTypes.PLAYER;


public enum EntityScanListeners {
    NORMAL_ENTITY_SCAN(
            new EntityScanListener(0) {
                @Override
                public void onEntityScan(EntityScanContext context) {
                    normalEntityScan(context);
                }
            }
    ),
    EQUIPMENT_SCAN(
            new EntityScanListener(100) {
                @Override
                public void onEntityScan(EntityScanContext context) {
                    equipmentScan(context);
                }
            }
    );

    public static void equipmentScan(EntityScanContext context) {
        var entity = context.entity;
        if (entity instanceof LivingEntity livingEntity && context.recursive) {
            {
                var mainHand = livingEntity.getMainHandItem();
                if (!mainHand.isEmpty()) {
                    context.scanThingsResultList.addAll(ScanManager.onScanItemStack(
                            context.livingScanning,
                            mainHand
                    ));
                }
            }
            {
                var offHand = livingEntity.getOffhandItem();
                if (!offHand.isEmpty()) {
                    context.scanThingsResultList.addAll(ScanManager.onScanItemStack(
                            context.livingScanning,
                            offHand
                    ));
                }
            }
            {
                for (var equipment : livingEntity.getArmorSlots()) {
                    if (!equipment.isEmpty()) {
                        context.scanThingsResultList.addAll(ScanManager.onScanItemStack(
                                context.livingScanning,
                                equipment
                        ));
                    }
                }
                var accessoriesCapability = AccessoriesCapability.get(livingEntity);
                if (accessoriesCapability != null) {
                    for (var slotRef : accessoriesCapability.getAllEquipped()) {
                        var accStack = slotRef.stack();
                        if (!accStack.isEmpty()) {
                            context.scanThingsResultList.addAll(ScanManager.onScanItemStack(
                                    context.livingScanning,
                                    accStack
                            ));
                        }
                    }
                }
            }
        }
    }

    public static void normalEntityScan(EntityScanContext context) {
        if (context.entity instanceof ItemEntity itemEntity && context.recursive) {
            var stack = itemEntity.getItem();
            if (!stack.isEmpty()) {
                context.scanThingsResultList.addAll(ScanManager.onScanItemStack(
                        context.livingScanning,
                        stack
                ));
            }
            return;
        }
//        OpenTC4.LOGGER.warn("scanning entity" + context);
        if (context.entity instanceof Player playerBeingScanned) {
            scanPlayer(playerBeingScanned, context);
            return;
        }
        var entityType = context.entity.getType();
        var entityBasicAspects = EntityBasicAspectGetters.getBasicAspectsForEntityType(entityType);
        context.scanThingsResultList.add(
                new ScanThingsResult(
                        ENTITY,
                        context.entity.getType().arch$registryName(),
                        entityBasicAspects,
                        List.of(context.entity.getName())
                )
        );
    }

    public final EntityScanListener listener;

    EntityScanListeners(EntityScanListener listener) {
        this.listener = listener;
    }

    private static final Map<String, ResourceLocation> playerScannedCache =
            new ConcurrentHashMap<>();

    public static void scanPlayer(Player playerBeingScanned, EntityScanContext context) {
//        OpenTC4.LOGGER.warn("scanning player" + context);
        var playerName =
                getSafeStringForResourceLocation(playerBeingScanned.getGameProfile().getName());
        context.scanThingsResultList.add(
                new ScanThingsResult(
                        PLAYER,
                        playerScannedCache.computeIfAbsent(
                                playerName,
                                name -> new ResourceLocation("pn", name)
                        ),
                        EntityBasicAspectGetters.getAspectsForPlayer(playerBeingScanned),
                        List.of(playerBeingScanned.getDisplayName())
                )
        );
    }
}
