package name.minecraft_plus_plus.block.custom;

import com.mojang.serialization.MapCodec;
import name.minecraft_plus_plus.tag.ModBlockTags;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.ScheduledTickAccess;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jspecify.annotations.Nullable;

import java.util.Map;

public class TrunkBlock extends DirectionalBlock implements SimpleWaterloggedBlock
{
    public static final MapCodec<TrunkBlock> CODEC = simpleCodec(TrunkBlock::new);
    public static final BooleanProperty HEAD_CONNECTED = BooleanProperty.create("head_connected");
    public static final BooleanProperty TAIL_CONNECTED = BooleanProperty.create("tail_connected");
    public static final EnumProperty<Positioning> POSITIONING = EnumProperty.create("positioning", Positioning.class);
    public static final BooleanProperty WATERLOGGED = BlockStateProperties.WATERLOGGED;
    private final Map<Direction, VoxelShape> SHAPES;

    /*
    ___________
    CONSTRUCTOR
    ¯¯¯¯¯¯¯¯¯¯¯
     */

    public TrunkBlock(Properties properties)
    {
        super(properties);

        this.SHAPES = Shapes.rotateAll(getBaseShape());

        this.registerDefaultState(this.defaultBlockState()
                .setValue(FACING, Direction.NORTH)
                .setValue(HEAD_CONNECTED, false)
                .setValue(TAIL_CONNECTED, false)
                .setValue(POSITIONING, Positioning.CENTER)
                .setValue(WATERLOGGED, false));
    }





    @Override
    public MapCodec<? extends DirectionalBlock> codec()
    {
        return CODEC;
    }

    /*
    ___________
    SHAPE
    ¯¯¯¯¯¯¯¯¯¯¯
    */

    protected VoxelShape getBaseShape()
    {
        return Block.cube(8,8,16);
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context)
    {
        return SHAPES.get(state.getValue(FACING));
    }


    /*
    __________
    BLOCKSTATE
    ¯¯¯¯¯¯¯¯¯¯
     */

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder)
    {
        builder.add(FACING, HEAD_CONNECTED, TAIL_CONNECTED, POSITIONING, WATERLOGGED);
    }

    @Override
    public @Nullable BlockState getStateForPlacement(BlockPlaceContext context)
    {
        FluidState replacedFluidState = context.getLevel().getFluidState(context.getClickedPos());
        boolean isWaterSource = replacedFluidState.is(Fluids.WATER);

        BlockPos pos = context.getClickedPos();
        Direction direction = context.getClickedFace();

        return this.defaultBlockState()
                .setValue(FACING, context.getClickedFace())
                .setValue(HEAD_CONNECTED, isHeadConnected(context.getLevel(), pos, direction))
                .setValue(TAIL_CONNECTED, isTailConnected(context.getLevel(), pos, direction))
                .setValue(WATERLOGGED, isWaterSource);
    }

    @Override
    protected BlockState updateShape(BlockState state, LevelReader level, ScheduledTickAccess ticks, BlockPos pos, Direction directionToNeighbour, BlockPos neighbourPos, BlockState neighbourState, RandomSource random)
    {
        if (state.getValue(WATERLOGGED))
        {
            ticks.scheduleTick(pos, Fluids.WATER, Fluids.WATER.getTickDelay(level));
        }

        Direction facing = state.getValue(FACING);

        return state
                .setValue(HEAD_CONNECTED, isHeadConnected(level, pos, facing))
                .setValue(TAIL_CONNECTED, isTailConnected(level,pos,facing));

    }

    @Override
    protected FluidState getFluidState(BlockState state)
    {
        return state.getValue(WATERLOGGED) ? Fluids.WATER.getSource(false) : super.getFluidState(state);
    }

    /*
    ___________
    OTHER LOGIC
    ¯¯¯¯¯¯¯¯¯¯¯
     */

    public boolean isConnectable(BlockState state)
    {
        return state.is(ModBlockTags.TRUNK_CONNECTABLE);
    }

    public boolean isHeadConnected(final LevelReader levelReader, BlockPos pos, Direction direction)
    {
        final BlockState state = levelReader.getBlockState(pos.relative(direction));
        return isConnectable(state) && state.getValue(FACING).getAxis() != direction.getAxis();
    }

    public boolean isTailConnected(final LevelReader levelReader, BlockPos pos, Direction direction)
    {
        final BlockState state = levelReader.getBlockState(pos.relative(direction.getOpposite()));
        return isConnectable(state) && state.getValue(FACING).getAxis() != direction.getAxis();
    }

    @Override
    protected BlockState rotate(BlockState state, Rotation rotation)
    {
        return state.setValue(FACING, rotation.rotate(state.getValue(FACING)));
    }

    @Override
    protected BlockState mirror(BlockState state, Mirror mirror)
    {
        return state.rotate(mirror.getRotation(state.getValue(FACING)));
    }

}
