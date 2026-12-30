package name.carlisle.items;

import name.carlisle.MusketsOfValor;
import name.carlisle.items.components.ModComponents;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.*;

import java.util.Random;


public class FirearmItem extends Item {
    protected double maxDistance;
    protected float damage;
    protected double spread;
    protected double reloadTime;
    protected boolean isShotgun;
    public FirearmItem(Properties properties, boolean isShotgun, double maxDistance, double spread, double reloadTime, float damage) {
        super(properties);
        this.maxDistance = maxDistance;
        this.damage = damage;
        this.spread = spread;
        this.reloadTime = reloadTime * 20;
        this.isShotgun = isShotgun;
    }

    public InteractionResult use(Level level, Player user, InteractionHand hand) {
        ItemStack stack = user.getItemInHand(hand);
        int remainingBullets = user.getInventory().countItem(ModItems.PAPER_CARTRIDGE);
        int count = stack.getOrDefault(ModComponents.GUN_AMMO, 0);

        if (count == 0) {
            if (!user.getInventory().contains(ModItems.PAPER_CARTRIDGE.getDefaultInstance())) {
                if (!level.isClientSide()) {
                    level.playSound(
                            null,
                            user.getX(), user.getY(), user.getZ(),
                            SoundEvents.BAT_DEATH,
                            SoundSource.PLAYERS,
                            0.5F,
                            1.5F
                    );
                }
                return InteractionResult.FAIL;
            }
            if (!level.isClientSide()) {
                if (isShotgun) {
                    if (!(user.getInventory().countItem(ModItems.PAPER_CARTRIDGE) <= 12)) {
                        consumeItem(user, ModItems.PAPER_CARTRIDGE, 12);
                        stack.set(ModComponents.GUN_AMMO, 12);
                    } else {
                        consumeItem(user, ModItems.PAPER_CARTRIDGE, remainingBullets);
                        stack.set(ModComponents.GUN_AMMO, remainingBullets);
                    }
                }
                if (!isShotgun) {
                    consumeItem(user, ModItems.PAPER_CARTRIDGE, 1);
                    stack.set(ModComponents.GUN_AMMO, 1);
                }
                user.getCooldowns().addCooldown(stack, (int) reloadTime);
            }
            return InteractionResult.SUCCESS;
        }

        if (level.isClientSide()) {
            level.addParticle(
                    ParticleTypes.CAMPFIRE_COSY_SMOKE,
                    user.getX() + 0.5, user.getY() + 1.0, user.getZ() + 0.5,
                    0.0, 0.05, 0.0
            );
        } else {
            if (isShotgun) {
                for (int i = 1; i <= stack.get(ModComponents.GUN_AMMO); i++) {
                    fireGun((ServerLevel) level, user, maxDistance, spread, damage);
                }
            }
            if (!isShotgun) {
                fireGun((ServerLevel) level, user, maxDistance, spread, damage);
            }
            level.playSound(
                    null,
                    user.getX(), user.getY(), user.getZ(),
                    SoundEvents.GENERIC_EXPLODE,
                    SoundSource.PLAYERS,
                    1.0F,
                    1.5F
            );

            stack.set(ModComponents.GUN_AMMO, 0);
        }
        return  InteractionResult.SUCCESS;
    }

    public static void fireGun(ServerLevel level, Player user, double maxDistance, double spread, float damage) {
        Random random = new Random();
        Vec3 start = user.getEyePosition();
        Vec3 lookAngle = user.getLookAngle();
        Vec3 spreadVec = lookAngle.add(
                random.nextGaussian() * spread,
                random.nextGaussian() * spread,
                random.nextGaussian() * spread
        ).normalize();
        Vec3 end = start.add(spreadVec.scale(maxDistance));

        BlockHitResult blockHit = level.clip(new ClipContext(
                start,
                end,
                ClipContext.Block.COLLIDER,
                ClipContext.Fluid.NONE,
                user
        ));

        Vec3 entityEnd;

        if (blockHit.getType() == HitResult.Type.BLOCK) {
            Vec3 hitPos = blockHit.getLocation();

            level.sendParticles(
                    ParticleTypes.ELECTRIC_SPARK,
                    hitPos.x, hitPos.y, hitPos.z,
                    50,
                    0.2, 0.2, 0.2,
                    0.3
            );
        }

        if (blockHit.getType() == HitResult.Type.BLOCK) {
            entityEnd = blockHit.getLocation();
        } else {
            entityEnd = end;
        }

        AABB bb = user.getBoundingBox().expandTowards(lookAngle.scale(maxDistance)).inflate(1.0D);

        EntityHitResult hit = ProjectileUtil.getEntityHitResult(level, user, start, entityEnd, bb, entity -> true, 0.15F);
        if (hit != null) {
            hit.getEntity().hurtServer(level, level.damageSources().playerAttack(user), damage);
            level.playSound(
                    null,
                    user.getX(), user.getY(), user.getZ(),
                    SoundEvents.ARROW_HIT,
                    SoundSource.PLAYERS,
                    5.0F,
                    1.5F
            );
        }

        double distance = start.distanceTo(blockHit.getLocation());
        double step = 0.25;

        for (double d = 0; d <= distance; d += step) {
            Vec3 particlePos = start.add(spreadVec.scale(d));
            level.sendParticles(
                    MusketsOfValor.TRACER,
                    particlePos.x, particlePos.y, particlePos.z,
                    0,
                    lookAngle.x, lookAngle.y, lookAngle.z,
                    1.5D
            );
        }
    }

    private static boolean consumeItem(Player player, Item targetItem, int count) {
        if (player.hasInfiniteMaterials()) {
            return true;
        }

        Inventory inv = player.getInventory();
        int total = 0;
        for (int i = 0; i < inv.getContainerSize(); i++) {
            ItemStack s = inv.getItem(i);
            if (s.is(targetItem)) {
                total += s.getCount();
            }
        }
        if (total < count) {
            return false;
        }

        int remaining = count;
        for (int i = 0; i < inv.getContainerSize() && remaining > 0; i++) {
            ItemStack s = inv.getItem(i);
            if (s.is(targetItem)) {
                int take = Math.min(s.getCount(), remaining);
                s.shrink(take);
                remaining -= take;
            }
        }

        inv.setChanged();
        return true;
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
        if (stack.getOrDefault(ModComponents.GUN_AMMO, 0) >= 1) {
            return 0x00FF00;
        } else {
            return 0xFF0000;
        }

    }
}
