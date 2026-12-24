package name.modid.client;

import name.modid.ModBlocks;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricLanguageProvider;
import net.minecraft.core.HolderLookup;
import org.jspecify.annotations.NonNull;

import java.util.concurrent.CompletableFuture;

public class ModLanguageProvider extends FabricLanguageProvider {
    protected ModLanguageProvider(FabricPackOutput packOutput, CompletableFuture<HolderLookup.Provider> registryLookup) {
        super(packOutput, registryLookup);
    }

    @Override
    public void generateTranslations(HolderLookup.@NonNull Provider registryLookup, TranslationBuilder translationBuilder) {
        translationBuilder.add(ModBlocks.CEDAR_PLANKS,"Cedar Planks");
        translationBuilder.add(ModBlocks.CEDAR_SLAB,"Cedar Slab");
        translationBuilder.add(ModBlocks.CEDAR_STAIRS,"Cedar Stairs");
        translationBuilder.add(ModBlocks.CEDAR_FENCE,"Cedar Fence");
        translationBuilder.add(ModBlocks.CEDAR_FENCE_GATE,"Cedar Fence Gate");

        translationBuilder.add(ModBlocks.CEDAR_LOG,"Cedar Log");
        translationBuilder.add(ModBlocks.STRIPPED_CEDAR_LOG,"Stripped Cedar Log");
        translationBuilder.add(ModBlocks.CEDAR_WOOD,"Cedar Wood");
        translationBuilder.add(ModBlocks.STRIPPED_CEDAR_WOOD,"Stripped Cedar Wood");

        translationBuilder.add(ModBlocks.CEDAR_DOOR,"Cedar Door");
        translationBuilder.add(ModBlocks.CEDAR_TRAPDOOR,"Cedar Trapdoor");

    }
}
