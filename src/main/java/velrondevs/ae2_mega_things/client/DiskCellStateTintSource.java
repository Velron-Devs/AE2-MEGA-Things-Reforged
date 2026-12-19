package velrondevs.ae2_mega_things.client;

import org.jetbrains.annotations.Nullable;

import com.mojang.serialization.MapCodec;

import velrondevs.ae2_mega_things.AE2MEGAThings;
import velrondevs.ae2_mega_things.item.AbstractDISKDrive;

import net.minecraft.client.color.item.ItemTintSource;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.resources.Identifier;
import net.minecraft.util.ARGB;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;

/**
 * Tint source for the LED layer of the DISK drives. It uses the client side status stored in the stack, since the
 * storage itself only exists on the server.
 */
public record DiskCellStateTintSource() implements ItemTintSource {
    public static final Identifier ID = AE2MEGAThings.rl("disk_cell_state");

    public static final MapCodec<DiskCellStateTintSource> MAP_CODEC = MapCodec.unit(DiskCellStateTintSource::new);

    @Override
    public int calculate(ItemStack stack, @Nullable ClientLevel level, @Nullable LivingEntity entity) {
        return ARGB.opaque(AbstractDISKDrive.getColor(stack, 1));
    }

    @Override
    public MapCodec<? extends ItemTintSource> type() {
        return MAP_CODEC;
    }
}
