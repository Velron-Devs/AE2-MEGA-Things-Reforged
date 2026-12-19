package velrondevs.ae2_mega_things.integration.appmek;

import velrondevs.ae2_mega_things.integration.AbstractMod;
import velrondevs.ae2_mega_things.integration.appmek.init.AMIntegrationItems;

import net.neoforged.bus.api.IEventBus;

public final class AppMek extends AbstractMod {

    public static final AppMek INSTANCE = new AppMek();

    private AppMek() {
    }

    @Override
    public String getModId() {
        return "appmek";
    }

    @Override
    protected void init(IEventBus modEventBus) {
        AMIntegrationItems.init();
    }
}
