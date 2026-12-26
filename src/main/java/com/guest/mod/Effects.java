package com.guest.mod;

import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.block.Blocks;

public class Effects {
    // Cartoon finisher: red pixels and dark cubes
    public static void finisher(ServerLevel level, Entity t) {
        level.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, Blocks.REDSTONE_BLOCK.defaultBlockState()),
                t.getX(), t.getY() + 1, t.getZ(), 70, 0.3, 0.5, 0.3, 0.1);
        level.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, Blocks.BLACK_CONCRETE.defaultBlockState()),
                t.getX(), t.getY() + 1, t.getZ(), 60, 0.4, 0.7, 0.4, 0.1);
        level.sendParticles(ParticleTypes.SWEEP_ATTACK, t.getX(), t.getY() + 1, t.getZ(), 3, 0.5, 0.3, 0.5, 0);
        level.playSound(null, t.blockPosition(), SoundEvents.RAVAGER_ATTACK, SoundSource.HOSTILE, 1.2F, 0.6F);
        level.playSound(null, t.blockPosition(), SoundEvents.BELL_BLOCK, SoundSource.HOSTILE, 1.0F, 0.5F);
    }
}
