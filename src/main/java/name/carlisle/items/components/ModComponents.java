package name.carlisle.items.components;

import com.mojang.serialization.Codec;

import name.carlisle.MusketsOfValor;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.util.ExtraCodecs;

public class ModComponents {
    protected static void initialize() {
        MusketsOfValor.LOGGER.info("Registering {} components", MusketsOfValor.MOD_ID);
    }
    public static final DataComponentType<Integer> GUN_AMMO = Registry.register(
            BuiltInRegistries.DATA_COMPONENT_TYPE,
            MusketsOfValor.id("gun_ammo"),
            DataComponentType.<Integer>builder().persistent(ExtraCodecs.NON_NEGATIVE_INT).networkSynchronized(ByteBufCodecs.VAR_INT).build()
    );
    public static final DataComponentType<Boolean> HAS_BAYONET = Registry.register(
            BuiltInRegistries.DATA_COMPONENT_TYPE,
            MusketsOfValor.id("has_bayonet"),
            DataComponentType.<Boolean>builder().persistent(Codec.BOOL).networkSynchronized(ByteBufCodecs.BOOL).build()
    );
}
