package net.renextraitems.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Avatar;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import net.renextraitems.item.enchantment.ModEnchantments;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(Player.class)
public abstract class PlayerMixin extends Avatar {
    protected PlayerMixin(EntityType<? extends LivingEntity> type, Level level) {
        super(type, level);
    }

    @WrapOperation(method = "attack", at = @At(value = "INVOKE:FIRST", target = "Lnet/minecraft/world/entity/player/Player;causeExtraKnockback(Lnet/minecraft/world/entity/Entity;FLnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/damagesource/DamageSource;FZ)V"))
    private void attackBuriedWrap(Player instance, Entity entity, float knockbackAmount, Vec3 oldMovement, DamageSource damageSource, float damage, boolean comesFromEffect, Operation<Void> original) {
        if (entity instanceof LivingEntity livingEntity && !(livingEntity instanceof Player)) {
            if (EnchantmentHelper.getEnchantmentLevel(
                    level().registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(ModEnchantments.BURIED_CURSE),
                    instance) > 0) {
                BlockState blockBelow = level().getBlockState(livingEntity.blockPosition().below());
                if (livingEntity.getMaxHealth() <= 40 && blockBelow.is(BlockTags.MINEABLE_WITH_SHOVEL)) {
                    return;
                }
            }
        }
        original.call(instance, entity, knockbackAmount, oldMovement, damageSource, damage, comesFromEffect);
    }


}
