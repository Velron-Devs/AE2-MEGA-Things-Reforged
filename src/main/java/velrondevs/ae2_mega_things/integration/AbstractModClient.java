package velrondevs.ae2_mega_things.integration;

import net.neoforged.bus.api.IEventBus;

public abstract class AbstractModClient {

    protected abstract AbstractMod getMod();

    protected abstract void init(IEventBus modEventBus);

    public final void initIntegration(IEventBus modEventBus) {
        if (!getMod().isLoaded()) {
            return;
        }

        init(modEventBus);
    }
}
