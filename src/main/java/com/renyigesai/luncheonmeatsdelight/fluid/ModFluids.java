package com.renyigesai.luncheonmeatsdelight.fluid;

import com.renyigesai.luncheonmeatsdelight.LuncheonmeatsdelightMod;
import net.minecraft.world.level.material.FlowingFluid;
import net.minecraft.world.level.material.Fluid;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public abstract class ModFluids {
    public static final DeferredRegister<Fluid> REGISTRY = DeferredRegister.create(ForgeRegistries.FLUIDS, LuncheonmeatsdelightMod.MODID);
    public static final RegistryObject<FlowingFluid> FLESH_MUD = REGISTRY.register("flesh_mud", () -> new FleshMudFluid.Source() {
    });
    public static final RegistryObject<FlowingFluid> FLOWING_FLESH_MUD = REGISTRY.register("flowing_flesh_mud", () -> new FleshMudFluid.Flowing());
}

