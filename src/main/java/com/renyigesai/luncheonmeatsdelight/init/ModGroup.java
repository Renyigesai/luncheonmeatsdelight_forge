package com.renyigesai.luncheonmeatsdelight.init;

import com.renyigesai.luncheonmeatsdelight.LuncheonmeatsdelightMod;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class ModGroup {
    public static final DeferredRegister<CreativeModeTab> REGISTER =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, LuncheonmeatsdelightMod.MODID);
    public static final RegistryObject<CreativeModeTab> LUNCHEONMEATSDELIGHT_TAB = REGISTER.register("luncheonmeatsdelight_tab",() ->
            CreativeModeTab.builder().icon(()-> new ItemStack(ModBlocks.LUNCHEON_MEAT_CAN.get()))
                    .title(Component.translatable("creativetab_luncheonmeatsdelight_tab"))
                    .displayItems(((itemDisplayParameters, output) -> {
                        output.accept(ModItems.CAN_SHELL.get());
                        output.accept(ModItems.CAN_SHELL_ABANDON.get());
                        output.accept(ModItems.MINCED_PORK.get());
                        output.accept(ModItems.LUNCHEON_MEAT_CAN_RAW.get());
                        output.accept(ModBlocks.LUNCHEON_MEAT_CAN.get());
                        output.accept(ModItems.LUNCHEON_MEATS.get());
                        output.accept(ModItems.FRY_LUNCHEON_MEAT.get());
                        output.accept(ModItems.CAN_SHELL_DOUGH.get());
                        output.accept(ModBlocks.CAN_SHELL_SMALL_TOAST.get());
                        output.accept(ModBlocks.SMALL_TOAST.get());
                        output.accept(ModItems.SLICED_TOAST.get());
                        output.accept(ModItems.LUNCHEON_MEAT_SANDWICH.get());
                        output.accept(ModItems.LUNCHEON_MEAT_RICE_BALL.get());
                        output.accept(ModBlocks.LUNCHEON_MEAT_RICE_BALL_BLOCK.get());
                        output.accept(ModBlocks.FRIED_EGG_LUNCHEON_MEAT.get());
                    }))
                    .build());
}
