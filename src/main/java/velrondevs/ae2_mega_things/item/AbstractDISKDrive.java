package velrondevs.ae2_mega_things.item;

import java.util.List;
import java.util.Set;

import velrondevs.ae2_mega_things.init.AE2MTTexts;
import velrondevs.ae2_mega_things.storage.AE2MTDISKCellHandler;

import velrondevs.ae2things.AE2Things;
import velrondevs.ae2things.storage.IDISKCellItem;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.Level;

import appeng.api.config.FuzzyMode;
import appeng.api.ids.AEComponents;
import appeng.api.stacks.AEKey;
import appeng.api.stacks.AEKeyType;
import appeng.api.storage.cells.CellState;
import appeng.api.upgrades.IUpgradeInventory;
import appeng.api.upgrades.UpgradeInventories;
import appeng.hooks.AEToolItem;
import appeng.items.contents.CellConfig;
import appeng.util.ConfigInventory;
import appeng.util.InteractionUtil;

public abstract class AbstractDISKDrive extends Item implements IDISKCellItem, AEToolItem {

    private final AEKeyType keyType;
    private final ItemLike component;
    private final ItemLike housing;
    private final double idleDrain;
    private final int bytes;
    private final boolean supportsFuzzyMode;

    protected AbstractDISKDrive(AEKeyType keyType, ItemLike component, ItemLike housing, int kilobytes,
            double idleDrain) {
        super(new Properties()
                .stacksTo(1)
                .fireResistant()
                .component(AE2Things.DISK_ITEM_COUNT.get(), 0L)
                .component(AEComponents.STORAGE_CELL_FUZZY_MODE, FuzzyMode.IGNORE_ALL));
        this.keyType = keyType;
        this.component = component;
        this.housing = housing;
        this.idleDrain = idleDrain;
        this.bytes = kilobytes * 1000;
        this.supportsFuzzyMode = keyType.supportsFuzzyRangeSearch();
    }

    public boolean isSupportsFuzzyMode() {
        return supportsFuzzyMode;
    }

    @Override
    public AEKeyType getKeyType() {
        return keyType;
    }

    @Override
    public boolean isBlackListed(ItemStack cellItem, AEKey requestedAddition) {
        return false;
    }

    @Override
    public int getBytes(ItemStack stack) {
        return bytes;
    }

    @Override
    public double getIdleDrain() {
        return idleDrain;
    }

    // Override isStorageCell to use AE2MTDISKCellInventory instead of DISKCellInventory.
    @Override
    public boolean isStorageCell(ItemStack stack) {
        return false;
    }

    @Override
    public IUpgradeInventory getUpgrades(ItemStack stack) {
        return UpgradeInventories.forItem(stack, supportsFuzzyMode ? 2 : 1);
    }

    @Override
    public ConfigInventory getConfigInventory(ItemStack stack) {
        return CellConfig.create(Set.of(keyType), stack);
    }

    @Override
    public FuzzyMode getFuzzyMode(ItemStack stack) {
        return stack.getOrDefault(AEComponents.STORAGE_CELL_FUZZY_MODE, FuzzyMode.IGNORE_ALL);
    }

    @Override
    public void setFuzzyMode(ItemStack stack, FuzzyMode mode) {
        stack.set(AEComponents.STORAGE_CELL_FUZZY_MODE, mode);
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip,
            TooltipFlag isAdvanced) {
        tooltip.add(Component.literal("Deep Item Storage disK - Storage for dummies")
                .withStyle(ChatFormatting.DARK_GRAY, ChatFormatting.ITALIC));
        AE2MTDISKCellHandler.INSTANCE.addCellInformationToTooltip(stack, tooltip);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        this.disassembleDrive(player.getItemInHand(hand), level, player);
        return new InteractionResultHolder<>(InteractionResult.sidedSuccess(level.isClientSide()),
                player.getItemInHand(hand));
    }

    @Override
    public InteractionResult onItemUseFirst(ItemStack stack, UseOnContext context) {
        var player = context.getPlayer();
        if (player == null) {
            return InteractionResult.PASS;
        }
        if (this.disassembleDrive(stack, context.getLevel(), player)) {
            return InteractionResult.sidedSuccess(context.getLevel().isClientSide());
        }
        return InteractionResult.PASS;
    }

    private boolean disassembleDrive(ItemStack stack, Level level, Player player) {
        if (level.isClientSide() || !InteractionUtil.isInAlternateUseMode(player)) {
            return false;
        }

        var inventory = player.getInventory();
        if (inventory.getSelected() != stack) {
            return false;
        }
        var inv = AE2MTDISKCellHandler.INSTANCE.getCellInventory(stack, null);
        if (inv == null) {
            return false;
        }
        if (!inv.getAvailableStacks().isEmpty()) {
            player.displayClientMessage(AE2MTTexts.Chat.OnlyEmptyDISKsCanBeDisassembled.text(), true);
            return false;
        }

        inventory.setItem(inventory.selected, ItemStack.EMPTY);
        inventory.placeItemBackInInventory(new ItemStack(component));
        for (var upgrade : getUpgrades(stack)) {
            inventory.placeItemBackInInventory(upgrade);
        }
        inventory.placeItemBackInInventory(new ItemStack(housing));
        return true;
    }

    /**
     * Tint of the LED layer. Uses the client side status stored in the stack (the DISK storage itself only exists on
     * the server), like the DISKs of the AE2 Things fork do.
     */
    public static int getColor(ItemStack stack, int tintIndex) {
        if (tintIndex == 1) {
            var inventory = AE2MTDISKCellHandler.INSTANCE.getCellInventory(stack);
            var status = inventory != null ? inventory.getClientStatus() : CellState.EMPTY;
            return status.getStateColor();
        }
        // White
        return 0xFFFFFF;
    }
}
