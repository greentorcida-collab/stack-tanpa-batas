package com.example.unlimited.mixin;

import com.example.unlimited.Limit;
import net.minecraft.block.entity.LockableContainerBlockEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.inventory.DoubleInventory;
import net.minecraft.inventory.SimpleInventory;
import org.spongepowered.asm.mixin.Mixin;

@Mixin({PlayerInventory.class, SimpleInventory.class, DoubleInventory.class, LockableContainerBlockEntity.class})
public abstract class InventoryMixin {
    public int getMaxCountPerStack() {
        return Limit.MAX;
    }
}
