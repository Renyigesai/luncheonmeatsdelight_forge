package com.renyigesai.luncheonmeatsdelight.item;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.ItemTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.UseAnim;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import vectorwing.farmersdelight.common.tag.ModTags;

import java.util.function.Supplier;

public class LuncheonMeatItem extends BlockItem {
    public final Supplier<Item> spawnLuncheonMeat;
    public final Supplier<Item> canItem;

    public LuncheonMeatItem(Block block, Properties properties, Supplier<Item> spawnLuncheonMeat, Supplier<Item> canItem) {
        super(block, properties);
        this.spawnLuncheonMeat = spawnLuncheonMeat;
        this.canItem = canItem;
    }

    public Item getSpawnLuncheonMeat() {
        return spawnLuncheonMeat.get();
    }

    public Item getCanItem() {
        return canItem.get();
    }

    @Override
    public int getUseDuration(ItemStack p_41454_) {
        return 20;
    }


    @Override
    public UseAnim getUseAnimation(ItemStack stack) {
        return UseAnim.BOW;
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand usedHand) {
        ItemStack mainHandItem = player.getMainHandItem();
        ItemStack offhandItem = player.getOffhandItem();
        if (mainHandItem.getItem() instanceof LuncheonMeatItem && isKnifeItem(offhandItem)) {
            player.startUsingItem(usedHand);
            return new InteractionResultHolder(InteractionResult.SUCCESS, player.getItemInHand(usedHand));
        }
        return super.use(level, player, usedHand);
    }

    @Override
    public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity livingEntity) {
        if (livingEntity instanceof Player player && stack.getItem() instanceof LuncheonMeatItem luncheonMeatItem) {
            player.getInventory().placeItemBackInInventory(new ItemStack(luncheonMeatItem.getCanItem()));
            player.getInventory().placeItemBackInInventory(new ItemStack(luncheonMeatItem.getSpawnLuncheonMeat(), 4));
            if (!player.getAbilities().instabuild) {
                stack.shrink(1);
                player.getOffhandItem().hurtAndBreak(1, player, (p_41300_) -> p_41300_.broadcastBreakEvent(EquipmentSlot.OFFHAND));
            }
            player.getCooldowns().addCooldown(this,10);
            level.playSound(null, player.getOnPos(), SoundEvents.LANTERN_BREAK, SoundSource.PLAYERS, 0.8F, 0.8F);
        }
        return super.finishUsingItem(stack, level, livingEntity);
    }

    public boolean isKnifeItem(ItemStack itemStack) {
        return itemStack.is(ModTags.KNIVES) || itemStack.is(ItemTags.create(new ResourceLocation ("forge:tools/knives")));
    }
}
