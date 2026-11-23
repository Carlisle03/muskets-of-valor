package name.carlisle.blocks;

import name.carlisle.MusketsOfValor;
import net.minecraft.references.BlockItemId;
import net.minecraft.resources.Identifier;

public class ModBlockItemIds {
    private static BlockItemId create(String name) {
        Identifier id = MusketsOfValor.id(name);
        return BlockItemId.create(id, id);
    }
}
