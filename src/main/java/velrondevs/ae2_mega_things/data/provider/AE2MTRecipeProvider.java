package velrondevs.ae2_mega_things.data.provider;

import java.util.Collection;
import java.util.List;
import java.util.concurrent.CompletableFuture;

import velrondevs.ae2_mega_things.AE2MEGAThings;
import velrondevs.ae2_mega_things.init.AE2MTItems;
import velrondevs.ae2_mega_things.integration.AbstractMod;
import velrondevs.ae2_mega_things.integration.appmek.AppMek;
import velrondevs.ae2_mega_things.integration.appmek.init.AMIntegrationItems;
import velrondevs.ae2_mega_things.item.AbstractDISKDrive;

import gripe._90.megacells.definition.MEGAItems;

import me.ramidzkh.mekae2.AMItems;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeBuilder;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.data.recipes.ShapelessRecipeBuilder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.ItemLike;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.conditions.ModLoadedCondition;

import appeng.core.definitions.AEBlocks;
import appeng.core.definitions.AEItems;
import appeng.core.definitions.ItemDefinition;

public class AE2MTRecipeProvider extends RecipeProvider {

    private final List<ItemDefinition<?>> components = List.of(
            AEItems.CELL_COMPONENT_1K,
            AEItems.CELL_COMPONENT_4K,
            AEItems.CELL_COMPONENT_16K,
            AEItems.CELL_COMPONENT_64K,
            AEItems.CELL_COMPONENT_256K);

    private final List<ItemDefinition<?>> megaComponents = List.of(
            MEGAItems.CELL_COMPONENT_1M,
            MEGAItems.CELL_COMPONENT_4M,
            MEGAItems.CELL_COMPONENT_16M,
            MEGAItems.CELL_COMPONENT_64M,
            MEGAItems.CELL_COMPONENT_256M);

    public AE2MTRecipeProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(output, lookupProvider);
    }

    @Override
    protected void buildRecipes(RecipeOutput output) {
        housing(output, AE2MTItems.MEGA_ITEM_DISK_HOUSING, MEGAItems.MEGA_ITEM_CELL_HOUSING);
        housing(output, AE2MTItems.FLUID_DISK_HOUSING, AEItems.FLUID_CELL_HOUSING);
        housing(output, AE2MTItems.MEGA_FLUID_DISK_HOUSING, MEGAItems.MEGA_FLUID_CELL_HOUSING);

        drives(output, AE2MTItems.MEGA_ITEM_DISKS, megaComponents, AE2MTItems.MEGA_ITEM_DISK_HOUSING,
                MEGAItems.MEGA_ITEM_CELL_HOUSING);
        drives(output, AE2MTItems.FLUID_DISKS, components, AE2MTItems.FLUID_DISK_HOUSING,
                AEItems.FLUID_CELL_HOUSING);
        drives(output, AE2MTItems.MEGA_FLUID_DISKS, megaComponents, AE2MTItems.MEGA_FLUID_DISK_HOUSING,
                MEGAItems.MEGA_FLUID_CELL_HOUSING);

        // Needs the Applied Mekanistics classes, so it only runs when the mod is loaded.
        if (AppMek.INSTANCE.isLoaded()) {
            appmekRecipes(output);
        }
    }

    private void appmekRecipes(RecipeOutput output) {
        housing(AppMek.INSTANCE, output, AMIntegrationItems.CHEMICAL_DISK_HOUSING, AMItems.CHEMICAL_CELL_HOUSING);
        housing(AppMek.INSTANCE, output, AMIntegrationItems.MEGA_CHEMICAL_DISK_HOUSING,
                MEGAItems.MEGA_CHEMICAL_CELL_HOUSING);
        drives(AppMek.INSTANCE, output, AMIntegrationItems.CHEMICAL_DISKS, components,
                AMIntegrationItems.CHEMICAL_DISK_HOUSING, AMItems.CHEMICAL_CELL_HOUSING);
        drives(AppMek.INSTANCE, output, AMIntegrationItems.MEGA_CHEMICAL_DISKS, megaComponents,
                AMIntegrationItems.MEGA_CHEMICAL_DISK_HOUSING, MEGAItems.MEGA_CHEMICAL_CELL_HOUSING);
    }

    private void drives(RecipeOutput output, Collection<ItemDefinition<AbstractDISKDrive>> drives,
            Collection<ItemDefinition<?>> components, ItemDefinition<?> housing, ItemLike baseHousing) {
        var componentIterator = components.iterator();
        for (var drive : drives) {
            drive(output, drive, componentIterator.next(), housing, baseHousing);
        }
    }

    private void drives(AbstractMod requiredMod, RecipeOutput output,
            Collection<ItemDefinition<AbstractDISKDrive>> drives, Collection<ItemDefinition<?>> components,
            ItemDefinition<?> housing, ItemLike baseHousing) {
        var componentIterator = components.iterator();
        for (var drive : drives) {
            drive(requiredMod, output, drive, componentIterator.next(), housing, baseHousing);
        }
    }

    private void drive(RecipeOutput output, ItemDefinition<?> drive, ItemDefinition<?> component,
            ItemDefinition<?> housing, ItemLike baseHousing) {
        var shaped = shapedDrive(drive, component, baseHousing);
        var shapeless = shapelessDrive(drive, component, housing);
        build(output, shaped, drive.id());
        build(output, shapeless, drive.id().withSuffix("_with_housing"));
    }

    private void drive(AbstractMod requiredMod, RecipeOutput output, ItemDefinition<?> drive,
            ItemDefinition<?> component, ItemDefinition<?> housing, ItemLike baseHousing) {
        var shaped = shapedDrive(drive, component, baseHousing);
        var shapeless = shapelessDrive(drive, component, housing);
        build(requiredMod, output, shaped, drive.id());
        build(requiredMod, output, shapeless, drive.id().withSuffix("_with_housing"));
    }

    private ShapedRecipeBuilder shapedDrive(ItemDefinition<?> drive, ItemDefinition<?> component,
            ItemLike baseHousing) {
        return ShapedRecipeBuilder.shaped(RecipeCategory.MISC, drive)
                .pattern("qrq")
                .pattern("rcr")
                .pattern("nmn")
                .define('q', AEBlocks.QUARTZ_VIBRANT_GLASS)
                .define('r', Tags.Items.DUSTS_REDSTONE)
                .define('c', component)
                .define('m', baseHousing)
                .define('n', Tags.Items.INGOTS_NETHERITE)
                .unlockedBy("has_" + component.id().getPath(), has(component))
                .unlockedBy("has_netherite", has(Tags.Items.INGOTS_NETHERITE));
    }

    private ShapelessRecipeBuilder shapelessDrive(ItemDefinition<?> drive, ItemDefinition<?> component,
            ItemDefinition<?> housing) {
        return ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, drive)
                .requires(housing)
                .requires(component)
                .unlockedBy("has_" + component.id().getPath(), has(component))
                .unlockedBy("has_" + housing.id().getPath(), has(housing));
    }

    private void housing(RecipeOutput output, ItemDefinition<?> housing, ItemLike baseHousing) {
        build(output, housing(housing, baseHousing), housing.id());
    }

    private void housing(AbstractMod requiredMod, RecipeOutput output, ItemDefinition<?> housing,
            ItemLike baseHousing) {
        build(requiredMod, output, housing(housing, baseHousing), housing.id());
    }

    private ShapedRecipeBuilder housing(ItemDefinition<?> housing, ItemLike baseHousing) {
        return ShapedRecipeBuilder.shaped(RecipeCategory.MISC, housing)
                .pattern("qrq")
                .pattern("r r")
                .pattern("nmn")
                .define('q', AEBlocks.QUARTZ_VIBRANT_GLASS)
                .define('r', Tags.Items.DUSTS_REDSTONE)
                .define('m', baseHousing)
                .define('n', Tags.Items.INGOTS_NETHERITE)
                .unlockedBy("has_netherite", has(Tags.Items.INGOTS_NETHERITE));
    }

    private void build(RecipeOutput output, RecipeBuilder builder, ResourceLocation id) {
        builder.save(output, AE2MEGAThings.rl(id.getPath()));
    }

    private void build(AbstractMod requiredMod, RecipeOutput output, RecipeBuilder builder, ResourceLocation id) {
        build(output.withConditions(new ModLoadedCondition(requiredMod.getModId())), builder, id);
    }
}
