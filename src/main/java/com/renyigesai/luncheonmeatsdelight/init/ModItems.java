package com.renyigesai.luncheonmeatsdelight.init;

import com.renyigesai.luncheonmeatsdelight.LuncheonmeatsdelightMod;
import com.renyigesai.luncheonmeatsdelight.fluid.ModFluids;
import com.renyigesai.luncheonmeatsdelight.item.LuncheonMeatItem;
import net.minecraft.world.item.BucketItem;
import net.minecraft.world.item.Item;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.RegistryObject;

public class ModItems {

    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, LuncheonmeatsdelightMod.MODID);

    public static final RegistryObject<Item> LUNCHEON_MEATS = ITEMS.register("luncheon_meat",
            () -> new Item(new Item.Properties().food(ModFoods.LUNCHEON_MEATS)));

    public static final RegistryObject<Item> FRY_LUNCHEON_MEAT = ITEMS.register("fry_luncheon_meat",
            () -> new Item(new Item.Properties().food(ModFoods.FRY_LUNCHEON_MEAT)));

    public static final RegistryObject<Item> LUNCHEON_MEAT_CAN_RAW = ITEMS.register("luncheon_meat_can_raw",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> CAN_SHELL = ITEMS.register("can_shell",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> CAN_SHELL_ABANDON = ITEMS.register("can_shell_abandon",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> MINCED_PORK = ITEMS.register("minced_pork",
            () -> new Item(new Item.Properties().food(ModFoods.MINCED_PORK)));

    public static final RegistryObject<Item> CAN_SHELL_DOUGH = ITEMS.register("can_shell_dough",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> SLICED_TOAST = ITEMS.register("sliced_toast",
            () -> new Item(new Item.Properties().food(ModFoods.SLICED_TOAST)));

    public static final RegistryObject<Item> LUNCHEON_MEAT_SANDWICH = ITEMS.register("luncheon_meat_sandwich",
            () -> new Item(new Item.Properties().food(ModFoods.LUNCHEON_MEAT_SANDWICH)));

    public static final RegistryObject<Item> FLESH_MUD_BUCKET = ITEMS.register("flesh_mud_bucket",
            () -> new BucketItem(ModFluids.FLESH_MUD, new Item.Properties()));

    public static final RegistryObject<Item> LUNCHEON_MEAT_RICE_BALL = ITEMS.register("luncheon_meat_rice_ball",
            () -> new Item(new Item.Properties().food(ModFoods.LUNCHEON_MEAT_RICE_BALL)));

    public static final RegistryObject<Item> LUNCHEON_MEAT_CAN = ITEMS.register("luncheon_meat_can",
            () -> new LuncheonMeatItem(ModBlocks.LUNCHEON_MEAT_CAN.get(),new Item.Properties(),LUNCHEON_MEATS,CAN_SHELL));

    //luncheon_meat_rice_ball

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }


}
