package name.carlisle.client.datagen;

import name.carlisle.MusketsOfValor;
import name.carlisle.items.ModItems;
import name.carlisle.items.ModItemsId;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.references.BlockItemIds;
import net.minecraft.references.ItemIds;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;

import java.util.concurrent.CompletableFuture;

public class MusketsOfValorItemTagProvider extends FabricTagsProvider.ItemTagsProvider {
    public static final TagKey<Item> FIREARMS = TagKey.create(Registries.ITEM, MusketsOfValor.id("firearms"));
    public MusketsOfValorItemTagProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected void addTags(HolderLookup.Provider wrapperLookup) {
        builder(FIREARMS)
                .add(ModItemsId.FLINTLOCK)
                .add(ModItemsId.MUSKET)
                .add(ModItemsId.BLUNDERBUSS)
                .setReplace(true);
    }
}
