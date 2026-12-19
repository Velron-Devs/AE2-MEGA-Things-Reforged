package velrondevs.ae2_mega_things.util;

import appeng.items.storage.StorageTier;

public final class StorageTierExt {

    private StorageTierExt() {
    }

    public static int kilobytes(StorageTier tier) {
        int index = tier.index();
        if (index >= 1 && index <= 5) {
            return 1 << (2 * (index - 1));
        }
        if (index >= 6 && index <= 10) {
            return (1 << (2 * (index - 6))) * 1000;
        }
        throw new IllegalArgumentException("Tier out of range");
    }

    public static boolean isMEGA(StorageTier tier) {
        return tier.index() >= 6 && tier.index() <= 10;
    }
}
