package name.carlisle;

import name.carlisle.blocks.ModBlocks;
import name.carlisle.effects.BleedEffect;
import name.carlisle.items.ModItems;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.particle.v1.FabricParticleTypes;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.effect.MobEffect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class MusketsOfValor implements ModInitializer {
	public static final String MOD_ID = "muskets-of-valor";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	public static final Holder<MobEffect> BLEED =
			Registry.registerForHolder(BuiltInRegistries.MOB_EFFECT, MusketsOfValor.id("bleed"), new BleedEffect());

	public static final SimpleParticleType TRACER = FabricParticleTypes.simple();

	@Override
	public void onInitialize() {
		LOGGER.info("Forging flintlocks");
		ModItems.init();
		ModBlocks.init();
		Registry.register(BuiltInRegistries.PARTICLE_TYPE, MusketsOfValor.id("tracer"), TRACER);
		Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, ModItems.MOD_TAB_KEY, ModItems.MOD_TAB);
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}
