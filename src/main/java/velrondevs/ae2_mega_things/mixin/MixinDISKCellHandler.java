package velrondevs.ae2_mega_things.mixin;

import velrondevs.ae2_mega_things.storage.AE2MTDISKCellHandler;

import velrondevs.ae2things.storage.DISKCellHandler;
import velrondevs.ae2things.storage.DISKCellInventory;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import net.minecraft.world.item.ItemStack;

@Mixin(value = DISKCellHandler.class, remap = false)
public class MixinDISKCellHandler {

    // The Velron-Devs fork of AE2 Things resolves the inventory through getCellInventory(ItemStack, ISaveProvider)
    // instead of the static DISKCellInventory.createInventory of the original mod.
    @ModifyExpressionValue(method = "addCellInformationToTooltip", at = @At(value = "INVOKE", target = "Lvelrondevs/ae2things/storage/DISKCellHandler;getCellInventory(Lnet/minecraft/world/item/ItemStack;Lappeng/api/storage/cells/ISaveProvider;)Lvelrondevs/ae2things/storage/DISKCellInventory;"))
    private DISKCellInventory modifyDISKCellInventory(DISKCellInventory original,
            @Local(argsOnly = true) ItemStack stack) {
        return original != null ? original : AE2MTDISKCellHandler.INSTANCE.getCellInventory(stack);
    }
}
