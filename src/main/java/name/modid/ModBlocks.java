package name.modid;

import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.fabricmc.fabric.api.object.builder.v1.block.type.WoodTypeBuilder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.references.BlockItemId;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.WoodType;

import java.util.function.Function;

public class ModBlocks {
    private static Block register(BlockItemId id, Function<BlockBehaviour.Properties, Block> blockFactory, BlockBehaviour.Properties properties) {
        // Create the block instance
        Block block = register(id.block(), blockFactory, properties);

        // Create the block item instance
        BlockItem blockItem = new BlockItem(block, new Item.Properties().useBlockDescriptionPrefix().setId(id.item()));
        Registry.register(BuiltInRegistries.ITEM, id.item(), blockItem);

        return block;
    }

    private static Block register(ResourceKey<Block> id, Function<BlockBehaviour.Properties, Block> blockFactory, BlockBehaviour.Properties properties) {
        // Create the block instance
        Block block = blockFactory.apply(properties.setId(id));

        return Registry.register(BuiltInRegistries.BLOCK, id, block);
    }

    public static void initialize() {
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.BUILDING_BLOCKS).register((creativeTab) -> {
            creativeTab.accept(ModBlocks.CEDAR_DOOR.asItem());
        });
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.BUILDING_BLOCKS).register((creativeTab) -> {
            creativeTab.accept(ModBlocks.CEDAR_FENCE.asItem());
        });
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.BUILDING_BLOCKS).register((creativeTab) -> {
            creativeTab.accept(ModBlocks.CEDAR_FENCE_GATE.asItem());
        });
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.BUILDING_BLOCKS).register((creativeTab) -> {
            creativeTab.accept(ModBlocks.CEDAR_LOG.asItem());
        });
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.BUILDING_BLOCKS).register((creativeTab) -> {
            creativeTab.accept(ModBlocks.CEDAR_PLANKS.asItem());
        });
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.BUILDING_BLOCKS).register((creativeTab) -> {
            creativeTab.accept(ModBlocks.CEDAR_SLAB.asItem());
        });
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.BUILDING_BLOCKS).register((creativeTab) -> {
            creativeTab.accept(ModBlocks.CEDAR_STAIRS.asItem());
        });
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.BUILDING_BLOCKS).register((creativeTab) -> {
            creativeTab.accept(ModBlocks.CEDAR_TRAPDOOR.asItem());
        });
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.BUILDING_BLOCKS).register((creativeTab) -> {
            creativeTab.accept(ModBlocks.CEDAR_WOOD.asItem());
        });
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.BUILDING_BLOCKS).register((creativeTab) -> {
            creativeTab.accept(ModBlocks.STRIPPED_CEDAR_LOG.asItem());
        });
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.BUILDING_BLOCKS).register((creativeTab) -> {
            creativeTab.accept(ModBlocks.STRIPPED_CEDAR_WOOD.asItem());
        });
    }
    public static final Identifier CEDAR_ID = MyMod.id("cedar");
    static WoodTypeBuilder cedarBuilder = WoodTypeBuilder.copyOf(WoodType.ACACIA);
    static WoodType CEDAR = cedarBuilder.build(CEDAR_ID,BlockSetType.DEFAULT_WOOD);



    public static final Block CEDAR_DOOR = register(
            ModBlockItemIds.CEDAR_DOOR,
            p -> new DoorBlock(BlockSetType.DEFAULT_WOOD, p),
            BlockBehaviour.Properties.ofFullCopy(Blocks.ACACIA_DOOR)
    );

    public static final Block CEDAR_FENCE = register(
            ModBlockItemIds.CEDAR_FENCE,
            FenceBlock::new,
            BlockBehaviour.Properties.ofFullCopy(Blocks.ACACIA_FENCE)
    );

    public static final Block CEDAR_FENCE_GATE = register(
            ModBlockItemIds.CEDAR_FENCE_GATE,
            p -> new FenceGateBlock(CEDAR, p),
            BlockBehaviour.Properties.ofFullCopy(Blocks.ACACIA_FENCE_GATE)
    );

    public static final Block CEDAR_LOG = register(
            ModBlockItemIds.CEDAR_LOG,
            RotatedPillarBlock::new,
            BlockBehaviour.Properties.ofFullCopy(Blocks.ACACIA_LOG)
    );

    public static final Block CEDAR_PLANKS = register(
            ModBlockItemIds.CEDAR_PLANKS,
            Block::new,
            BlockBehaviour.Properties.ofFullCopy(Blocks.ACACIA_PLANKS)
    );


    public static final Block CEDAR_SLAB = register(
            ModBlockItemIds.CEDAR_SLAB,
            SlabBlock::new,
            BlockBehaviour.Properties.ofFullCopy(Blocks.ACACIA_SLAB)
    );

    public static final Block CEDAR_STAIRS = register(
            ModBlockItemIds.CEDAR_STAIRS,
            p -> new StairBlock(Blocks.ACACIA_STAIRS.defaultBlockState(), p),
            BlockBehaviour.Properties.ofFullCopy(Blocks.ACACIA_STAIRS)
    );


    public static final Block CEDAR_TRAPDOOR = register(
            ModBlockItemIds.CEDAR_TRAPDOOR,
            p -> new TrapDoorBlock(BlockSetType.DEFAULT_WOOD,p),
            BlockBehaviour.Properties.ofFullCopy(Blocks.ACACIA_TRAPDOOR)
    );


    public static final Block CEDAR_WOOD = register(
            ModBlockItemIds.CEDAR_WOOD,
            RotatedPillarBlock::new,
            BlockBehaviour.Properties.ofFullCopy(Blocks.ACACIA_WOOD)
    );


    public static final Block STRIPPED_CEDAR_LOG = register(
            ModBlockItemIds.STRIPPED_CEDAR_LOG,
            RotatedPillarBlock::new,
            BlockBehaviour.Properties.ofFullCopy(Blocks.STRIPPED_ACACIA_LOG)
    );

    public static final Block STRIPPED_CEDAR_WOOD = register(
            ModBlockItemIds.STRIPPED_CEDAR_WOOD,
            RotatedPillarBlock::new,
            BlockBehaviour.Properties.ofFullCopy(Blocks.STRIPPED_ACACIA_WOOD)
    );
}