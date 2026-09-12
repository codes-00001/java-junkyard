package name.minecraft_plus_plus.block;

import name.minecraft_plus_plus.block.custom.BloomshroomBlock;
import name.minecraft_plus_plus.block.custom.BranchBlock;
import name.minecraft_plus_plus.block.custom.PebbleBlock;
import name.minecraft_plus_plus.block.custom.TrunkBlock;
import name.minecraft_plus_plus.sound.ModSoundType;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.references.BlockItemId;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.material.PushReaction;

import java.util.function.Function;

public class ModBlocks
{
    public static final Block SPRUCE_TRUNK = register(ModBlockItemIds.SPRUCE_TRUNK, TrunkBlock::new, trunkAndBranchProperties(SoundType.WOOD));
    public static final Block WOODED_SPRUCE_TRUNK = register(ModBlockItemIds.WOODED_SPRUCE_TRUNK, TrunkBlock::new, trunkAndBranchProperties(SoundType.WOOD));

    public static final Block SPRUCE_BRANCH = register(ModBlockItemIds.SPRUCE_BRANCH, BranchBlock::new, trunkAndBranchProperties(SoundType.WOOD));
    public static final Block WOODED_SPRUCE_BRANCH = register(ModBlockItemIds.WOODED_SPRUCE_BRANCH, BranchBlock::new, trunkAndBranchProperties(SoundType.WOOD));

    public static final Block SLATE = register(ModBlockItemIds.SLATE, Block::new, BlockBehaviour.Properties.of().requiresCorrectToolForDrops().sound(SoundType.BASALT));
    public static final Block SHALE = register(ModBlockItemIds.SHALE, Block::new, BlockBehaviour.Properties.of().requiresCorrectToolForDrops().sound(SoundType.BASALT));

    public static final Block CREEPER_MOSS = register(ModBlockItemIds.CREEPER_MOSS_BLOCK, Block::new, BlockBehaviour.Properties.of().sound(SoundType.MOSS));
    public static final Block CREEPER_MOSS_SLAB = registerSlab(ModBlockItemIds.CREEPER_MOSS_SLAB, CREEPER_MOSS);
    public static final Block CREEPER_MOSS_STAIRS = registerStair(ModBlockItemIds.CREEPER_MOSS_STAIRS, CREEPER_MOSS);

    public static final Block SILT = register(ModBlockItemIds.SILT, Block::new, BlockBehaviour.Properties.of().sound(SoundType.ROOTED_DIRT));
    public static final Block BROWN_MUD = register(ModBlockItemIds.BROWN_MUD, MudBlock::new, BlockBehaviour.Properties.of().sound(SoundType.ROOTED_DIRT));

    public static final Block TEST_BLOCK = register(ModBlockItemIds.TEST_BLOCK, Block::new, BlockBehaviour.Properties.of().sound(SoundType.STONE));

    public static final Block TEST_PEBBLE = register(ModBlockItemIds.TEST_PEBBLE, PebbleBlock::new, BlockBehaviour.Properties.of()
            .sound(ModSoundType.CRACK)
            .noCollision()
            .instabreak()
            .pushReaction(PushReaction.DESTROY));

    public static final Block YELLOW_BLOOMSHROOM = register(ModBlockItemIds.YELLOW_BLOOMSHROOM, BloomshroomBlock::new, BlockBehaviour.Properties.of()
            .sound(SoundType.SHROOMLIGHT)
            .noCollision()
            .instabreak()
            .pushReaction(PushReaction.DESTROY));

    public static BlockBehaviour.Properties trunkAndBranchProperties(final SoundType soundType)
    {
        return BlockBehaviour.Properties.of()
                .instrument(NoteBlockInstrument.BASS)
                .strength(1.5F)
                .sound(soundType)
                .ignitedByLava();
    }

    private static Block registerSlab(final BlockItemId id, final Block base)
    {
        return register(id, SlabBlock::new, BlockBehaviour.Properties.ofLegacyCopy(base));
    }

    private static Block registerStair(final BlockItemId id, final Block base)
    {
        return register(id, p -> new StairBlock(base.defaultBlockState(), p), BlockBehaviour.Properties.ofFullCopy(base));
    }

    private static Block register(BlockItemId id, Function<BlockBehaviour.Properties, Block> blockFactory, BlockBehaviour.Properties properties)
    {
        Block block = register(id.block(), blockFactory, properties);

        BlockItem blockItem = new BlockItem(block, new Item.Properties().useBlockDescriptionPrefix().setId(id.item()));
        Registry.register(BuiltInRegistries.ITEM, id.item(), blockItem);

        return block;
    }

    private static Block register(ResourceKey<Block> id, Function<BlockBehaviour.Properties, Block> blockFactory, BlockBehaviour.Properties properties)
    {
        Block block = blockFactory.apply(properties.setId(id));

        return Registry.register(BuiltInRegistries.BLOCK, id, block);
    }

    public static void initialize()
    {

    }
}
