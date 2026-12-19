package velrondevs.ae2_mega_things.integration.appmek.item;

import velrondevs.ae2_mega_things.item.AbstractDISKDrive;

import me.ramidzkh.mekae2.ae2.MekanismKey;
import me.ramidzkh.mekae2.ae2.MekanismKeyType;
import mekanism.api.chemical.attribute.ChemicalAttributeValidator;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;

import appeng.api.stacks.AEKey;

public class ChemicalDISKDrive extends AbstractDISKDrive {

    public ChemicalDISKDrive(ItemLike component, ItemLike housing, int kilobytes, double idleDrain) {
        super(MekanismKeyType.TYPE, component, housing, kilobytes, idleDrain);
    }

    @Override
    public boolean isBlackListed(ItemStack cellItem, AEKey requestedAddition) {
        if (requestedAddition instanceof MekanismKey key) {
            return !ChemicalAttributeValidator.DEFAULT.process(key.getStack());
        }
        return true;
    }
}
