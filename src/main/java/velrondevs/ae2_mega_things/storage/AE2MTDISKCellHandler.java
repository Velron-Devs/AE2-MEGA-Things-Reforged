package velrondevs.ae2_mega_things.storage;

import velrondevs.ae2_mega_things.item.AbstractDISKDrive;

import velrondevs.ae2things.storage.DISKCellHandler;

import net.minecraft.world.item.ItemStack;

import appeng.api.storage.cells.ISaveProvider;

public class AE2MTDISKCellHandler extends DISKCellHandler {

    public static final AE2MTDISKCellHandler INSTANCE = new AE2MTDISKCellHandler();

    private AE2MTDISKCellHandler() {
    }

    @Override
    public boolean isCell(ItemStack stack) {
        return stack.getItem() instanceof AbstractDISKDrive;
    }

    @Override
    public AE2MTDISKCellInventory getCellInventory(ItemStack stack, ISaveProvider container) {
        return AE2MTDISKCellInventory.createInventory(stack, container);
    }

    public AE2MTDISKCellInventory getCellInventory(ItemStack stack) {
        return AE2MTDISKCellInventory.createInventory(stack, null);
    }
}
