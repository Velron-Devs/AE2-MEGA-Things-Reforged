package velrondevs.ae2_mega_things.data;

import velrondevs.ae2_mega_things.AE2MEGAThings;
import velrondevs.ae2_mega_things.data.provider.AE2MTLanguageProvider;
import velrondevs.ae2_mega_things.data.provider.AE2MTModelProvider;
import velrondevs.ae2_mega_things.data.provider.AE2MTRecipeProvider;

import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.neoforged.neoforge.data.event.GatherDataRegistryEntriesEvent;

@EventBusSubscriber(modid = AE2MEGAThings.MOD_ID)
public final class AE2MEGAThingsDataGenerator {

    private AE2MEGAThingsDataGenerator() {
    }

    /** Recipes (and their advancements) are a datapack registry in 26.3: they are registered as bootstraps. */
    @SubscribeEvent
    public static void gatherRegistryEntries(GatherDataRegistryEntriesEvent event) {
        event.recipe(AE2MTRecipeProvider::new);
    }

    /** Assets: lang, models and item definitions. */
    @SubscribeEvent
    public static void gatherClientData(GatherDataEvent.Client event) {
        event.createProvider(AE2MTLanguageProvider::new);
        event.createProvider(AE2MTModelProvider::new);
    }
}
