package name.carlisle.client.datagen;

import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;

public class MusketsOfValorDataGenerator implements DataGeneratorEntrypoint {
    @Override
    public void onInitializeDataGenerator(FabricDataGenerator fabricDataGenerator) {
        FabricDataGenerator.Pack pack = fabricDataGenerator.createPack();
        pack.addProvider(MusketsOfValorEnglishLangProvider::new);
        pack.addProvider(MusketsOfValorAdvancementProvider::new);
        pack.addProvider(MusketsOfValorItemTagProvider::new);
        pack.addProvider(MusketsOfValorRecipeProvider::new);
    }
}