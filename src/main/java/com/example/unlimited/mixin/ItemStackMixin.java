package com.example.unlimited.mixin;

import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NbtCompound;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ItemStack.class)
public abstract class ItemStackMixin {
    @Shadow private int count;

    @Inject(method = "<init>(Lnet/minecraft/nbt/NbtCompound;)V", at = @At("RETURN"))
    private void unl$readCount(NbtCompound nbt, CallbackInfo ci) {
        if (nbt.contains("CountInt", 3)) {
            this.count = nbt.getInt("CountInt");
        }
    }

    @Inject(method = "writeNbt", at = @At("RETURN"))
    private void unl$writeCount(NbtCompound nbt, CallbackInfoReturnable<NbtCompound> cir) {
        if (this.count > 64) {
            nbt.putByte("Count", (byte) 64);
            nbt.putInt("CountInt", this.count);
        }
    }
}
