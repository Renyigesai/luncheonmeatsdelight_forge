package com.renyigesai.luncheonmeatsdelight.init;

import net.minecraft.world.food.FoodProperties;

public class ModFoods {

    public static final FoodProperties LUNCHEON_MEATS = new FoodProperties.Builder().nutrition(3).fast()
            .saturationMod(0.6f).build();

    public static final FoodProperties FRY_LUNCHEON_MEAT = new FoodProperties.Builder().nutrition(4).fast()
            .saturationMod(1.2f).build();

    public static final FoodProperties MINCED_PORK = new FoodProperties.Builder().nutrition(1)
            .saturationMod(1.5f).build();

    public static final FoodProperties SLICED_TOAST = new FoodProperties.Builder().nutrition(4)
            .saturationMod(0.5f).build();

    public static final FoodProperties LUNCHEON_MEAT_SANDWICH = new FoodProperties.Builder().nutrition(8)
            .saturationMod(1.0f).build();

    public static final FoodProperties LUNCHEON_MEAT_RICE_BALL = new FoodProperties.Builder().nutrition(8)
            .saturationMod(0.5f).build();

}
