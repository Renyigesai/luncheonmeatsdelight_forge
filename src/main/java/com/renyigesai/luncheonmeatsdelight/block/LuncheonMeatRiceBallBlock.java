package com.renyigesai.luncheonmeatsdelight.block;

import com.renyigesai.luncheonmeatsdelight.init.ModItems;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.pathfinder.PathComputationType;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import vectorwing.farmersdelight.common.utility.ItemUtils;

public class LuncheonMeatRiceBallBlock extends HorizontalDirectionalBlock {

    protected static final VoxelShape SHAPE = Block.box(3.0, 0.0, 3.0, 13.0, 2.0, 13.0);
    public static final IntegerProperty SLICE = IntegerProperty.create("slice",1,3);

    public LuncheonMeatRiceBallBlock(Properties p_49795_) {
        super(p_49795_);
        this.registerDefaultState(this.stateDefinition.any().setValue(FACING, Direction.WEST).setValue(SLICE, 3));
    }

    @Override
    public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return SHAPE;
    }

    @Override
    public InteractionResult use(BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hitResult) {
//        return consumeBite(level,pos,state,player,hand);
        if (!level.isClientSide){
            if (!Screen.hasShiftDown()){
                return take(level,pos,state,player);
            }else {
                return consumeBite(level,pos,state,player,hand);
            }
        }
        if (!Screen.hasShiftDown()){
            return take(level,pos,state,player);
        }else {
            return consumeBite(level,pos,state,player,hand);
        }
//        return super.use(state,level,pos,player,hand,hitResult);
    }

    public InteractionResult take(Level level, BlockPos pos, BlockState state,Player player){
        int slice = state.getValue(SLICE);
        Direction direction = player.getDirection().getOpposite();
        if (slice > 1) {
            level.setBlock(pos, state.setValue(SLICE, slice - 1), 2);
            player.getInventory().placeItemBackInInventory(new ItemStack(ModItems.LUNCHEON_MEAT_RICE_BALL.get()));
        }else {
            level.removeBlock(pos, true);
            level.playSound(null, pos, SoundEvents.WOOL_BREAK, SoundSource.PLAYERS, 0.8F, 0.8F);
            ItemUtils.spawnItemEntity(level, new ItemStack(Items.BOWL), (double) pos.getX() + 0.5, (double) pos.getY() + 0.3, (double) pos.getZ() + 0.5, (double) direction.getStepX() * 0.15, 0.05, (double) direction.getStepZ() * 0.15);
        }
        level.playSound(null, pos, SoundEvents.WOOL_STEP, SoundSource.PLAYERS, 0.8F, 0.8F);
        return InteractionResult.SUCCESS;
    }

    protected InteractionResult consumeBite(Level level, BlockPos pos, BlockState state, Player playerIn, InteractionHand pHand){
        int slice = state.getValue(SLICE);
        Direction direction = playerIn.getDirection().getOpposite();
        if (slice > 1){
            if (playerIn.canEat(false)) {
                level.setBlock(pos, state.setValue(SLICE, slice - 1), 2);
                playerIn.getFoodData().eat(8, 4.0F);
                level.playSound(null, pos, SoundEvents.GENERIC_EAT, SoundSource.PLAYERS, 0.8F, 0.8F);
                return InteractionResult.SUCCESS;
            }
        }else {
            level.removeBlock(pos, true);
            level.playSound(null, pos, SoundEvents.WOOL_BREAK, SoundSource.PLAYERS, 0.8F, 0.8F);
            ItemUtils.spawnItemEntity(level, new ItemStack(Items.BOWL), (double) pos.getX() + 0.5, (double) pos.getY() + 0.3, (double) pos.getZ() + 0.5, (double) direction.getStepX() * 0.15, 0.05, (double) direction.getStepZ() * 0.15);
            return InteractionResult.SUCCESS;
        }return InteractionResult.FAIL;

    }

    @Override
    public BlockState updateShape(BlockState stateIn, Direction facing, BlockState facingState, LevelAccessor level, BlockPos currentPos, BlockPos facingPos) {
        return facing == Direction.DOWN && !stateIn.canSurvive(level, currentPos) ? Blocks.AIR.defaultBlockState() : super.updateShape(stateIn, facing, facingState, level, currentPos, facingPos);
    }

    @Override
    public boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
        return level.getBlockState(pos.below()).isSolid();
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(FACING, SLICE);
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext pContext) {
        return this.defaultBlockState().setValue(FACING, pContext.getHorizontalDirection());
    }

    @Override
    public boolean hasAnalogOutputSignal(BlockState state) {return true;}

    @Override
    public boolean isPathfindable(BlockState state, BlockGetter level, BlockPos pos, PathComputationType type) {
        return false;
    }
}
