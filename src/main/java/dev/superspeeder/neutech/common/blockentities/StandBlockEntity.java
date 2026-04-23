package dev.superspeeder.neutech.common.blockentities;

import dev.superspeeder.neutech.common.blocks.StandBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.world.Container;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.ItemOwner;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.phys.Vec3;
import org.jspecify.annotations.Nullable;

public class StandBlockEntity extends BlockEntity implements Container, ItemOwner {
    public static final String    ITEM_KEY = "neutech:stand.item";
    private             ItemStack item     = ItemStack.EMPTY;

    public StandBlockEntity(BlockPos worldPosition, BlockState blockState) {
        super(ModBlockEntities.STAND.get(), worldPosition, blockState);
    }

    @Override
    public int getContainerSize() {
        return 1;
    }

    @Override
    public boolean isEmpty() {
        return item.isEmpty();
    }

    public ItemStack getItem() {
        return item;
    }

    @Override
    public ItemStack getItem(int slot) {
        if (slot > 0) {
            throw new IndexOutOfBoundsException(String.format("Invalid slot index %d", slot));
        }
        return item;
    }

    @Override
    public ItemStack removeItem(int slot, int count) {
        if (slot > 0) {
            throw new IndexOutOfBoundsException(String.format("Invalid slot index %d", slot));
        }
        ItemStack stack = item.split(count);
        itemChanged();
        return stack;
    }

    @Override
    public ItemStack removeItemNoUpdate(int slot) {
        if (slot > 0) {
            throw new IndexOutOfBoundsException(String.format("Invalid slot index %d", slot));
        }
        return item.copyAndClear();
    }

    @Override
    public void setItem(int slot, ItemStack itemStack) {
        if (slot > 0) {
            throw new IndexOutOfBoundsException(String.format("Invalid slot index %d", slot));
        }
        item = itemStack.copy();
        itemChanged();
    }

    public void setItem(ItemStack itemStack) {
        setItem(0, itemStack);
    }

    public ItemStack removeItem(int count) {
        return removeItem(0, count);
    }

    public ItemStack removeItem() {
        var ret = item.copyAndClear();
        itemChanged();
        return ret;
    }

    @Override
    public boolean stillValid(Player player) {
        return true;
    }

    @Override
    public void clearContent() {
        item = ItemStack.EMPTY;
        itemChanged();
    }

    public void extractItemFor(Player player) {
        if (level != null && !level.isClientSide()) {
            if (!player.hasItemInSlot(EquipmentSlot.MAINHAND)) {
                ItemStack removed = removeItem(player.getInventory().getMaxStackSize(this.item));
                player.setItemInHand(InteractionHand.MAIN_HAND, removed);
            } else if (!item.isEmpty()) {
                ItemStack removed = removeItem();
                player.addItem(removed);
            }
        }
    }

    @Override
    protected void loadAdditional(ValueInput input) {
        super.loadAdditional(input);
        item = input.read(ITEM_KEY, ItemStack.CODEC).orElse(ItemStack.EMPTY);
    }

    @Override
    protected void saveAdditional(ValueOutput output) {
        super.saveAdditional(output);
        if (!item.isEmpty()) {
            output.store(ITEM_KEY, ItemStack.CODEC, item);
        }
    }

    @Override
    public CompoundTag getUpdateTag(HolderLookup.Provider registries) {
        return saveWithoutMetadata(registries);
    }

    @Override
    public @Nullable Packet<ClientGamePacketListener> getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }

    private void itemChanged() {
        boolean wasInserted = !item.isEmpty();
        if (level != null && level.getBlockState(getBlockPos()) == getBlockState()) {
            level.setBlock(getBlockPos(), getBlockState().setValue(StandBlock.HAS_ITEM, wasInserted), 2);
            level.gameEvent(GameEvent.BLOCK_CHANGE, getBlockPos(), GameEvent.Context.of(getBlockState()));
        }
    }

    @Override
    public Level level() {
        return getLevel();
    }

    @Override
    public Vec3 position() {
        return getBlockPos().getCenter();
    }

    @Override
    public float getVisualRotationYInDegrees() {
        return 0;
    }


}
