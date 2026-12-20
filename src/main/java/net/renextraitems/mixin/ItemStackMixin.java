package net.renextraitems.mixin;

import net.minecraft.ChatFormatting;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.*;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.ItemEnchantments;
import net.renextraitems.item.enchantment.ModEnchantments;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.function.Consumer;

@Mixin(ItemStack.class)
public abstract class ItemStackMixin implements ItemInstance {
    @Inject(method = "addDetailsToTooltip", at = @At(value = "INVOKE:LAST", target = "Lnet/minecraft/world/item/ItemStack;addToTooltip(Lnet/minecraft/core/component/DataComponentType;Lnet/minecraft/world/item/Item$TooltipContext;Lnet/minecraft/world/item/component/TooltipDisplay;Ljava/util/function/Consumer;Lnet/minecraft/world/item/TooltipFlag;)V"))
    private void addDetailsToTooltipEnchantmentDescriptionsInject(Item.TooltipContext context, TooltipDisplay display, @Nullable Player player, TooltipFlag tooltipFlag, Consumer<Component> builder, CallbackInfo ci) {
        if (is(Items.ENCHANTED_BOOK)) {
            ItemEnchantments stored = get(DataComponents.STORED_ENCHANTMENTS);
            if (stored != null) {
                for (Holder<Enchantment> holder : stored.keySet()) {
                    if (holder.is(ModEnchantments.RAZOR)) {
                        builder.accept(Component.literal("Deals damage a second time corresponding to the damage dealt on the initial hit").withStyle(ChatFormatting.DARK_GRAY, ChatFormatting.ITALIC));
                        builder.accept(Component.literal("Exclusive with damage dealing enchantments").withStyle(ChatFormatting.RED, ChatFormatting.ITALIC));
                    } else if (holder.is(ModEnchantments.WITHERING)) {
                        builder.accept(Component.literal("Applies wither to entities").withStyle(ChatFormatting.DARK_GRAY, ChatFormatting.ITALIC));
                        builder.accept(Component.literal("Exclusive with fire aspect").withStyle(ChatFormatting.RED, ChatFormatting.ITALIC));
                    } else if (holder.is(ModEnchantments.ERUPTION)) {
                        builder.accept(Component.literal("Allows riptiding through lava").withStyle(ChatFormatting.DARK_GRAY, ChatFormatting.ITALIC));
                        builder.accept(Component.literal("Exclusive with riptide").withStyle(ChatFormatting.RED, ChatFormatting.ITALIC));
                    } else if (holder.is(ModEnchantments.NATURAL_MENDING)) {
                        builder.accept(Component.literal("Equipment within your inventory naturally regains durability over time").withStyle(ChatFormatting.DARK_GRAY, ChatFormatting.ITALIC));
                        builder.accept(Component.literal("Exclusive with mending").withStyle(ChatFormatting.RED, ChatFormatting.ITALIC));
                    } else if (holder.is(ModEnchantments.BURIED_CURSE)) {
                        builder.accept(Component.literal("Weaker enemies will sink in to the ground if the ground is made from soft blocks").withStyle(ChatFormatting.DARK_GRAY, ChatFormatting.ITALIC));
                    }
                }
            }
        }
    }
}
