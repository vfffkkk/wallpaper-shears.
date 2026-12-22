package com.example.wallpapershears;

import net.minecraft.block.BlockState;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ShearsItem;
import net.minecraft.registry.Registries;
import net.minecraft.util.Identifier;

public class WallpaperShearsItem extends ShearsItem {
    public WallpaperShearsItem(Settings settings) {
        super(settings);
    }

    @Override
    public float getMiningSpeedMultiplier(ItemStack stack, BlockState state) {
        Identifier blockId = Registries.BLOCK.getId(state.getBlock());
        if (blockId.getNamespace().equals("luphieclutteredmod") && blockId.getPath().contains("wallpaper")) {
            return 25.0F;
        }
        return super.getMiningSpeedMultiplier(stack, state);
    }
}
