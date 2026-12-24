package name.modid;

import net.minecraft.references.BlockItemId;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.state.properties.WoodType;

public class ModBlockItemIds {
    public static final BlockItemId CEDAR_DOOR = create("cedar_door");
    public static final BlockItemId CEDAR_FENCE = create("cedar_fence");
    public static final BlockItemId CEDAR_FENCE_GATE = create("cedar_fence_gate");
    public static final BlockItemId CEDAR_LOG = create("cedar_log");
    public static final BlockItemId CEDAR_PLANKS = create("cedar_planks");
    public static final BlockItemId CEDAR_SLAB = create("cedar_slab");
    public static final BlockItemId CEDAR_STAIRS = create("cedar_stairs");
    public static final BlockItemId CEDAR_TRAPDOOR = create("cedar_trapdoor");
    public static final BlockItemId CEDAR_WOOD = create("cedar_wood");
    public static final BlockItemId STRIPPED_CEDAR_LOG = create("stripped_cedar_log");
    public static final BlockItemId STRIPPED_CEDAR_WOOD = create("stripped_cedar_wood");

    private static BlockItemId create(String name) {
        Identifier id = MyMod.id(name);
        return BlockItemId.create(id, id);
    }
}
