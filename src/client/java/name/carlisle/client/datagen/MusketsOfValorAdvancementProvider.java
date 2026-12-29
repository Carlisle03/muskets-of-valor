package name.carlisle.client.datagen;

import name.carlisle.MusketsOfValor;
import name.carlisle.items.ModItems;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricAdvancementProvider;
import net.fabricmc.fabric.api.event.registry.FabricRegistry;
import net.fabricmc.fabric.impl.advancement.AdvancementHolderProvider;
import net.minecraft.advancements.Advancement;
import net.minecraft.advancements.AdvancementHolder;
import net.minecraft.advancements.AdvancementRequirements;
import net.minecraft.advancements.AdvancementType;
import net.minecraft.advancements.predicates.DamageSourcePredicate;
import net.minecraft.advancements.predicates.ItemPredicate;
import net.minecraft.advancements.predicates.entity.EntityEquipmentPredicate;
import net.minecraft.advancements.predicates.entity.EntityPredicate;
import net.minecraft.advancements.triggers.InventoryChangeTrigger;
import net.minecraft.advancements.triggers.KilledTrigger;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.EmptyTagLookupWrapper;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.storage.loot.LootTable;

import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;

public class MusketsOfValorAdvancementProvider extends FabricAdvancementProvider {
    public MusketsOfValorAdvancementProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registryLookup) {
        super(output, registryLookup);
    }

    private static Holder<LootTable> fakeLootTable(HolderLookup.RegistryLookup<LootTable> registries, ResourceKey<LootTable> lootTable) {
        return Holder.Reference.createStandAlone(registries instanceof EmptyTagLookupWrapper<LootTable>(HolderLookup.RegistryLookup<LootTable> parent) ? parent : registries, lootTable);
    }

    @Override
    public void generateAdvancement(HolderLookup.Provider wrapperLookup, Consumer<AdvancementHolder> consumer) {
        HolderGetter<EntityType<?>> entityLookup = wrapperLookup.lookupOrThrow(Registries.ENTITY_TYPE);
        HolderGetter<Item> itemLookup = wrapperLookup.lookupOrThrow(Registries.ITEM);
        AdvancementHolder shotPhantom = Advancement.Builder.advancement()
                .display(
                        ModItems.FLINTLOCK, // The display icon
                        Component.translatable("advancement.muskets-of-valor.shotPhantom"), // The title
                        Component.translatable("advancement.muskets-of-valor.shotPhantom.description"), // The description
                        AdvancementType.CHALLENGE, // TASK, CHALLENGE, or GOAL
                        true, // Show the toast when completing it
                        true, // Announce it to chat
                        false // Hide it in the advancement tab until it's achieved
                )
                .addCriterion("shotPhantom", KilledTrigger.TriggerInstance.playerKilledEntity(EntityPredicate.Builder.entity().of(entityLookup, EntityTypes.PHANTOM), DamageSourcePredicate.Builder.damageType().source(EntityPredicate.Builder.entity().equipment(EntityEquipmentPredicate.Builder.equipment().mainhand(ItemPredicate.Builder.item().of(itemLookup, ModItems.FLINTLOCK, ModItems.MUSKET, ModItems.BLUNDERBUSS))))))
                .save(consumer, MusketsOfValor.id("shot_phantom"));
    }
}
