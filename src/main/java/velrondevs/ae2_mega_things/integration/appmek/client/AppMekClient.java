package velrondevs.ae2_mega_things.integration.appmek.client;

import velrondevs.ae2_mega_things.integration.AbstractMod;
import velrondevs.ae2_mega_things.integration.AbstractModClient;
import velrondevs.ae2_mega_things.integration.appmek.AppMek;

import net.neoforged.bus.api.IEventBus;

public final class AppMekClient extends AbstractModClient {

    public static final AppMekClient INSTANCE = new AppMekClient();

    private AppMekClient() {
    }

    @Override
    protected AbstractMod getMod() {
        return AppMek.INSTANCE;
    }

    @Override
    protected void init(IEventBus modEventBus) {
    }
}
