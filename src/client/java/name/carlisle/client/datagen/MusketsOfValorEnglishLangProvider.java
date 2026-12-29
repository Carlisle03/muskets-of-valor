package name.carlisle.client.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricLanguageProvider;
import net.minecraft.core.HolderLookup;

import java.util.concurrent.CompletableFuture;

public class MusketsOfValorEnglishLangProvider extends FabricLanguageProvider {
    public MusketsOfValorEnglishLangProvider(FabricPackOutput dataOutput, CompletableFuture<HolderLookup.Provider> registryLookup) {
        // Specifying en_us is optional, as it's the default language code
        super(dataOutput, "en_us", registryLookup);
    }

    @Override
    public void generateTranslations(HolderLookup.Provider holderLookup, TranslationBuilder translationBuilder) {
        translationBuilder.add("item.muskets-of-valor.flintlock", "Flintlock");
        translationBuilder.add("item.muskets-of-valor.bullet", "Bullet");
        translationBuilder.add("item.muskets-of-valor.musket", "Musket");
        translationBuilder.add("item.muskets-of-valor.blunderbuss", "Blunderbuss");
        translationBuilder.add("item.muskets-of-valor.bayonet", "Bayonet");
        translationBuilder.add("item.muskets-of-valor.barrel", "Barrel");
        translationBuilder.add("item.muskets-of-valor.paper_Cartridge", "Paper Cartridge");
        translationBuilder.add("modTab.muskets-of-valor", "Muskets of Valor");
        translationBuilder.add("advancement.muskets-of-valor.shotPhantom", "Bird Hunting");
        translationBuilder.add("advancement.muskets-of-valor.shotPhantom.description", "Kill a phantom using a firearm");
        translationBuilder.add(MusketsOfValorItemTagProvider.FIREARMS, "Firearms");
    }
}
