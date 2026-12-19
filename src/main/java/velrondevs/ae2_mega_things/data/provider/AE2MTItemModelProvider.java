package velrondevs.ae2_mega_things.data.provider;

import velrondevs.ae2_mega_things.AE2MEGAThings;
import velrondevs.ae2_mega_things.init.AE2MTItems;
import velrondevs.ae2_mega_things.item.AbstractDISKDrive;
import velrondevs.ae2_mega_things.item.DISKHousing;

import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.client.model.generators.ItemModelProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

import appeng.core.AppEng;
import appeng.core.definitions.ItemDefinition;

public class AE2MTItemModelProvider extends ItemModelProvider {

    private final ResourceLocation parent = mcLoc("item/generated");
    private final ResourceLocation cellLed = AppEng.makeId("item/storage_cell_led");

    public AE2MTItemModelProvider(PackOutput output, ExistingFileHelper helper) {
        super(output, AE2MEGAThings.MOD_ID, helper);
        helper.trackGenerated(cellLed, TEXTURE);
    }

    @Override
    protected void registerModels() {
        for (var definition : AE2MTItems.ITEMS) {
            var item = definition.asItem();
            if (item instanceof AbstractDISKDrive) {
                driveTexture(definition);
            } else if (item instanceof DISKHousing) {
                housingTexture(definition);
            }
        }
    }

    private void driveTexture(ItemDefinition<?> item) {
        withExistingParent(item.id().getPath(), parent)
                .texture("layer0", modLoc("item/" + item.id().getPath()))
                .texture("layer1", cellLed);
    }

    private void housingTexture(ItemDefinition<?> item) {
        withExistingParent(item.id().getPath(), parent)
                .texture("layer0", modLoc("item/" + item.id().getPath()));
    }
}
