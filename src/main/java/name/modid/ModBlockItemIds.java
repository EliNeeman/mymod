package name.modid;

import net.minecraft.references.BlockItemId;
import net.minecraft.resources.Identifier;

public class ModBlockItemIds {
    public static final BlockItemId CEDAR_PLANKS = create("cedar_planks");

    private static BlockItemId create(String name) {
        Identifier id = MyMod.id(name);
        return BlockItemId.create(id, id);
    }
}
