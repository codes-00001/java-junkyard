package name.minecraft_plus_plus.block.custom;

import com.mojang.serialization.MapCodec;
import name.minecraft_plus_plus.tag.ModBlockTags;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.DirectionalBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.VoxelShape;

public class BranchBlock extends TrunkBlock
{
    public static final MapCodec<BranchBlock> CODEC = simpleCodec(BranchBlock::new);

    public BranchBlock(Properties properties)
    {
        super(properties);
    }

    @Override
    protected VoxelShape getBaseShape()
    {
        return Block.cube(4,4,16);
    }

    @Override
    public MapCodec<? extends DirectionalBlock> codec()
    {
        return CODEC;
    }

    @Override
    public boolean isConnectable(BlockState state) {
        return state.is(ModBlockTags.TRUNK_CONNECTABLE) || state.is(ModBlockTags.BRANCH_CONNECTABLE);
    }
}
