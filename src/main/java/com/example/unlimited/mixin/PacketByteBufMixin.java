package com.example.unlimited.mixin;

import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.network.PacketByteBuf;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;

@Mixin(PacketByteBuf.class)
public abstract class PacketByteBufMixin {

    /**
     * @author unlimitedstacks
     * @reason kirim jumlah item sebagai VarInt
     */
    @Overwrite
    public PacketByteBuf writeItemStack(ItemStack stack) {
        PacketByteBuf self = (PacketByteBuf) (Object) this;
        if (stack.isEmpty()) {
            self.writeBoolean(false);
        } else {
            self.writeBoolean(true);
            Item item = stack.getItem();
            self.writeVarInt(Item.getRawId(item));
            self.writeVarInt(stack.getCount());
            NbtCompound nbt = null;
            if (item.isDamageable() || item.isNbtSynced()) {
                nbt = stack.getNbt();
            }
            self.writeNbt(nbt);
        }
        return self;
    }

    /**
     * @author unlimitedstacks
     * @reason baca jumlah item sebagai VarInt
     */
    @Overwrite
    public ItemStack readItemStack() {
        PacketByteBuf self = (PacketByteBuf) (Object) this;
        if (!self.readBoolean()) {
            return ItemStack.EMPTY;
        }
        int id = self.readVarInt();
        int count = self.readVarInt();
        ItemStack stack = new ItemStack(Item.byRawId(id), count);
        stack.setNbt(self.readNbt());
        return stack;
    }
}
