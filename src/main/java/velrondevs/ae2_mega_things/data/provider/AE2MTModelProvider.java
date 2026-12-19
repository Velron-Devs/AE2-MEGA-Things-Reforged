package velrondevs.ae2_mega_things.data.provider;

import java.util.Optional;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;

import velrondevs.ae2_mega_things.AE2MEGAThings;
import velrondevs.ae2_mega_things.client.DiskCellStateTintSource;
import velrondevs.ae2_mega_things.init.AE2MTItems;
import velrondevs.ae2_mega_things.item.AbstractDISKDrive;
import velrondevs.ae2_mega_things.item.DISKHousing;
import velrondevs.ae2_mega_things.util.StorageTierExt;

import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.ModelProvider;
import net.minecraft.client.data.models.model.ItemModelUtils;
import net.minecraft.client.data.models.model.ModelTemplate;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.client.data.models.model.TextureMapping;
import net.minecraft.client.data.models.model.TextureSlot;
import net.minecraft.client.resources.model.sprite.Material;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.Identifier;


/**
 * Generates the item definitions ({@code assets/ae2_mega_things/items}), item models and the cell models that AE2
 * paints inside the ME Drive.
 *
 * <p>
 * The cell models are based on the following LGPL-3.0 code:
 * https://github.com/62832/MEGACells/blob/4.2.0/src/data/java/gripe/_90/megacells/datagen/MEGAModelProvider.java
 */
public class AE2MTModelProvider extends ModelProvider {

    public AE2MTModelProvider(PackOutput output) {
        super(output, AE2MEGAThings.MOD_ID);
    }

    @Override
    protected void registerModels(BlockModelGenerators blockModels, ItemModelGenerators itemModels) {
        var discItem = new ModelTemplate(Optional.of(Identifier.withDefaultNamespace("item/generated")),
                Optional.empty(), TextureSlot.LAYER0, TextureSlot.LAYER1);
        var led = new Material(Identifier.fromNamespaceAndPath("ae2", "item/storage_cell_led"));

        for (var definition : AE2MTItems.ITEMS) {
            var item = definition.asItem();
            var path = definition.id().getPath();
            if (item instanceof AbstractDISKDrive) {
                // Icon with the LED tinted according to the state of the cell (client side status of the DISK).
                var model = discItem.create(item,
                        TextureMapping.layer0(new Material(AE2MEGAThings.rl("item/" + path)))
                                .put(TextureSlot.LAYER1, led),
                        itemModels.modelOutput);
                itemModels.itemModelOutput.accept(item, ItemModelUtils.tintedModel(model,
                        ItemModelUtils.constantTint(-1), new DiskCellStateTintSource()));
            } else if (item instanceof DISKHousing) {
                itemModels.generateFlatItem(item, ModelTemplates.FLAT_ITEM);
            }
        }

        for (var drive : AE2MTItems.DISK_DRIVES) {
            var tier = drive.tier();
            var keyType = drive.keyType();
            cellModel(blockModels,
                    tier.namePrefix() + "_" + keyType + "_cell",
                    (StorageTierExt.isMEGA(tier) ? "mega_" : "") + keyType,
                    (tier.index() - (StorageTierExt.isMEGA(tier) ? 6 : 0)) * 2);
        }
    }

    private static void cellModel(BlockModelGenerators blockModels, String cell, String texture, int offset) {
        var texturePath = "ae2_mega_things:block/drive/cells/" + texture;

        var textures = new JsonObject();
        textures.addProperty("cell", texturePath);
        textures.addProperty("particle", texturePath);

        var faces = new JsonObject();
        faces.add("down", face(6, offset, 0, offset + 2));
        faces.add("north", face(0, offset, 6, offset + 2));
        faces.add("up", face(6, offset, 0, offset + 2));

        var element = new JsonObject();
        element.add("from", array(0, 0, 0));
        element.add("to", array(6, 2, 2));
        element.add("faces", faces);

        var elements = new JsonArray();
        elements.add(element);

        var model = new JsonObject();
        model.addProperty("ambientocclusion", false);
        model.add("textures", textures);
        model.add("elements", elements);

        blockModels.modelOutput.accept(AE2MEGAThings.rl("block/drive/cells/" + cell), () -> model);
    }

    private static JsonObject face(float u1, float v1, float u2, float v2) {
        var face = new JsonObject();
        face.addProperty("texture", "#cell");
        face.addProperty("cullface", "north");
        face.add("uv", array(u1, v1, u2, v2));
        return face;
    }

    private static JsonArray array(Number... values) {
        var array = new JsonArray();
        for (var value : values) {
            array.add(value);
        }
        return array;
    }
}
