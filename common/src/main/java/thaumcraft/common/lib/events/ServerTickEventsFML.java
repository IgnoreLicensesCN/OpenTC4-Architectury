package thaumcraft.common.lib.events;


//TODO:[maybe wont finished]exchange focus
public class ServerTickEventsFML {
//    public static Map<Integer, LinkedBlockingQueue<VirtualSwapper>> swapList = new HashMap<>();
//
//    private void tickBlockSwap(Level world) {
//        int dim = world.dimension();
//        LinkedBlockingQueue<VirtualSwapper> queue = swapList.get(dim);
//        if (queue != null) {
//            boolean didSomething = false;
//
//            while (!didSomething) {
//                VirtualSwapper vs = queue.poll();
//                if (vs != null) {
//                    Block bi = world.getBlock(vs.x, vs.y, vs.z);
//                    int md = world.getBlockMetadata(vs.x, vs.y, vs.z);
//                    WandCastingItem wand = null;
//                    ItemFocusBasic focus = null;
//                    ItemStack focusStack = null;
//                    if (vs.player.inventory.getStackInSlot(vs.wand) != null
//                            && vs.player.inventory.getStackInSlot(vs.wand).getItem() instanceof WandCastingItem) {
//                        wand = (WandCastingItem) vs.player.inventory.getStackInSlot(vs.wand).getItem();
//                        focusStack = wand.getFocusItem(vs.player.inventory.getStackInSlot(vs.wand));
//                        focus = wand.getFocus(vs.player.inventory.getStackInSlot(vs.wand));
//                    }
//
//                    if (world.canMineBlock(vs.player, vs.x, vs.y, vs.z)
//                            && !vs.target.isItemEqual(new ItemStack(bi, 1, md))
//                            && wand != null
//                            && focus != null
//                            && !ForgeEventFactory.onPlayerInteract(vs.player, Action.RIGHT_CLICK_BLOCK, vs.x, vs.y, vs.z, 1, world).isCanceled()
//                            && wand.consumeAllCentiVis(
//                                    vs.player.inventory.getStackInSlot(vs.wand),
//                            vs.player,
//                            focus.getVisCost(focusStack), false, false)
//                    ) {
//                        int slot = InventoryUtils.isPlayerCarrying(vs.player, vs.target);
//                        if (vs.player.capabilities.isCreativeMode) {
//                            slot = 1;
//                        }
//
//                        if (vs.bSource == bi && vs.mSource == md && slot >= 0) {
//                            didSomething = true;
//                            if (!vs.player.capabilities.isCreativeMode) {
//                                int fortune = wand.getFocusTreasure(vs.player.inventory.getStackInSlot(vs.wand));
//                                boolean silk = wand.getFocus(vs.player.inventory.getStackInSlot(vs.wand)).isUpgradedWith(wand.getFocusItem(vs.player.inventory.getStackInSlot(vs.wand)), ThaumcraftFocusUpgradeTypes.SILKTOUCH);
//                                vs.player.inventory.decrStackSize(slot, 1);
//                                ArrayList<ItemStack> ret = new ArrayList<>();
//                                if (silk && bi.canSilkHarvest(world, vs.player, vs.x, vs.y, vs.z, md)) {
//                                    ItemStack itemstack = BlockUtils.createStackedBlock(bi, md);
//                                    if (itemstack != null) {
//                                        ret.add(itemstack);
//                                    }
//                                } else {
//                                    ret = bi.getDrops(world, vs.x, vs.y, vs.z, md, fortune);
//                                }
//
//                                if (!ret.isEmpty()) {
//                                    for (ItemStack is : ret) {
//                                        if (!vs.player.inventory.addItemStackToInventory(is)) {
//                                            world.spawnEntityInWorld(new EntityItem(world, (double) vs.x + (double) 0.5F, (double) vs.y + (double) 0.5F, (double) vs.z + (double) 0.5F, is));
//                                        }
//                                    }
//                                }
//
//                                wand.consumeAllCentiVis(vs.player.inventory.getStackInSlot(vs.wand), vs.player, focus.getVisCost(focusStack), true, false);
//                            }
//
//                            world.setBlock(vs.x, vs.y, vs.z, Block.getBlockFromItem(vs.target.getItem()), vs.target.getDamageValue(), 3);
//                            Block.getBlockFromItem(vs.target.getItem()).onBlockPlacedBy(world, vs.x, vs.y, vs.z, vs.player, vs.target);
//                            PacketHandler.INSTANCE.sendToAllAround(new PacketFXBlockSparkleS2C(vs.x, vs.y, vs.z, 12632319), new NetworkRegistry.TargetPoint(world.dimension(), vs.x, vs.y, vs.z, 32.0F));
//                            world.playAuxSFX(2001, vs.x, vs.y, vs.z, Block.getIdFromBlock(vs.bSource) + (vs.mSource << 12));
//                            if (vs.lifespan > 0) {
//                                for (int xx = -1; xx <= 1; ++xx) {
//                                    for (int yy = -1; yy <= 1; ++yy) {
//                                        for (int zz = -1; zz <= 1; ++zz) {
//                                            if ((xx != 0 || yy != 0 || zz != 0) && world.getBlock(vs.x + xx, vs.y + yy, vs.z + zz) == vs.bSource && world.getBlockMetadata(vs.x + xx, vs.y + yy, vs.z + zz) == vs.mSource && BlockUtils.isBlockExposed(world, vs.x + xx, vs.y + yy, vs.z + zz)) {
//                                                queue.offer(new VirtualSwapper(vs.x + xx, vs.y + yy, vs.z + zz, vs.bSource, vs.mSource, vs.target, vs.lifespan - 1, vs.player, vs.wand));
//                                            }
//                                        }
//                                    }
//                                }
//                            }
//                        }
//                    }
//                } else {
//                    didSomething = true;
//                }
//            }
//
//            swapList.put(dim, queue);
//        }
//
//    }

//    public static void addSwapper(Level world, int x, int y, int z, Block bs, int ms, ItemStack target, int life, Player player, int wand) {
//        int dim = world.dimension();
//        if (bs != Blocks.air && !(bs.getBlockHardness(world, x, y, z) < 0.0F) && !target.isItemEqual(new ItemStack(bs, 1, ms))) {
//            LinkedBlockingQueue<VirtualSwapper> queue = swapList.get(dim);
//            if (queue == null) {
//                swapList.put(dim, new LinkedBlockingQueue<>());
//                queue = swapList.get(dim);
//            }
//
//            queue.offer(new VirtualSwapper(x, y, z, bs, ms, target, life, player, wand));
//            world.playSoundAtEntity(player, "thaumcraft:wand", 0.25F, 1.0F);
//            swapList.put(dim, queue);
//        }
//    }
//
//    public static class VirtualSwapper {
//        int lifespan = 0;
//        int x = 0;
//        int y = 0;
//        int z = 0;
//        Block bSource;
//        int mSource = 0;
//        ItemStack target;
//        int wand = 0;
//        Player player = null;
//
//        VirtualSwapper(int x, int y, int z, Block bs, int ms, ItemStack t, int life, Player p, int wand) {
//            this.x = x;
//            this.y = y;
//            this.z = z;
//            this.bSource = bs;
//            this.mSource = ms;
//            this.target = t;
//            this.lifespan = life;
//            this.player = p;
//            this.wand = wand;
//        }
//    }
//
//    public static class RestorableWardedBlock {
//        int x = 0;
//        int y = 0;
//        int z = 0;
//        Block bi;
//        int md = 0;
//        CompoundTag nbt = null;
//
//        RestorableWardedBlock(Level world, int x, int y, int z) {
//            this.x = x;
//            this.y = y;
//            this.z = z;
//            this.bi = world.getBlock(x, y, z);
//            this.md = world.getBlockMetadata(x, y, z);
//            BlockEntity te = world.getBlockEntity(x, y, z);
//            if (te != null) {
//                this.nbt = new CompoundTag();
//                te.saveAdditional(this.nbt);
//            }
//
//        }
//    }
}
