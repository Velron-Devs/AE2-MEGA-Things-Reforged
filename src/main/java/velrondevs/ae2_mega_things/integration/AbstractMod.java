package velrondevs.ae2_mega_things.integration;

import velrondevs.ae2_mega_things.AE2MEGAThings;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModList;

public abstract class AbstractMod {

    public abstract String getModId();

    public boolean isLoaded() {
        return ModList.get().isLoaded(getModId());
    }

    protected abstract void init(IEventBus modEventBus);

    public final void initIntegration(IEventBus modEventBus) {
        if (!isLoaded()) {
            return;
        }

        AE2MEGAThings.LOGGER.info("Initializing integration with {}", getModId());

        init(modEventBus);
    }
}
