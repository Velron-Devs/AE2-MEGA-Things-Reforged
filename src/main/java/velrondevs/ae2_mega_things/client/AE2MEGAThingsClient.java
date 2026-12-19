package velrondevs.ae2_mega_things.client;

import velrondevs.ae2_mega_things.AE2MEGAThings;
import velrondevs.ae2_mega_things.init.AE2MTItems;
import velrondevs.ae2_mega_things.integration.appmek.client.AppMekClient;
import velrondevs.ae2_mega_things.item.AbstractDISKDrive;

import net.minecraft.util.FastColor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.RegisterColorHandlersEvent;

import appeng.api.client.StorageCellModels;

@Mod(value = AE2MEGAThings.MOD_ID, dist = Dist.CLIENT)
public class AE2MEGAThingsClient {

    public AE2MEGAThingsClient(IEventBus modEventBus) {
        modEventBus.addListener(this::registerItemColors);
        modEventBus.addListener(this::clientSetup);

        AppMekClient.INSTANCE.initIntegration(modEventBus);
    }

    private static int getFastColor(ItemStack stack, int tintIndex) {
        return FastColor.ARGB32.opaque(AbstractDISKDrive.getColor(stack, tintIndex));
    }

    private void registerItemColors(RegisterColorHandlersEvent.Item event) {
        event.register(AE2MEGAThingsClient::getFastColor, AE2MTItems.DISK_DRIVES.toArray(new ItemLike[0]));
    }

    private void clientSetup(FMLClientSetupEvent event) {
        event.enqueueWork(() -> {
            for (var drive : AE2MTItems.DISK_DRIVES) {
                StorageCellModels.registerModel(drive, AE2MEGAThings.rl(
                        "block/drive/cells/" + drive.tier().namePrefix() + "_" + drive.keyType() + "_cell"));
            }
        });
    }
}
