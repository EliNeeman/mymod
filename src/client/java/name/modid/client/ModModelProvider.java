package name.modid.client;

import name.modid.ModBlocks;
import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.client.data.models.model.TexturedModel;

public class ModModelProvider extends FabricModelProvider {

    public ModModelProvider(FabricPackOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockModelGenerators blockModelGenerator) {
        blockModelGenerator.family(ModBlocks.CEDAR_PLANKS)
                .slab(ModBlocks.CEDAR_SLAB)
                .stairs(ModBlocks.CEDAR_STAIRS)
                .fence(ModBlocks.CEDAR_FENCE)
                .fenceGate(ModBlocks.CEDAR_FENCE_GATE);

        blockModelGenerator.woodProvider(ModBlocks.CEDAR_LOG)
                .log(ModBlocks.CEDAR_LOG)
                .wood(ModBlocks.CEDAR_WOOD);

        blockModelGenerator.woodProvider(ModBlocks.STRIPPED_CEDAR_LOG)
                .log(ModBlocks.STRIPPED_CEDAR_LOG)
                .wood(ModBlocks.STRIPPED_CEDAR_WOOD);

        blockModelGenerator.createDoor(ModBlocks.CEDAR_DOOR);
        blockModelGenerator.createTrapdoor(ModBlocks.CEDAR_TRAPDOOR);

    }


    @Override
    public void generateItemModels(ItemModelGenerators itemModelGenerators) {
    }
}
