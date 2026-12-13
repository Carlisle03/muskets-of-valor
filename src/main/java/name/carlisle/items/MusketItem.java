package name.carlisle.items;

import name.carlisle.MusketsOfValor;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;

import java.util.concurrent.ThreadLocalRandom;


public class MusketItem extends FirearmItem {
    public MusketItem(Properties properties) {
        super(properties, false, 165.0D, 0.0095D, 10.2D, 22.0F);
    }
    public void hurtEnemy(ItemStack itemStack,LivingEntity mob, LivingEntity attacker) {
        mob.addEffect(new MobEffectInstance(MusketsOfValor.BLEED, 100, ThreadLocalRandom.current().nextInt(1, 3)));
    }
}
