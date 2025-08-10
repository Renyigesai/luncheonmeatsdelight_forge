package com.renyigesai.luncheonmeatsdelight.fluid;

import com.renyigesai.luncheonmeatsdelight.LuncheonmeatsdelightMod;
import net.minecraftforge.fluids.FluidType;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModFluidTypes {
    public static final DeferredRegister<FluidType> REGISTRY = DeferredRegister.create(ForgeRegistries.Keys.FLUID_TYPES, LuncheonmeatsdelightMod.MODID);
    public static final RegistryObject<FluidType> FLESH_MUD_TYPE = REGISTRY.register("flesh_mud", () -> new FleshMudFluidType());
}
