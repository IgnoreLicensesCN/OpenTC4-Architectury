package thaumcraft.common.blocks;


@Deprecated(forRemoval = true)
public class BlockStoneDeviceItem /*extends ItemBlock*/ {
//   public BlockStoneDeviceItem(Block par1) {
//      super(par1);
//      this.setMaxDamage(0);
//      this.setHasSubtypes(true);
//   }
//
//   public int getMetadata(int par1) {
//      return par1;
//   }
//
//   public String getUnlocalizedName(ItemStack par1ItemStack) {
//      return super.getUnlocalizedName() + "." + par1ItemStack.getItemDamage();
//   }
//
//   public boolean placeBlockAt(ItemStack stack, Player player, World world, int x, int y, int z, int side, float hitX, float hitY, float hitZ, int metadata) {
//      boolean ret = super.placeBlockAt(stack, player, world, x, y, z, side, hitX, hitY, hitZ, metadata);
//      if (metadata == 14) {
//         TileFluxScrubber tile = (TileFluxScrubber)world.getTileEntity(x, y, z);
//         if (tile instanceof TileFluxScrubber) {
//            tile.facing = Direction.getOrientation(side).getOpposite();
//            tile.markDirty();
//            world.markBlockForUpdate(x, y, x);
//         }
//      }
//
//      return ret;
//   }
}
