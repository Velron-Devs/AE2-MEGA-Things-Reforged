package velrondevs.ae2_mega_things.mixin;

import velrondevs.ae2_mega_things.util.Utils;

import velrondevs.ae2things.storage.DISKCellInventory;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.AEKey;

@Mixin(value = DISKCellInventory.class, remap = false)
public class MixinDISKCellInventory {

    // Prevents inserting a non-empty cell into the DISK.
    @ModifyExpressionValue(method = "insert", at = @At(value = "INVOKE", target = "Lvelrondevs/ae2things/storage/IDISKCellItem;isBlackListed(Lnet/minecraft/world/item/ItemStack;Lappeng/api/stacks/AEKey;)Z"))
    private boolean ae2_mega_things$insertPreventNonEmptyCell(boolean original,
            @Local(argsOnly = true) AEKey what) {
        if (what instanceof AEItemKey itemKey) {
            return original || Utils.isCellNestingPrevented(itemKey);
        }
        return original;
    }
}
