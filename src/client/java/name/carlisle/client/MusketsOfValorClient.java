package name.carlisle.client;

import name.carlisle.items.ModItems;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.Minecraft;
import net.minecraft.world.item.ItemStack;

public class MusketsOfValorClient implements ClientModInitializer {
	private Integer originalFov = null;

	@Override
	public void onInitializeClient() {
		ClientTickEvents.END_CLIENT_TICK.register(client -> {
			if (client.player == null) return;

			boolean shouldZoom = client.player.isCrouching()
					&& client.player.isHolding(ModItems.FLINTLOCK);

			if (shouldZoom) {
				if (originalFov == null) {
					// Save the player's normal FOV before zooming
					originalFov = client.options.fov().get();
				}
				// Set FOV to the minimum allowed value (30)

				client.options.fov().set(50);
			} else if (originalFov != null) {
				// Restore the player's normal FOV when they stop crouching
				client.options.fov().set(originalFov);
				originalFov = null;
			}

		});
	}
}