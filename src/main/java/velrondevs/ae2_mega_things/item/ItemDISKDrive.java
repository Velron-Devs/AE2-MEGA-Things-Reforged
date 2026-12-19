package velrondevs.ae2_mega_things.item;

import velrondevs.ae2_mega_things.util.Utils;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;

import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.AEKey;
import appeng.api.stacks.AEKeyType;

public class ItemDISKDrive extends AbstractDISKDrive {

    public ItemDISKDrive(Properties properties, ItemLike coreItem, ItemLike housingItem, int kilobytes, double idleDrain) {
        super(properties, AEKeyType.items(), coreItem, housingItem, kilobytes, idleDrain);
    }

    @Override
    public boolean isBlackListed(ItemStack cellItem, AEKey requestedAddition) {
        if (!(requestedAddition instanceof AEItemKey itemKey)) {
            return false;
        }
        return Utils.isCellNestingPrevented(itemKey);
    }
}
