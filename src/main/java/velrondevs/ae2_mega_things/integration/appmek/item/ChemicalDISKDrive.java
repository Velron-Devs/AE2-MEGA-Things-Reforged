package velrondevs.ae2_mega_things.integration.appmek.item;

import velrondevs.ae2_mega_things.item.AbstractDISKDrive;

import velrondevs.appmek.ae2.MekanismKey;
import velrondevs.appmek.ae2.MekanismKeyType;
import mekanism.api.chemical.attribute.ChemicalAttributeValidator;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;

import appeng.api.stacks.AEKey;

public class ChemicalDISKDrive extends AbstractDISKDrive {

    public ChemicalDISKDrive(Properties properties, ItemLike component, ItemLike housing, int kilobytes, double idleDrain) {
        super(properties, MekanismKeyType.TYPE, component, housing, kilobytes, idleDrain);
    }

    @Override
    public boolean isBlackListed(ItemStack cellItem, AEKey requestedAddition) {
        if (requestedAddition instanceof MekanismKey key) {
            return !ChemicalAttributeValidator.DEFAULT.process(key.getStack());
        }
        return true;
    }
}
