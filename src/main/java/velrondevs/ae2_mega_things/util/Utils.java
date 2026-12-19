package velrondevs.ae2_mega_things.util;

import velrondevs.ae2_mega_things.item.AbstractDISKDrive;
import velrondevs.ae2_mega_things.storage.AE2MTDISKCellHandler;

import velrondevs.ae2things.item.DISKDrive;
import velrondevs.ae2things.storage.DISKCellHandler;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.ItemLike;

import appeng.api.stacks.AEItemKey;
import appeng.api.storage.cells.IBasicCellItem;
import appeng.api.storage.cells.StorageCell;
import appeng.me.cells.BasicCellHandler;

public final class Utils {

    private Utils() {
    }

    public static boolean isCellNestingPrevented(AEItemKey cell) {
        var stack = cell.toStack();
        if (cell.getItem() instanceof IBasicCellItem) {
            var inv = BasicCellHandler.INSTANCE.getCellInventory(stack, null);
            return (inv != null ? inv.getUsedBytes() : 0L) > 0L;
        }

        StorageCell inv;
        if (cell.getItem() instanceof AbstractDISKDrive) {
            inv = AE2MTDISKCellHandler.INSTANCE.getCellInventory(stack, null);
        } else if (cell.getItem() instanceof DISKDrive) {
            inv = DISKCellHandler.INSTANCE.getCellInventory(stack, null);
        } else {
            return false; // Not a cell
        }
        if (inv == null) {
            return false;
        }

        return !inv.getAvailableStacks().isEmpty();
    }

    public static ResourceLocation getItemId(ItemLike item) {
        return BuiltInRegistries.ITEM.getKey(item.asItem());
    }

    public static Item getItem(ResourceLocation rl) {
        return BuiltInRegistries.ITEM.get(rl);
    }
}
