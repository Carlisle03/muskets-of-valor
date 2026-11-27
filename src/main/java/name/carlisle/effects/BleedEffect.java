package name.carlisle.effects;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;

public class BleedEffect extends MobEffect {
        public BleedEffect() {
            super(MobEffectCategory.HARMFUL, 0x8B0000);
        }

        @Override
        public boolean shouldApplyEffectTickThisTick(int duration, int amplifier) {
            return true;
        }

        @Override
        public boolean applyEffectTick(ServerLevel level, LivingEntity entity, int amplifier) {
            entity.hurtServer(level, level.damageSources().cactus(), 0.4F);

            return super.applyEffectTick(level, entity, amplifier);
        }
}
