package com.renyigesai.luncheonmeatsdelight.fluid;

import com.renyigesai.luncheonmeatsdelight.init.ModBlocks;
import com.renyigesai.luncheonmeatsdelight.init.ModItems;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.FluidState;
import net.minecraftforge.fluids.ForgeFlowingFluid;

public abstract class FleshMudFluid extends ForgeFlowingFluid {
    public static final ForgeFlowingFluid.Properties PROPERTIES = new ForgeFlowingFluid.Properties(() -> ModFluidTypes.FLESH_MUD_TYPE.get(), () -> ModFluids.FLESH_MUD.get(),
            () -> ModFluids.FLOWING_FLESH_MUD.get()).explosionResistance(100f).bucket(() -> ModItems.FLESH_MUD_BUCKET.get())
            .block(() -> ModBlocks.FLESH_MUD_BLOCK.get());

    private FleshMudFluid() {
        super(PROPERTIES);
    }

    public static class Source extends FleshMudFluid {
        public int getAmount(FluidState state) {
            return 8;
        }

        public boolean isSource(FluidState state) {
            return true;
        }
    }

    public static class Flowing extends FleshMudFluid {
        protected void createFluidStateDefinition(StateDefinition.Builder<Fluid, FluidState> builder) {
            super.createFluidStateDefinition(builder);
            builder.add(LEVEL);
        }

        public int getAmount(FluidState state) {
            return state.getValue(LEVEL);
        }

        public boolean isSource(FluidState state) {
            return false;
        }
    }
}
