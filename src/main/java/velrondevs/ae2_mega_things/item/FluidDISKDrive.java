package velrondevs.ae2_mega_things.item;

import net.minecraft.world.level.ItemLike;

import appeng.api.stacks.AEKeyType;

public class FluidDISKDrive extends AbstractDISKDrive {

    public FluidDISKDrive(ItemLike coreItem, ItemLike housingItem, int kilobytes, double idleDrain) {
        super(AEKeyType.fluids(), coreItem, housingItem, kilobytes, idleDrain);
    }
}
