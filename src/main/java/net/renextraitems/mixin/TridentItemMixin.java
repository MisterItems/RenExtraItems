package net.renextraitems.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TridentItem;
import net.renextraitems.item.enchantment.ModEnchantments;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(TridentItem.class)
public abstract class TridentItemMixin {
    @WrapOperation(method = "use", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/player/Player;isInWaterOrRain()Z"))
    private boolean eruptionOnUse(Player player, Operation<Boolean> original, @Local(argsOnly = true, name = "hand") InteractionHand hand) {
        return hasEruption(player.getItemInHand(hand)) ? player.isInLava() : original.call(player);
    }

    @WrapOperation(method = "releaseUsing", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/player/Player;isInWaterOrRain()Z"))
    private boolean eruptionOnRelease(Player player, Operation<Boolean> original, @Local(argsOnly = true, name = "itemStack") ItemStack stack) {
        return hasEruption(stack) ? player.isInLava() : original.call(player);
    }

    @Unique
    private static boolean hasEruption(ItemStack stack) {
        return stack.getEnchantments().keySet().stream().anyMatch(enchantment -> enchantment.is(ModEnchantments.ERUPTION));
    }
}