package com.example.wallpapershears;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class WallpaperShears implements ModInitializer {
    public static final String MOD_ID = "wallpapershears";

    public static final Item WALLPAPER_SHEARS = Registry.register(
            Registries.ITEM,
            new Identifier(MOD_ID, "wallpaper_shears"),
            new WallpaperShearsItem(new Item.Settings().maxDamage(238))
    );

    @Override
    public void onInitialize() {
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.TOOLS).register(content -> {
            content.add(WALLPAPER_SHEARS);
        });
    }
}
