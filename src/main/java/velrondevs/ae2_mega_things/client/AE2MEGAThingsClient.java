package velrondevs.ae2_mega_things.client;

import velrondevs.ae2_mega_things.AE2MEGAThings;
import velrondevs.ae2_mega_things.integration.appmek.client.AppMekClient;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.event.RegisterColorHandlersEvent;

@Mod(value = AE2MEGAThings.MOD_ID, dist = Dist.CLIENT)
public class AE2MEGAThingsClient {

    public AE2MEGAThingsClient(IEventBus modEventBus) {
        modEventBus.addListener(AE2MEGAThingsClient::registerItemTintSources);

        AppMekClient.INSTANCE.initIntegration(modEventBus);
    }

    private static void registerItemTintSources(RegisterColorHandlersEvent.ItemTintSources event) {
        event.register(DiskCellStateTintSource.ID, DiskCellStateTintSource.MAP_CODEC);
    }
}
