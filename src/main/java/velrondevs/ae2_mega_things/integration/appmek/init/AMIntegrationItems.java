package velrondevs.ae2_mega_things.integration.appmek.init;

import java.util.LinkedHashSet;
import java.util.Set;

import velrondevs.ae2_mega_things.init.AE2MTItems;
import velrondevs.ae2_mega_things.integration.appmek.item.ChemicalDISKDrive;
import velrondevs.ae2_mega_things.item.AbstractDISKDrive;
import velrondevs.ae2_mega_things.item.DISKHousing;

import velrondevs.megacells.definition.MEGAItems;

import appeng.core.definitions.ItemDefinition;
import appeng.items.storage.StorageTier;

public final class AMIntegrationItems {

    public static final ItemDefinition<DISKHousing> CHEMICAL_DISK_HOUSING = AE2MTItems.housing("ME Chemical",
            "chemical");

    public static final ItemDefinition<AbstractDISKDrive> CHEMICAL_DISK_1K = chemicalDrive(StorageTier.SIZE_1K);
    public static final ItemDefinition<AbstractDISKDrive> CHEMICAL_DISK_4K = chemicalDrive(StorageTier.SIZE_4K);
    public static final ItemDefinition<AbstractDISKDrive> CHEMICAL_DISK_16K = chemicalDrive(StorageTier.SIZE_16K);
    public static final ItemDefinition<AbstractDISKDrive> CHEMICAL_DISK_64K = chemicalDrive(StorageTier.SIZE_64K);
    public static final ItemDefinition<AbstractDISKDrive> CHEMICAL_DISK_256K = chemicalDrive(StorageTier.SIZE_256K);

    public static final Set<ItemDefinition<AbstractDISKDrive>> CHEMICAL_DISKS = setOf(CHEMICAL_DISK_1K,
            CHEMICAL_DISK_4K, CHEMICAL_DISK_16K, CHEMICAL_DISK_64K, CHEMICAL_DISK_256K);

    public static final ItemDefinition<DISKHousing> MEGA_CHEMICAL_DISK_HOUSING = AE2MTItems.housing("MEGA Chemical",
            "mega_chemical");

    public static final ItemDefinition<AbstractDISKDrive> CHEMICAL_DISK_1M = megaChemicalDrive(MEGAItems.TIER_1M);
    public static final ItemDefinition<AbstractDISKDrive> CHEMICAL_DISK_4M = megaChemicalDrive(MEGAItems.TIER_4M);
    public static final ItemDefinition<AbstractDISKDrive> CHEMICAL_DISK_16M = megaChemicalDrive(MEGAItems.TIER_16M);
    public static final ItemDefinition<AbstractDISKDrive> CHEMICAL_DISK_64M = megaChemicalDrive(MEGAItems.TIER_64M);
    public static final ItemDefinition<AbstractDISKDrive> CHEMICAL_DISK_256M = megaChemicalDrive(
            MEGAItems.TIER_256M);

    public static final Set<ItemDefinition<AbstractDISKDrive>> MEGA_CHEMICAL_DISKS = setOf(CHEMICAL_DISK_1M,
            CHEMICAL_DISK_4M, CHEMICAL_DISK_16M, CHEMICAL_DISK_64M, CHEMICAL_DISK_256M);

    private AMIntegrationItems() {
    }

    @SafeVarargs
    private static <T> Set<T> setOf(T... values) {
        var set = new LinkedHashSet<T>();
        for (var value : values) {
            set.add(value);
        }
        return set;
    }

    public static void init() {
        // NO-OP
    }

    private static ItemDefinition<AbstractDISKDrive> chemicalDrive(StorageTier tier) {
        return AE2MTItems.drive("chemical", tier, CHEMICAL_DISK_HOUSING, ChemicalDISKDrive::new);
    }

    private static ItemDefinition<AbstractDISKDrive> megaChemicalDrive(StorageTier tier) {
        return AE2MTItems.drive("chemical", tier, MEGA_CHEMICAL_DISK_HOUSING, ChemicalDISKDrive::new);
    }
}
