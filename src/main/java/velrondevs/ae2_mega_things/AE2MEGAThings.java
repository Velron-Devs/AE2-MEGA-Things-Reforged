package velrondevs.ae2_mega_things;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import velrondevs.ae2_mega_things.command.DISKCellItemArgument;
import velrondevs.ae2_mega_things.command.MEGAThingsCommand;
import velrondevs.ae2_mega_things.init.AE2MTCreativeTab;
import velrondevs.ae2_mega_things.init.AE2MTItems;
import velrondevs.ae2_mega_things.integration.appmek.AppMek;
import velrondevs.ae2_mega_things.storage.AE2MTDISKCellHandler;

import net.minecraft.resources.ResourceLocation;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.RegisterCommandsEvent;

import appeng.api.storage.StorageCells;

@Mod(AE2MEGAThings.MOD_ID)
public class AE2MEGAThings {

    public static final String MOD_ID = "ae2_mega_things";
    public static final String MOD_NAME = "AE2 MEGA Things Reforged";

    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_NAME);

    public static ResourceLocation rl(String path) {
        return ResourceLocation.fromNamespaceAndPath(MOD_ID, path);
    }

    public AE2MEGAThings(IEventBus modEventBus) {
        DISKCellItemArgument.REGISTRY.register(modEventBus);
        AE2MTCreativeTab.REGISTRY.register(modEventBus);
        AE2MTItems.REGISTRY.register(modEventBus);

        modEventBus.addListener(this::commonSetup);
        NeoForge.EVENT_BUS.addListener(EventPriority.HIGHEST, this::registerCommand);

        AppMek.INSTANCE.initIntegration(modEventBus);
    }

    private void commonSetup(FMLCommonSetupEvent event) {
        StorageCells.addCellHandler(AE2MTDISKCellHandler.INSTANCE);

        event.enqueueWork(AE2MTItems::initUpgrades);
    }

    private void registerCommand(RegisterCommandsEvent event) {
        MEGAThingsCommand.init(event.getDispatcher());
    }
}
