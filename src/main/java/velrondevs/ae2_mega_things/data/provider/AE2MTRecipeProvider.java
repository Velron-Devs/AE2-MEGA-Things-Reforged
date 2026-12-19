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

import velrondevs.appmek.AMItems;
import velrondevs.megacells.definition.MEGAItems;

import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeBuilder;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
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

    protected AE2MTRecipeProvider(HolderLookup.Provider registries, RecipeOutput output) {
        super(registries, output);
    }

    @Override
    protected void buildRecipes() {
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
            appmekRecipes();
        }
    }

    private void appmekRecipes() {
        housing(AppMek.INSTANCE, AMIntegrationItems.CHEMICAL_DISK_HOUSING, AMItems.CHEMICAL_CELL_HOUSING);
        housing(AppMek.INSTANCE, AMIntegrationItems.MEGA_CHEMICAL_DISK_HOUSING,
                MEGAItems.MEGA_CHEMICAL_CELL_HOUSING);
        drives(AppMek.INSTANCE, AMIntegrationItems.CHEMICAL_DISKS, components,
                AMIntegrationItems.CHEMICAL_DISK_HOUSING, AMItems.CHEMICAL_CELL_HOUSING);
        drives(AppMek.INSTANCE, AMIntegrationItems.MEGA_CHEMICAL_DISKS, megaComponents,
                AMIntegrationItems.MEGA_CHEMICAL_DISK_HOUSING, MEGAItems.MEGA_CHEMICAL_CELL_HOUSING);
    }

    private void drives(RecipeOutput target, Collection<ItemDefinition<AbstractDISKDrive>> drives,
            Collection<ItemDefinition<?>> components, ItemDefinition<?> housing, ItemLike baseHousing) {
        var componentIterator = components.iterator();
        for (var drive : drives) {
            drive(target, drive, componentIterator.next(), housing, baseHousing);
        }
    }

    private void drives(AbstractMod requiredMod, Collection<ItemDefinition<AbstractDISKDrive>> drives,
            Collection<ItemDefinition<?>> components, ItemDefinition<?> housing, ItemLike baseHousing) {
        drives(output.withConditions(new ModLoadedCondition(requiredMod.getModId())), drives, components, housing,
                baseHousing);
    }

    private void drive(RecipeOutput target, ItemDefinition<?> drive, ItemDefinition<?> component,
            ItemDefinition<?> housing, ItemLike baseHousing) {
        var shaped = shaped(RecipeCategory.MISC, drive)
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

        var shapeless = shapeless(RecipeCategory.MISC, drive)
                .requires(housing)
                .requires(component)
                .unlockedBy("has_" + component.id().getPath(), has(component))
                .unlockedBy("has_" + housing.id().getPath(), has(housing));

        build(target, shaped, drive.id());
        build(target, shapeless, drive.id().withSuffix("_with_housing"));
    }

    private void housing(RecipeOutput target, ItemDefinition<?> housing, ItemLike baseHousing) {
        var shaped = shaped(RecipeCategory.MISC, housing)
                .pattern("qrq")
                .pattern("r r")
                .pattern("nmn")
                .define('q', AEBlocks.QUARTZ_VIBRANT_GLASS)
                .define('r', Tags.Items.DUSTS_REDSTONE)
                .define('m', baseHousing)
                .define('n', Tags.Items.INGOTS_NETHERITE)
                .unlockedBy("has_netherite", has(Tags.Items.INGOTS_NETHERITE));
        build(target, shaped, housing.id());
    }

    private void housing(AbstractMod requiredMod, ItemDefinition<?> housing, ItemLike baseHousing) {
        housing(output.withConditions(new ModLoadedCondition(requiredMod.getModId())), housing, baseHousing);
    }

    private static void build(RecipeOutput target, RecipeBuilder builder, Identifier id) {
        builder.save(target, ResourceKey.create(Registries.RECIPE, AE2MEGAThings.rl(id.getPath())));
    }

    public static class Runner extends RecipeProvider.Runner {
        public Runner(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
            super(output, registries);
        }

        @Override
        protected RecipeProvider createRecipeProvider(HolderLookup.Provider registries, RecipeOutput output) {
            return new AE2MTRecipeProvider(registries, output);
        }

        @Override
        public String getName() {
            return "AE2 MEGA Things Reforged Recipes";
        }
    }
}
