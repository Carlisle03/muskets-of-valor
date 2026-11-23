package name.carlisle;

import name.carlisle.blocks.ModBlocks;
import name.carlisle.items.ModItems;
import net.fabricmc.api.ModInitializer;

import net.minecraft.resources.Identifier;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class MusketsOfValor implements ModInitializer {
	public static final String MOD_ID = "muskets-of-valor";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		LOGGER.info("Forging flintlocks");
		ModItems.init();
		ModBlocks.init();
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}
