package name.carlisle.items;

import name.carlisle.MusketsOfValor;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;

public class ModItemsId {
    public static ResourceKey<Item> create(String name) {
        return ResourceKey.create(Registries.ITEM, MusketsOfValor.id(name));
    }
    public static final ResourceKey<Item> FLINTLOCK = create("flintlock");
    public static final ResourceKey<Item> MUSKET = create("musket");
    public static final ResourceKey<Item> BLUNDERBUSS = create("blunderbuss");
    public static final ResourceKey<Item> BARREL = create("barrel");
    public static final ResourceKey<Item> RIFLE = create("rifle");
    public static final ResourceKey<Item> AIR_RIFLE = create("air_rifle");
    public static final ResourceKey<Item> PAPER_CARTRIDGE = create("paper_cartridge");
    public static final ResourceKey<Item> BULLET = create("bullet");
    public static final ResourceKey<Item> BAYONET = create("bayonet");
}
