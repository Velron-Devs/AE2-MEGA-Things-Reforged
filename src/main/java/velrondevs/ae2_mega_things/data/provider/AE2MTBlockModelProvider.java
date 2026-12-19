package velrondevs.ae2_mega_things.data.provider;

import velrondevs.ae2_mega_things.AE2MEGAThings;
import velrondevs.ae2_mega_things.init.AE2MTItems;
import velrondevs.ae2_mega_things.util.StorageTierExt;

import net.minecraft.core.Direction;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

import appeng.datagen.providers.models.AE2BlockStateProvider;

/*
 * This class is based on the following LGPL-3.0 code:
 * https://github.com/62832/MEGACells/blob/4.2.0/src/data/java/gripe/_90/megacells/datagen/MEGAModelProvider.java
 *
 * For the full text of the LGPL-3.0 License, please refer to the above URL or the LICENSE file of the original project.
 */
public class AE2MTBlockModelProvider extends AE2BlockStateProvider {

    public AE2MTBlockModelProvider(PackOutput output, ExistingFileHelper helper) {
        super(output, AE2MEGAThings.MOD_ID, helper);
    }

    @Override
    protected void registerStatesAndModels() {
        AE2MTItems.DISK_DRIVES.forEach(this::drive);
    }

    private void drive(AE2MTItems.DISKDriveDefinition drive) {
        var tier = drive.tier();
        var keyType = drive.keyType();
        drive(
                tier.namePrefix() + "_" + keyType + "_cell",
                (StorageTierExt.isMEGA(tier) ? "mega_" : "") + keyType,
                (tier.index() - (StorageTierExt.isMEGA(tier) ? 6 : 0)) * 2);
    }

    private void drive(String cell, String texture, int offset) {
        var texturePrefix = "block/drive/cells/";
        models().getBuilder(texturePrefix + cell)
                .ao(false)
                .texture("cell", texturePrefix + texture)
                .texture("particle", texturePrefix + texture)
                .element()
                .to(6f, 2f, 2f)
                .face(Direction.NORTH)
                .uvs(0f, offset, 6f, offset + 2)
                .end()
                .face(Direction.UP)
                .uvs(6f, offset, 0f, offset + 2)
                .end()
                .face(Direction.DOWN)
                .uvs(6f, offset, 0f, offset + 2)
                .end()
                .faces((direction, builder) -> builder.texture("#cell").cullface(Direction.NORTH).end())
                .end();
    }
}
