package velrondevs.ae2_mega_things.init;

import java.util.LinkedHashSet;
import java.util.Set;
import java.util.function.Function;

import velrondevs.ae2_mega_things.AE2MEGAThings;
import velrondevs.ae2_mega_things.item.AbstractDISKDrive;
import velrondevs.ae2_mega_things.item.DISKHousing;
import velrondevs.ae2_mega_things.item.FluidDISKDrive;
import velrondevs.ae2_mega_things.item.ItemDISKDrive;
import velrondevs.ae2_mega_things.util.StorageTierExt;

import velrondevs.megacells.definition.MEGAItems;

import net.minecraft.world.item.Item;
import net.minecraft.world.level.ItemLike;
import net.neoforged.neoforge.registries.DeferredRegister;

import appeng.api.upgrades.Upgrades;
import appeng.core.definitions.AEItems;
import appeng.core.definitions.ItemDefinition;
import appeng.items.storage.StorageTier;

public final class AE2MTItems {

    @FunctionalInterface
    public interface MEGADISKDriveFactory {
        AbstractDISKDrive create(Item.Properties properties, ItemLike component, ItemLike housing, int kilobyte, double idleDrain);
    }

    public record DISKDriveDefinition(ItemDefinition<AbstractDISKDrive> item, String keyType, StorageTier tier)
            implements ItemLike {
        @Override
        public AbstractDISKDrive asItem() {
            return item.asItem();
        }
    }

    public static final DeferredRegister.Items REGISTRY = DeferredRegister.createItems(AE2MEGAThings.MOD_ID);

    public static final Set<ItemDefinition<?>> ITEMS = new LinkedHashSet<>();
    public static final Set<DISKDriveDefinition> DISK_DRIVES = new LinkedHashSet<>();

    public static final ItemDefinition<DISKHousing> MEGA_ITEM_DISK_HOUSING = housing("MEGA Item", "mega_item");

    public static final ItemDefinition<AbstractDISKDrive> ITEM_DISK_1M = megaItemDrive(MEGAItems.TIER_1M);
    public static final ItemDefinition<AbstractDISKDrive> ITEM_DISK_4M = megaItemDrive(MEGAItems.TIER_4M);
    public static final ItemDefinition<AbstractDISKDrive> ITEM_DISK_16M = megaItemDrive(MEGAItems.TIER_16M);
    public static final ItemDefinition<AbstractDISKDrive> ITEM_DISK_64M = megaItemDrive(MEGAItems.TIER_64M);
    public static final ItemDefinition<AbstractDISKDrive> ITEM_DISK_256M = megaItemDrive(MEGAItems.TIER_256M);

    public static final Set<ItemDefinition<AbstractDISKDrive>> MEGA_ITEM_DISKS = setOf(ITEM_DISK_1M, ITEM_DISK_4M,
            ITEM_DISK_16M, ITEM_DISK_64M, ITEM_DISK_256M);

    public static final ItemDefinition<DISKHousing> FLUID_DISK_HOUSING = housing("ME Fluid", "fluid");

    public static final ItemDefinition<AbstractDISKDrive> FLUID_DISK_1K = fluidDrive(StorageTier.SIZE_1K);
    public static final ItemDefinition<AbstractDISKDrive> FLUID_DISK_4K = fluidDrive(StorageTier.SIZE_4K);
    public static final ItemDefinition<AbstractDISKDrive> FLUID_DISK_16K = fluidDrive(StorageTier.SIZE_16K);
    public static final ItemDefinition<AbstractDISKDrive> FLUID_DISK_64K = fluidDrive(StorageTier.SIZE_64K);
    public static final ItemDefinition<AbstractDISKDrive> FLUID_DISK_256K = fluidDrive(StorageTier.SIZE_256K);

    public static final Set<ItemDefinition<AbstractDISKDrive>> FLUID_DISKS = setOf(FLUID_DISK_1K, FLUID_DISK_4K,
            FLUID_DISK_16K, FLUID_DISK_64K, FLUID_DISK_256K);

    public static final ItemDefinition<DISKHousing> MEGA_FLUID_DISK_HOUSING = housing("MEGA Fluid", "mega_fluid");

    public static final ItemDefinition<AbstractDISKDrive> FLUID_DISK_1M = megaFluidDrive(MEGAItems.TIER_1M);
    public static final ItemDefinition<AbstractDISKDrive> FLUID_DISK_4M = megaFluidDrive(MEGAItems.TIER_4M);
    public static final ItemDefinition<AbstractDISKDrive> FLUID_DISK_16M = megaFluidDrive(MEGAItems.TIER_16M);
    public static final ItemDefinition<AbstractDISKDrive> FLUID_DISK_64M = megaFluidDrive(MEGAItems.TIER_64M);
    public static final ItemDefinition<AbstractDISKDrive> FLUID_DISK_256M = megaFluidDrive(MEGAItems.TIER_256M);

    public static final Set<ItemDefinition<AbstractDISKDrive>> MEGA_FLUID_DISKS = setOf(FLUID_DISK_1M, FLUID_DISK_4M,
            FLUID_DISK_16M, FLUID_DISK_64M, FLUID_DISK_256M);

    private AE2MTItems() {
    }

    @SafeVarargs
    private static <T> Set<T> setOf(T... values) {
        var set = new LinkedHashSet<T>();
        for (var value : values) {
            set.add(value);
        }
        return set;
    }

    public static void initUpgrades() {
        for (var drive : DISK_DRIVES) {
            if (drive.asItem().isSupportsFuzzyMode()) {
                Upgrades.add(AEItems.FUZZY_CARD, drive, 1);
            }
            Upgrades.add(AEItems.INVERTER_CARD, drive, 1);
        }
    }

    private static <T extends Item> ItemDefinition<T> register(String englishName, String path,
            Function<Item.Properties, T> factory) {
        var definition = new ItemDefinition<>(englishName, REGISTRY.registerItem(path, factory));
        ITEMS.add(definition);
        AE2MTCreativeTab.add(definition);
        return definition;
    }

    public static ItemDefinition<DISKHousing> housing(String prefix, String idPrefix) {
        return register(prefix + " DISK Housing", idPrefix + "_disk_housing", DISKHousing::new);
    }

    public static ItemDefinition<AbstractDISKDrive> drive(String typeKey, StorageTier tier, ItemLike housing,
            MEGADISKDriveFactory factory) {
        var definition = register(makeDriveName(tier, typeKey), typeKey + "_disk_drive_" + tier.namePrefix(),
                properties -> factory.create(properties, tier.componentSupplier().get(), housing,
                        StorageTierExt.kilobytes(tier),
                        tier.idleDrain()));
        DISK_DRIVES.add(new DISKDriveDefinition(definition, typeKey, tier));
        return definition;
    }

    private static String makeDriveName(StorageTier tier, String typeKey) {
        var type = Character.toTitleCase(typeKey.charAt(0)) + typeKey.substring(1);
        return tier.namePrefix().replace("m", "M") + " " + (StorageTierExt.isMEGA(tier) ? "MEGA" : "ME") + " " + type
                + " DISK Drive";
    }

    private static ItemDefinition<AbstractDISKDrive> megaItemDrive(StorageTier tier) {
        return drive("item", tier, MEGA_ITEM_DISK_HOUSING, ItemDISKDrive::new);
    }

    private static ItemDefinition<AbstractDISKDrive> fluidDrive(StorageTier tier) {
        return drive("fluid", tier, FLUID_DISK_HOUSING, FluidDISKDrive::new);
    }

    private static ItemDefinition<AbstractDISKDrive> megaFluidDrive(StorageTier tier) {
        return drive("fluid", tier, MEGA_FLUID_DISK_HOUSING, FluidDISKDrive::new);
    }
}
