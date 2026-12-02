package com.example.unlimited.mixin;

import com.example.unlimited.Limit;
import net.minecraft.item.Item;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Item.class)
public class ItemMixin {
    @Inject(method = "getMaxCount", at = @At("RETURN"), cancellable = true)
    private void unl$maxCount(CallbackInfoReturnable<Integer> cir) {
        if (cir.getReturnValue() > 1) {
            cir.setReturnValue(Limit.MAX);
        }
    }
}
