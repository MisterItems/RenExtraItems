package net.renextraitems.item.enchantment;

import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.core.particles.ColorParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.LevelBasedValue;

import java.util.ArrayList;
import java.util.List;

public class RazorHandler {

    private static final int DELAY_TICKS = 20;
    private static final List<PendingCut> PENDING = new ArrayList<>();

    private record PendingCut(LivingEntity target, float damage, int fireAt) {
    }

    public static void register() {
        ServerLivingEntityEvents.AFTER_DAMAGE.register(RazorHandler::onDamage);
        ServerTickEvents.END_SERVER_TICK.register(RazorHandler::onTick);
        ServerLifecycleEvents.SERVER_STOPPED.register(server -> PENDING.clear());
    }

    private static void onDamage(LivingEntity target, DamageSource source,
                                 float baseDamage, float damageTaken, boolean blocked) {
        // Melee attacks only. This also stops the razor damage re-triggering itself
        if (!(source.is(DamageTypes.PLAYER_ATTACK) || source.is(DamageTypes.MACE_SMASH) && !source.is(DamageTypes.MOB_ATTACK))) return;
        if (blocked || damageTaken <= 0) return;
        if (!(target.level() instanceof ServerLevel level)) return;

        ItemStack weapon = source.getWeaponItem();
        if (weapon == null) return;

        for (var entry : weapon.getEnchantments().entrySet()) {
            LevelBasedValue razorLevel = entry.getKey().value().effects().get(ModEnchantmentEffects.RAZOR);
            if (razorLevel == null) continue;

            float razorDamage = baseDamage * (razorLevel.calculate(entry.getIntValue()) / 3);
            System.out.println("base damage: " + baseDamage + " ||| razor damage: " + razorDamage);
            PENDING.add(new PendingCut(target, razorDamage, level.getServer().getTickCount() + DELAY_TICKS));
            playHitEffects(level, target, SoundEvents.ILLUSIONER_PREPARE_BLINDNESS, 1.0F, 1.5F);
        }
    }

    private static void onTick(MinecraftServer server) {
        List<PendingCut> due = PENDING.stream()
                .filter(cut -> server.getTickCount() >= cut.fireAt())
                .toList();
        PENDING.removeAll(due);

        for (PendingCut cut : due) {
            LivingEntity target = cut.target();
            if (!target.isAlive() || !(target.level() instanceof ServerLevel level)) continue;

            playRazorEffects(level, target, SoundEvents.WARDEN_ATTACK_IMPACT, 1.0F, 1.5F);

            // Without this, a second sword hit just before the cut would swallow its damage
            int cooldown = target.damageCooldownTime;
            target.damageCooldownTime = 0;
            target.hurtServer(level, level.damageSources().magic(), cut.damage());
            target.damageCooldownTime = cooldown;
        }
    }

    private static void playHitEffects(ServerLevel level, LivingEntity target, SoundEvent sound, float volume, float pitch) {
        level.sendParticles(
                ParticleTypes.END_ROD,
                target.getX(), target.getY(0.5), target.getZ(),
                20, 0.3, 0.4, 0.3, 0
        );
        level.playSound(null, target.getX(), target.getY(), target.getZ(),
                sound, SoundSource.PLAYERS, volume, pitch);
    }

    private static void playRazorEffects(ServerLevel level, LivingEntity target, SoundEvent sound, float volume, float pitch) {
        level.sendParticles(
                ColorParticleOption.create(ParticleTypes.FLASH, 0xFFFFFFFF),
                target.getX(), target.getY(0.5), target.getZ(),
                1, 0, 0, 0, 0);
        level.sendParticles(
                ParticleTypes.END_ROD,
                target.getX(), target.getY(0.5), target.getZ(),
                20, 0.3, 0.4, 0.3, 0.1F
        );
//        level.sendParticles(
//                new DustParticleOptions(0xFFFFFF, 1.0F), // colour, scale
//                target.getX(), target.getY(0.5), target.getZ(),
//                20,               // number of particles
//                0.3, 0.4, 0.3,    // spread on x, y, z
//                0);
        level.playSound(null, target.getX(), target.getY(), target.getZ(),
                sound, SoundSource.PLAYERS, volume, pitch);
    }
}