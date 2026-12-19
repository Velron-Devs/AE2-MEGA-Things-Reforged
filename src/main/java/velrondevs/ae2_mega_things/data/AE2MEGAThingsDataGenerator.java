package velrondevs.ae2_mega_things.data;

import velrondevs.ae2_mega_things.AE2MEGAThings;
import velrondevs.ae2_mega_things.data.provider.AE2MTLanguageProvider;
import velrondevs.ae2_mega_things.data.provider.AE2MTModelProvider;
import velrondevs.ae2_mega_things.data.provider.AE2MTRecipeProvider;

import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;

@EventBusSubscriber(modid = AE2MEGAThings.MOD_ID)
public final class AE2MEGAThingsDataGenerator {

    private AE2MEGAThingsDataGenerator() {
    }

    /** Assets: lang, models and item definitions. */
    @SubscribeEvent
    public static void gatherClientData(GatherDataEvent.Client event) {
        event.createProvider(AE2MTLanguageProvider::new);
        event.createProvider(AE2MTModelProvider::new);
    }

    /** Server data: recipes. */
    @SubscribeEvent
    public static void gatherServerData(GatherDataEvent.Server event) {
        event.createProvider(AE2MTRecipeProvider.Runner::new);
    }
}
