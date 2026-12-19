package velrondevs.ae2_mega_things.util;

import java.util.UUID;

import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;

import velrondevs.ae2_mega_things.command.DISKCellItemArgument;

import velrondevs.ae2things.storage.IDISKCellItem;

import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.arguments.IdentifierArgument;
import net.minecraft.commands.arguments.UuidArgument;
import net.minecraft.resources.Identifier;

public final class CommandContextExt {

    private CommandContextExt() {
    }

    public static UUID getUuid(CommandContext<CommandSourceStack> context, String name) throws CommandSyntaxException {
        return UuidArgument.getUuid(context, name);
    }

    public static IDISKCellItem getDisk(CommandContext<CommandSourceStack> context, String name)
            throws CommandSyntaxException {
        return DISKCellItemArgument.getDisk(context, name);
    }

    public static Identifier getId(CommandContext<CommandSourceStack> context, String name)
            throws CommandSyntaxException {
        return IdentifierArgument.getId(context, name);
    }
}
