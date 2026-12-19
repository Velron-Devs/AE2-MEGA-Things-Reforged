package velrondevs.ae2_mega_things.init;

import java.util.LinkedHashSet;
import java.util.Set;

import velrondevs.ae2_mega_things.AE2MEGAThings;

import velrondevs.megacells.MEGACells;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.registries.DeferredRegister;

import appeng.core.definitions.ItemDefinition;

public final class AE2MTCreativeTab {

    public static final DeferredRegister<CreativeModeTab> REGISTRY = DeferredRegister
            .create(Registries.CREATIVE_MODE_TAB, AE2MEGAThings.MOD_ID);

    private static final Set<ItemDefinition<?>> ITEMS = new LinkedHashSet<>();

    static {
        REGISTRY.register("main", () -> CreativeModeTab.builder()
                .title(Component.literal("AE2 MEGA Things Reforged"))
                .icon(() -> new ItemStack(AE2MTItems.ITEM_DISK_1M))
                .displayItems((parameters, output) -> {
                    for (var item : ITEMS) {
                        output.accept(item);
                    }
                })
                .withTabsBefore(MEGACells.makeId("tab"))
                .build());
    }

    private AE2MTCreativeTab() {
    }

    public static void add(ItemDefinition<?> item) {
        ITEMS.add(item);
    }
}
