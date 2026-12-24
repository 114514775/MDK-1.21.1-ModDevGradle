package com.example.examplemod;

import net.minecraft.world.item.Item;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {
    // 1. 创建物品延迟注册器，绑定你的 MOD_ID
    public static final DeferredRegister.Items ITEMS = 
        DeferredRegister.createItems(ExampleMod.MOD_ID);

    // 2. 注册一个最简单物品，注册名为 "ice_ether"
    public static final DeferredItem<Item> ICE_ETHER = 
        ITEMS.registerSimpleItem("ice_ether");
}
