package name.carlisle.items;

import name.carlisle.items.components.ModComponents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Item.Properties;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.ToolMaterial;
import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import name.carlisle.MusketsOfValor;

import java.util.function.Function;

public class ModItems {
    public static Item register(ResourceKey<Item> itemKey, Function<Properties, Item> itemFactory, Properties settings) {
        Item item = itemFactory.apply(settings.setId(itemKey));
        Registry.register(BuiltInRegistries.ITEM, itemKey, item);
        return item;
    }

    public static final Item FLINTLOCK = ModItems.register(
            ModItemsId.FLINTLOCK,
            FlintlockItem::new,
            new Item.Properties().rarity(Rarity.RARE).repairable(Items.IRON_INGOT).stacksTo(1).component(ModComponents.GUN_AMMO, 0)

    );

    public static final Item MUSKET = ModItems.register(
            ModItemsId.MUSKET,
            MusketItem::new,
            new Item.Properties().rarity(Rarity.RARE).repairable(Items.IRON_INGOT).stacksTo(1).component(ModComponents.GUN_AMMO, 0).spear(ToolMaterial.IRON, 1.0F, 1.3F, 0.2F, 0.1F, 0.5F, 1.5F, 1.3F, 7.0F, 1.2F)

    );

    public static final Item BULLET = ModItems.register(
            ModItemsId.BULLET,
            Item::new,
            new Item.Properties()
    );
  
    public static final ResourceKey<CreativeModeTab> MOD_TAB_KEY = ResourceKey.create(
		    BuiltInRegistries.CREATIVE_MODE_TAB.key(), MusketsOfValor.id("creative_tab")
    );
    public static final CreativeModeTab MOD_TAB = FabricCreativeModeTab.builder()
		.icon(() -> new ItemStack(ModItems.MUSKET))
		.title(Component.translatable("modTab.muskets-of-valor"))
		.displayItems((params, output) -> {
			output.accept(ModItems.MUSKET);
			output.accept(ModItems.FLINTLOCK);
      output.accept(ModItems.BULLET);
		})
		.build();

    public static final void init(){

    }

}
