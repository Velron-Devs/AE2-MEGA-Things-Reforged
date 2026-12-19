package velrondevs.ae2_mega_things.command;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;

import velrondevs.ae2_mega_things.AE2MEGAThings;
import velrondevs.ae2_mega_things.init.AE2MTTexts;
import velrondevs.ae2_mega_things.util.CommandContextExt;

import velrondevs.ae2things.storage.IDISKCellItem;

import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.SharedSuggestionProvider;
import net.minecraft.commands.synchronization.ArgumentTypeInfo;
import net.minecraft.commands.synchronization.ArgumentTypeInfos;
import net.minecraft.commands.synchronization.SingletonArgumentInfo;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class DISKCellItemArgument implements ArgumentType<ResourceLocation> {

    public static final DeferredRegister<ArgumentTypeInfo<?, ?>> REGISTRY = DeferredRegister
            .create(Registries.COMMAND_ARGUMENT_TYPE, AE2MEGAThings.MOD_ID);

    public static final DISKCellItemArgument INSTANCE = new DISKCellItemArgument();

    private static final DynamicCommandExceptionType ERROR_INVALID_VALUE = new DynamicCommandExceptionType(
            value -> AE2MTTexts.Chat.UnknownDISKDrive.text(value));

    static {
        var info = SingletonArgumentInfo.contextFree(() -> INSTANCE);
        REGISTRY.register("disk_cell_item", () -> info);
        ArgumentTypeInfos.registerByClass(DISKCellItemArgument.class, info);
    }

    private static Map<ResourceLocation, IDISKCellItem> diskDriveMap;

    private DISKCellItemArgument() {
    }

    private static synchronized Map<ResourceLocation, IDISKCellItem> diskDriveMap() {
        if (diskDriveMap == null) {
            var map = new HashMap<ResourceLocation, IDISKCellItem>();
            for (var item : BuiltInRegistries.ITEM) {
                if (item instanceof IDISKCellItem disk) {
                    map.put(BuiltInRegistries.ITEM.getKey(item), disk);
                }
            }
            diskDriveMap = map;
        }
        return diskDriveMap;
    }

    @Override
    public ResourceLocation parse(StringReader reader) throws CommandSyntaxException {
        return ResourceLocation.read(reader);
    }

    @Override
    public <S> CompletableFuture<Suggestions> listSuggestions(CommandContext<S> context, SuggestionsBuilder builder) {
        if (context.getSource() instanceof SharedSuggestionProvider) {
            return SharedSuggestionProvider.suggestResource(diskDriveMap().keySet(), builder);
        }
        return Suggestions.empty();
    }

    public static IDISKCellItem getDisk(CommandContext<CommandSourceStack> context, String name)
            throws CommandSyntaxException {
        var id = CommandContextExt.getId(context, name);
        var disk = diskDriveMap().get(id);
        if (disk == null) {
            throw ERROR_INVALID_VALUE.create(id.toString());
        }
        return disk;
    }
}
