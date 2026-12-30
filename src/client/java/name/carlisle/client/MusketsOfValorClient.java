package name.carlisle.client;

import name.carlisle.MusketsOfValor;
import name.carlisle.client.particle.TracerParticle;
import name.carlisle.items.ModItems;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.particle.v1.ParticleProviderRegistry;
import net.minecraft.client.particle.GlowParticle;

public class MusketsOfValorClient implements ClientModInitializer {
	private Integer originalFov = null;

	@Override
	public void onInitializeClient() {
		ClientTickEvents.END_CLIENT_TICK.register(client -> {
			if (client.player == null) return;

			boolean shouldZoom = client.player.isCrouching()
					&& client.player.isHolding(ModItems.MUSKET);

			if (shouldZoom) {
				if (originalFov == null) {
					originalFov = client.options.fov().get();
				}
				client.options.fov().set(50);
			} else if (originalFov != null) {
				client.options.fov().set(originalFov);
				originalFov = null;
			}
		});

		ParticleProviderRegistry.getInstance().register(MusketsOfValor.TRACER, TracerParticle.Provider::new);
	}
}