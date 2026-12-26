package com.guest.mod;

import net.minecraft.network.chat.Component;
import net.minecraft.server.level.*;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.BossEvent;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.ai.goal.target.*;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.npc.Villager;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;

public class Guest extends Monster {
    private final ServerBossEvent bar = new ServerBossEvent(Component.literal("Высокий гость"),
            BossEvent.BossBarColor.RED, BossEvent.BossBarOverlay.PROGRESS);

    public Guest(EntityType<? extends Guest> type, Level level) {
        super(type, level);
        this.xpReward = 500;
    }

    public static AttributeSupplier.Builder attributes() {
        // 12 damage = 6 hearts on normal difficulty
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 200)
                .add(Attributes.ATTACK_DAMAGE, 12)
                .add(Attributes.MOVEMENT_SPEED, 0.3)
                .add(Attributes.FOLLOW_RANGE, 48)
                .add(Attributes.KNOCKBACK_RESISTANCE, 0.8)
                .add(Attributes.STEP_HEIGHT, 1.0);
    }

    @Override
    protected void registerGoals() {
        goalSelector.addGoal(0, new FloatGoal(this));
        goalSelector.addGoal(2, new MeleeAttackGoal(this, 1.0, true));
        goalSelector.addGoal(5, new WaterAvoidingRandomStrollGoal(this, 0.6));
        goalSelector.addGoal(6, new LookAtPlayerGoal(this, Player.class, 48));
        targetSelector.addGoal(1, new HurtByTargetGoal(this));
        targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, true));
        targetSelector.addGoal(3, new NearestAttackableTargetGoal<>(this, Villager.class, true));
    }

    @Override
    protected void customServerAiStep() {
        super.customServerAiStep();
        bar.setProgress(getHealth() / getMaxHealth());
        // Stands still while watched from afar
        if (getTarget() instanceof Player p && distanceToSqr(p) > 100 && hurtTime == 0) {
            var toMe = getEyePosition().subtract(p.getEyePosition()).normalize();
            if (p.getViewVector(1).dot(toMe) > 0.9 && p.hasLineOfSight(this)) getNavigation().stop();
        }
        // Bright light slows him down
        if (level().getMaxLocalRawBrightness(blockPosition()) >= 12) {
            setDeltaMovement(getDeltaMovement().multiply(0.6, 1, 0.6));
        }
    }

    @Override
    public boolean doHurtTarget(net.minecraft.world.entity.Entity target) {
        boolean hit = super.doHurtTarget(target);
        if (hit && target instanceof Villager v && !v.isAlive()) Effects.finisher((ServerLevel) level(), v);
        return hit;
    }

    @Override
    protected void dropCustomDeathLoot(ServerLevel level, DamageSource source, boolean recentlyHit) {
        super.dropCustomDeathLoot(level, source, recentlyHit);
        spawnAtLocation(new ItemStack(GuestMod.HEART.get()));
        spawnAtLocation(new ItemStack(Items.DIAMOND, 4 + random.nextInt(5)));
        if (random.nextFloat() < 0.25F) spawnAtLocation(new ItemStack(GuestMod.SCYTHE.get()));
        if (random.nextFloat() < 0.30F) spawnAtLocation(new ItemStack(Items.NETHERITE_SCRAP, 1 + random.nextInt(2)));
        var data = level.getServer().overworld().getDataStorage().computeIfAbsent(VisitData.FACTORY, "guest_visits");
        if (!data.maskDropped || random.nextFloat() < 0.30F) {
            spawnAtLocation(new ItemStack(GuestMod.MASK.get()));
            data.maskDropped = true;
            data.setDirty();
        }
    }

    @Override public boolean removeWhenFarAway(double distance) { return false; }
    @Override protected SoundEvent getAmbientSound() { return SoundEvents.WARDEN_AMBIENT; }
    @Override protected SoundEvent getHurtSound(DamageSource s) { return SoundEvents.ENDERMAN_HURT; }
    @Override protected SoundEvent getDeathSound() { return SoundEvents.WARDEN_DEATH; }
    @Override public float getVoicePitch() { return 0.5F; }

    @Override
    public void startSeenByPlayer(ServerPlayer p) {
        super.startSeenByPlayer(p);
        bar.addPlayer(p);
    }

    @Override
    public void stopSeenByPlayer(ServerPlayer p) {
        super.stopSeenByPlayer(p);
        bar.removePlayer(p);
    }
}
