package velrondevs.ae2_mega_things.command;

import java.util.UUID;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.tree.LiteralCommandNode;

import velrondevs.ae2_mega_things.util.CommandContextExt;

import velrondevs.ae2things.AE2Things;
import velrondevs.ae2things.item.AETItems;
import velrondevs.ae2things.storage.IDISKCellItem;

import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.UuidArgument;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;

/*
 * This class is based on the following MIT-licensed code:
 * https://github.com/Technici4n/AE2Things-Forge/blob/1.2.1/src/main/java/io/github/projectet/ae2things/command/Command.java
 *
 * Copyright (c) 2021 ProjectET
 *
 * For the full text of the MIT License, please refer to the above URL or the LICENSE file of the original project.
 */
public final class MEGAThingsCommand {

    private static final LiteralCommandNode<CommandSourceStack> RECOVER_ARG = Commands.literal(AE2Things.MOD_ID)
            .then(Commands.literal("recover").requires(source -> Commands.LEVEL_GAMEMASTERS.check(source.permissions()))
                    .then(Commands.argument("uuid", UuidArgument.uuid())
                            .executes(ctx -> spawnDrive(ctx, CommandContextExt.getUuid(ctx, "uuid")))
                            .then(Commands.argument("disk", DISKCellItemArgument.INSTANCE)
                                    .executes(ctx -> spawnDrive(ctx, CommandContextExt.getUuid(ctx, "uuid"),
                                            CommandContextExt.getDisk(ctx, "disk"))))))
            .build();

    private MEGAThingsCommand() {
    }

    public static void init(CommandDispatcher<CommandSourceStack> dispatcher) {
        dispatcher.getRoot().addChild(RECOVER_ARG);
    }

    private static int spawnDrive(CommandContext<CommandSourceStack> context, UUID uuid)
            throws CommandSyntaxException {
        return spawnDrive(context, uuid, (IDISKCellItem) AETItems.DISK_DRIVE_256K.get());
    }

    private static int spawnDrive(CommandContext<CommandSourceStack> context, UUID uuid, IDISKCellItem disk)
            throws CommandSyntaxException {
        var player = context.getSource().getPlayerOrException();

        var storageManager = AE2Things.STORAGE_INSTANCE;
        if (!storageManager.hasUUID(uuid)) {
            context.getSource()
                    .sendFailure(Component.translatable("command.ae2things.recover_fail", uuid.toString()));
            return 1;
        }

        var stack = new ItemStack(disk);
        stack.set(AE2Things.DISK_UUID.get(), uuid);
        stack.set(AE2Things.DISK_ITEM_COUNT.get(), storageManager.getOrCreateDisk(uuid).itemCount);
        player.addItem(stack);

        context.getSource().sendSuccess(() -> Component.translatable("command.ae2things.recover_success",
                player.getDisplayName(), uuid.toString()), true);
        return 0;
    }
}
