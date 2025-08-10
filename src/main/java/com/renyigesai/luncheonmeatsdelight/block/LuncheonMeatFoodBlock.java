package com.renyigesai.luncheonmeatsdelight.block;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.pathfinder.PathComputationType;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import vectorwing.farmersdelight.common.tag.ModTags;
import vectorwing.farmersdelight.common.utility.ItemUtils;

import java.util.function.Supplier;

public class LuncheonMeatFoodBlock extends Block {
    public final Supplier<Item> spawnluncheonmeat;
    public final Supplier<Item> can;
    public static final DirectionProperty FACING = BlockStateProperties.HORIZONTAL_FACING;
    public static final IntegerProperty PILE = IntegerProperty.create("pile",1,4);
    public static final IntegerProperty CUT = IntegerProperty.create("cut",1,2);
    protected static final VoxelShape X_SHAPE = Block.box(6.0D, 0.0D, 5.0D, 10.0D, 4.0D, 11.0D);
    protected static final VoxelShape Z_SHAPE = Block.box(5.0D, 0.0D, 6.0D, 11.0D, 4.0D, 10.0D);
    private static final VoxelShape X_AXIS_SHAPE = Shapes.or(X_SHAPE);
    private static final VoxelShape Z_AXIS_SHAPE = Shapes.or(Z_SHAPE);
    protected static final VoxelShape SHAPE = Block.box(1.0D, 0.0D, 1.0D, 15.0D, 4.0D, 15.0D);

    public LuncheonMeatFoodBlock(Properties p_49795_, Supplier<Item> spawnluncheonmeat, Supplier<Item> can) {
        super(p_49795_);
        this.spawnluncheonmeat = spawnluncheonmeat;
        this.can = can;
        this.registerDefaultState(this.stateDefinition.any().setValue(PILE, 1).setValue(CUT,2).setValue(FACING,Direction.NORTH));
    }

    public ItemStack getSpawnCan() {
        return new ItemStack(this.can.get());
    }

    public ItemStack getSpawnLuncheonMeat() {
        return new ItemStack(this.spawnluncheonmeat.get());
    }

    public int getMaxCut() {
        return 2;
    }

    @Override
    public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        Direction direction = state.getValue(FACING);
        int pile = state.getValue(PILE);
        if (pile > 1){
            return SHAPE;
        }
        return direction.getAxis() == Direction.Axis.X ? X_AXIS_SHAPE : Z_AXIS_SHAPE;
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext pContext) {
        return this.defaultBlockState().setValue(FACING, pContext.getHorizontalDirection());
    }

    @Override
    public InteractionResult use(BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hitResult) {
        ItemStack heldStack = player.getItemInHand(hand);
        int pile = state.getValue(PILE);
        int cut = state.getValue(CUT);
        if (level.isClientSide) {
            if (heldStack.is(ModTags.KNIVES) && pile == 1) {
                return cut(level,pos,state,player,hand);
            }else if ( cut == 2 && heldStack.is(asItem()) && pile < 4){
                return pileUp(state,level,pos,player,hand,hitResult);
            }else {
                return InteractionResult.FAIL;
            }
        }
        if (heldStack.is(ModTags.KNIVES) && pile == 1) {
            return cut(level,pos,state,player,hand);
        }else if ( cut == 2 && heldStack.is(asItem()) && pile < 4){
            heldStack.shrink(1);
            return pileUp(state,level,pos,player,hand,hitResult);
        }else {
            return InteractionResult.FAIL;
        }

    }

    public InteractionResult pileUp(BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hit){
        int pile = state.getValue(PILE);
        level.setBlock(pos, state.setValue(PILE, pile + 1), 2);
        level.playSound(null, pos, SoundEvents.LANTERN_STEP, SoundSource.PLAYERS, 0.8F, 0.8F);
        return InteractionResult.SUCCESS;
    }

    protected  InteractionResult cut (Level level, BlockPos pos, BlockState state, Player playerIn, InteractionHand pHand){
        Direction direction = playerIn.getDirection().getOpposite();
        int cut = state.getValue(CUT);
        if ( cut > 1){
            level.setBlock(pos, state.setValue(CUT, cut - 1), 2);
        }else {
            level.removeBlock(pos, false);
            for (int i = 0; i <= 3; i++) {
                ItemUtils.spawnItemEntity(level, this.getSpawnLuncheonMeat(), (double) pos.getX() + 0.5, (double) pos.getY() + 0.3, (double) pos.getZ() + 0.5, (double) direction.getStepX() * 0.15, 0.05, (double) direction.getStepZ() * 0.15);
            }
            ItemUtils.spawnItemEntity(level, this.getSpawnCan(), (double)pos.getX() + 0.5, (double)pos.getY() + 0.3, (double)pos.getZ() + 0.5, (double)direction.getStepX() * 0.15, 0.05, (double)direction.getStepZ() * 0.15);
        }level.playSound(null, pos, SoundEvents.LANTERN_BREAK, SoundSource.PLAYERS, 0.8F, 0.8F);
        return InteractionResult.SUCCESS;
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
        builder.add(FACING, PILE, CUT);}

    @Override
    public boolean hasAnalogOutputSignal(BlockState state) {return true;}

    @Override
    public boolean isPathfindable(BlockState state, BlockGetter level, BlockPos pos, PathComputationType type) {
        return false;
    }
}