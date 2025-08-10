package com.renyigesai.luncheonmeatsdelight.init;

import com.renyigesai.luncheonmeatsdelight.LuncheonmeatsdelightMod;
import com.renyigesai.luncheonmeatsdelight.block.*;
import com.renyigesai.luncheonmeatsdelight.fluid.ModFluids;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.util.function.Supplier;

public class ModBlocks {

    public static final DeferredRegister<Block> BLOCKS =
            DeferredRegister.create(ForgeRegistries.BLOCKS, LuncheonmeatsdelightMod.MODID);

    public static final RegistryObject<Block> LUNCHEON_MEAT_CAN = registerBlock("luncheon_meat_can",
            () -> new LuncheonMeatFoodBlock(BlockBehaviour.Properties.of().sound(SoundType.LANTERN),ModItems.LUNCHEON_MEATS,ModItems.CAN_SHELL_ABANDON));

    public static final RegistryObject<Block> CAN_SHELL_SMALL_TOAST = registerBlock("can_shell_small_toast",
            () -> new CanShellSmallToastBlock(BlockBehaviour.Properties.of().sound(SoundType.LANTERN)));

    public static final RegistryObject<Block> SMALL_TOAST = registerBlock("small_toast",
            () -> new SmallToastBlock(BlockBehaviour.Properties.of().sound(SoundType.WOOL)));

    public static final RegistryObject<Block> FRIED_EGG_LUNCHEON_MEAT = registerBlock("fried_egg_luncheon_meat",
            () -> new FriedEggLuncheonMeatBlock(BlockBehaviour.Properties.of().sound(SoundType.WOOL),Items.BOWL));

    public static final RegistryObject<LiquidBlock> FLESH_MUD_BLOCK = BLOCKS.register("flesh_mud_block",
            () -> new LiquidBlock(ModFluids.FLESH_MUD,BlockBehaviour.Properties.copy(Blocks.WATER)));

    public static final RegistryObject<Block> LUNCHEON_MEAT_RICE_BALL_BLOCK = registerBlock("luncheon_meat_rice_ball_block",
            () -> new LuncheonMeatRiceBallBlock(BlockBehaviour.Properties.of().sound(SoundType.WOOL)));


    private static <T extends Block> RegistryObject<T> registerBlock(String name, Supplier<T> block) {
        RegistryObject<T> toReturn = BLOCKS.register(name, block);
        registerBlockItem(name, toReturn);
        return toReturn;
    }

    private static <T extends Block> RegistryObject<Item> registerBlockItem(String name, RegistryObject<T> block) {
        return ModItems.ITEMS.register(name, () -> new BlockItem(block.get(), new Item.Properties()));
    }

    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
    }

}
