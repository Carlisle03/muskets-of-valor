package name.carlisle.items;

import name.carlisle.MusketsOfValor;
import name.carlisle.items.components.ModComponents;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.*;

import java.util.concurrent.ThreadLocalRandom;


public class MusketItem extends Item {
    public MusketItem(Properties properties) {
        super(properties);
    }
    public static double maxDistance = 115.0D;
    public static float damage = 18.0F;

    public void hurtEnemy(ItemStack itemStack,LivingEntity mob, LivingEntity attacker) {
        mob.addEffect(new MobEffectInstance(MusketsOfValor.BLEED, 100, ThreadLocalRandom.current().nextInt(1, 3)));
    }


    public InteractionResult use(Level level, Player user, InteractionHand hand) {
        ItemStack stack = user.getItemInHand(hand);

        int count = stack.getOrDefault(ModComponents.GUN_AMMO, 0);

        if (count == 0) {
            if (!user.getOffhandItem().is(ModItems.BULLET)) {
                if (!level.isClientSide()) {
                    level.playSound(
                            null,
                            user.getX(), user.getY(), user.getZ(),
                            SoundEvents.BAT_DEATH,
                            SoundSource.PLAYERS,
                            0.2F,
                            1.5F
                    );
                }

                return InteractionResult.FAIL;
            }

            if (!level.isClientSide()) {
                user.getCooldowns().addCooldown(stack, 178);
                user.getOffhandItem().shrink(1);
                stack.set(ModComponents.GUN_AMMO, 1);
            }

            return InteractionResult.SUCCESS;
        }

        if (level.isClientSide()) {
            level.addParticle(
                    ParticleTypes.CAMPFIRE_SIGNAL_SMOKE,
                    user.getX() + 0.5, user.getY() + 1.0, user.getZ() + 0.5,
                    0.0, 0.05, 0.0
            );
        } else {
            fireGun(level, user, maxDistance, damage);

            level.playSound(
                    null,
                    user.getX(), user.getY(), user.getZ(),
                    SoundEvents.GENERIC_EXPLODE,
                    SoundSource.PLAYERS,
                    1.2F,
                    1.5F
            );

            stack.set(ModComponents.GUN_AMMO, 0);
        }
        return  InteractionResult.SUCCESS;
    }

    public static void fireGun(Level level, Player user, double maxDistance, float damage) {

        Vec3 start = user.getEyePosition();
        Vec3 lookAngle = user.getLookAngle();
        Vec3 end = start.add(lookAngle.scale(maxDistance));


        BlockHitResult blockHit = level.clip(new ClipContext(
                start,
                end,
                ClipContext.Block.COLLIDER,
                ClipContext.Fluid.NONE,
                user
        ));

        Vec3 entityEnd;

        if (blockHit.getType() == HitResult.Type.BLOCK) {
            entityEnd = blockHit.getLocation();
        } else {
            entityEnd = end;
        }

        AABB bb = user.getBoundingBox().expandTowards(lookAngle.scale(maxDistance)).inflate(1.0D);

        EntityHitResult hit = ProjectileUtil.getEntityHitResult(level, user, start, entityEnd, bb, entity -> true, 0.15F);
        if (hit != null) {
            hit.getEntity().hurtServer((ServerLevel) level, level.damageSources().playerAttack(user), damage);
            level.playSound(
                    null,
                    user.getX(), user.getY(), user.getZ(),
                    SoundEvents.ARROW_HIT,
                    SoundSource.PLAYERS,
                    5.0F,
                    1.5F
            );
        }

        ServerLevel serverLevel = (ServerLevel) level;

        double distance = start.distanceTo(blockHit.getLocation());
        double step = 0.25;

        for (double d = 0; d <= distance; d += step) {
            Vec3 particlePos = start.add(lookAngle.scale(d));

            serverLevel.sendParticles(
                    ParticleTypes.ELECTRIC_SPARK,
                    particlePos.x, particlePos.y, particlePos.z,
                    1,
                    0.0, 0.0,
                    0.0,
                    0
            );
        }
    }
    @Override
    public boolean isBarVisible(ItemStack stack) {
        return true;
    }

    @Override
    public int getBarWidth(ItemStack stack) {
        return 13;
    }

    @Override
    public int getBarColor(ItemStack stack) {
        if (stack.getOrDefault(ModComponents.GUN_AMMO, 0) == 1) {
            return 0x00FF00;
        } else {
            return 0xFF0000;
        }

    }
}
