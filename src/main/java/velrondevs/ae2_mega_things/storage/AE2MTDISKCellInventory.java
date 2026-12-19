package velrondevs.ae2_mega_things.storage;

import org.jetbrains.annotations.Nullable;

import velrondevs.ae2_mega_things.item.AbstractDISKDrive;

import velrondevs.ae2things.storage.DISKCellInventory;
import velrondevs.ae2things.storage.IDISKCellItem;

import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;

import appeng.api.storage.cells.ISaveProvider;

public class AE2MTDISKCellInventory extends DISKCellInventory {

    private final ItemStack stack;
    private final long amountPerItemCount;

    public AE2MTDISKCellInventory(IDISKCellItem cellType, ItemStack stack, ISaveProvider container) {
        super(cellType, stack, container);
        this.stack = stack;
        this.amountPerItemCount = cellType.getKeyType().getAmountPerUnit();
    }

    @Nullable
    public static AE2MTDISKCellInventory createInventory(ItemStack stack, ISaveProvider saveProvider) {
        if (!(stack.getItem() instanceof AbstractDISKDrive cell)) {
            return null;
        }
        return new AE2MTDISKCellInventory(cell, stack, saveProvider);
    }

    @Override
    public Component getDescription() {
        return stack.getHoverName();
    }

    @Override
    public long getStoredItemCount() {
        return super.getStoredItemCount() / amountPerItemCount;
    }

    @Override
    public long getNbtItemCount() {
        return super.getNbtItemCount() / amountPerItemCount;
    }
}
