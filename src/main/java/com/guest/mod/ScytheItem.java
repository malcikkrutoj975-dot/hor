package com.guest.mod;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.*;

public class ScytheItem extends SwordItem {
    public ScytheItem() {
        super(Tiers.DIAMOND, new Item.Properties().attributes(SwordItem.createAttributes(Tiers.DIAMOND, 5, -2.8F)));
    }

    @Override
    public boolean hurtEnemy(ItemStack stack, LivingEntity target, LivingEntity attacker) {
        attacker.heal(1.0F);
        if (target.isDeadOrDying() && attacker.level() instanceof ServerLevel level) {
            Effects.finisher(level, target);
            attacker.addEffect(new MobEffectInstance(MobEffects.DAMAGE_BOOST, 200, 0));
        }
        return super.hurtEnemy(stack, target, attacker);
    }
}
