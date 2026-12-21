package com.linearity.opentc4.utils.blocksearch;

import it.unimi.dsi.fastutil.ints.IntArrayList;
import net.minecraft.core.BlockPos;

public class BlockPosListWithWeight {
    private final IntArrayList xCoords = new IntArrayList();
    private final IntArrayList zCoords = new IntArrayList();
    private final IntArrayList yCoords = new IntArrayList();
    private final IntArrayList weights = new IntArrayList();
    public int size() {
        return xCoords.size();
    }

    public boolean isEmpty() {
        return xCoords.isEmpty();
    }

    public void clear() {
        xCoords.clear();
        yCoords.clear();
        zCoords.clear();
        weights.clear();
    }

    public void add(int x, int y, int z,int weight) {
        xCoords.add(x);
        yCoords.add(y);
        zCoords.add(z);
        weights.add(weight);
    }


    public void add(BlockPos pos,int weight) {
        xCoords.add(pos.getX());
        yCoords.add(pos.getY());
        zCoords.add(pos.getZ());
        weights.add(weight);
    }

    public int/*weight*/ removeLast(BlockPos.MutableBlockPos receiver) {
        int x = xCoords.removeInt(xCoords.size() - 1);
        int y = yCoords.removeInt(yCoords.size() - 1);
        int z = zCoords.removeInt(zCoords.size() - 1);
        receiver.set(x, y, z);
        return weights.removeInt(weights.size() - 1);
    }
    public int/*weight*/ get(BlockPos.MutableBlockPos receiver, int index) {
        int x = xCoords.getInt(index);
        int y = yCoords.getInt(index);
        int z = zCoords.getInt(index);
        receiver.set(x, y, z);
        return weights.getInt(index);
    }

    public void sortByWeight() {
        it.unimi.dsi.fastutil.Arrays.quickSort(0, xCoords.size(),
                (a, b) -> Integer.compare(weights.getInt(a), weights.getInt(b)),
                (a, b) -> {
                    swap(xCoords, a, b);
                    swap(yCoords, a, b);
                    swap(zCoords, a, b);
                    swap(weights, a, b);
                }
        );
    }
    public void sortByWeightReversed() {
        it.unimi.dsi.fastutil.Arrays.quickSort(0, xCoords.size(),
                (a, b) -> Integer.compare(weights.getInt(b), weights.getInt(a)),
                (a, b) -> {
                    swap(xCoords, a, b);
                    swap(yCoords, a, b);
                    swap(zCoords, a, b);
                    swap(weights, a, b);
                }
        );
    }

    private static void swap(IntArrayList list, int i, int j) {
        int tmp = list.getInt(i);
        list.set(i, list.getInt(j));
        list.set(j, tmp);
    }

    @Override
    public String toString() {

        StringBuilder sb = new StringBuilder();
        sb.append("BlockPosListWithWeight{");
        for (int i = 0; i < xCoords.size(); i++) {
            sb.append("[").append(xCoords.getInt(i)).append(",").append(yCoords.getInt(i)).append(",").append(zCoords.getInt(i)).append(",").append(weights.getInt(i)).append("]");
        }
        sb.append("}");
        return sb.toString();
    }
}
