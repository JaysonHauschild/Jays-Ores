package com.hauschildsoftware.jaysores;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {

    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(JaysOresMod.MODID);

    public static final DeferredItem<Item> SILVER_INGOT = ITEMS.register("silver_ingot", registryName -> new Item(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, registryName))));
    public static final DeferredItem<Item> RAW_SILVER = ITEMS.register("raw_silver", registryName -> new Item(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, registryName))));

    public static void register(IEventBus modEventBus) {
        ITEMS.register(modEventBus);
    }
}
