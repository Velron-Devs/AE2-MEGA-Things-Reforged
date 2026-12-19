package velrondevs.ae2_mega_things.data;

import velrondevs.ae2_mega_things.AE2MEGAThings;
import velrondevs.ae2_mega_things.data.provider.AE2MTBlockModelProvider;
import velrondevs.ae2_mega_things.data.provider.AE2MTItemModelProvider;
import velrondevs.ae2_mega_things.data.provider.AE2MTLanguageProvider;
import velrondevs.ae2_mega_things.data.provider.AE2MTRecipeProvider;

import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;

@EventBusSubscriber(modid = AE2MEGAThings.MOD_ID, bus = EventBusSubscriber.Bus.MOD)
public final class AE2MEGAThingsDataGenerator {

    private AE2MEGAThingsDataGenerator() {
    }

    @SubscribeEvent
    public static void onGatherData(GatherDataEvent event) {
        var generator = event.getGenerator();
        var output = generator.getPackOutput();
        var existingFileHelper = event.getExistingFileHelper();
        var lookupProvider = event.getLookupProvider();

        generator.addProvider(event.includeClient(), new AE2MTLanguageProvider(output));
        generator.addProvider(event.includeClient(), new AE2MTItemModelProvider(output, existingFileHelper));
        generator.addProvider(event.includeClient(), new AE2MTBlockModelProvider(output, existingFileHelper));

        generator.addProvider(event.includeServer(), new AE2MTRecipeProvider(output, lookupProvider));
    }
}
