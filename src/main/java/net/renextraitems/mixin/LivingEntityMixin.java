package net.renextraitems.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.core.registries.Registries;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeMap;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.renextraitems.RenExtraItems;
import net.renextraitems.item.enchantment.ModEnchantments;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LivingEntity.class)
public abstract class LivingEntityMixin extends Entity {
    @Shadow
    public abstract float getMaxHealth();

    @Shadow
    public abstract AttributeMap getAttributes();

    @Shadow
    @Final
    protected EntityEquipment equipment;

    @Shadow
    public abstract ItemStack getItemBySlot(EquipmentSlot slot);

    public LivingEntityMixin(EntityType<?> type, Level level) {
        super(type, level);
    }

    @Inject(method = "hurtServer", at = @At(value = "INVOKE:FIRST", target = "Lnet/minecraft/world/entity/LivingEntity;setLastDamageSource(Lnet/minecraft/world/damagesource/DamageSource;)V"))
    private void hurtServerBuriedApplyInject(ServerLevel level, DamageSource source, float damage, CallbackInfoReturnable<Boolean> cir) {
        Entity entity = source.getEntity();
        if (entity instanceof LivingEntity livingEntity && !((Object) this instanceof Player)) {
            if (EnchantmentHelper.getEnchantmentLevel(
                    level.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(ModEnchantments.BURIED_CURSE),
                    livingEntity) > 0) {
                BlockState blockBelow = level.getBlockState(blockPosition().below());
                if (getMaxHealth() <= 40 && blockBelow.is(BlockTags.MINEABLE_WITH_SHOVEL)) {
                    AttributeMap attributes = getAttributes();
                    AttributeInstance jumpStrength = attributes.getInstance(Attributes.JUMP_STRENGTH);
                    AttributeInstance stepHeight = attributes.getInstance(Attributes.STEP_HEIGHT);
                    if (jumpStrength != null && stepHeight != null) {
                        jumpStrength.addOrReplacePermanentModifier(
                                new AttributeModifier(RenExtraItems.id("buried_curse"), -1.0D, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL));
                        stepHeight.addOrReplacePermanentModifier(
                                new AttributeModifier(RenExtraItems.id("buried_curse"), -1.0D, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL));
                    }
                    setPos(position().add(0.0D, -0.15D, 0.0D));
                }
            }
        }
    }

    @WrapOperation(method = "hurtServer", at = @At(value = "INVOKE:FIRST", target = "Lnet/minecraft/world/entity/LivingEntity;dealDefaultKnockback(Lnet/minecraft/world/damagesource/DamageSource;FZ)V"))
    private void hurtServerBuriedKnockbackWrap(LivingEntity instance, DamageSource source, float damage, boolean blocked, Operation<Void> original) {
        Entity entity = source.getEntity();
        if (entity instanceof LivingEntity livingEntity) {
            if (EnchantmentHelper.getEnchantmentLevel(
                    level().registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(ModEnchantments.BURIED_CURSE),
                    livingEntity) > 0) {
                BlockState blockBelow = level().getBlockState(blockPosition().below());
                if (getMaxHealth() <= 40 && blockBelow.is(BlockTags.MINEABLE_WITH_SHOVEL)) {
                    return;
                }
            }
        }
        original.call(instance, source, damage, blocked);
    }

    @Inject(method = "aiStep", at = @At(value = "TAIL"))
    private void aiStepNaturalMendingInject(CallbackInfo ci) {
        if (level().getGameTime() % 30 == 0) {
            for (EquipmentSlot slot : EquipmentSlot.values()) {
                ItemStack equipmentItem = getItemBySlot(slot);
                tryRepair(equipmentItem);
            }
            if ((Object) this instanceof Player player) {
                for (ItemStack inventoryItem : player.getInventory()) {
                    tryRepair(inventoryItem);
                }
            }
        }
    }

    private void tryRepair(ItemStack item) {
        if (EnchantmentHelper.getEnchantmentLevel(
                level().registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(ModEnchantments.NATURAL_MENDING),
                (LivingEntity) (Object) this) > 0) {
            item.setDamageValue(Math.max(0, item.getDamageValue() - 1));
        }
    }


}
