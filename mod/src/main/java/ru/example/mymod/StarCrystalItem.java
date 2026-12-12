package ru.example.mymod;

import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.level.Level;

/**
 * Звёздный кристалл: при использовании (ПКМ) даёт эффект "Лунная сила" на 30 секунд.
 */
public class StarCrystalItem extends Item {

    public StarCrystalItem() {
        super(new Item.Properties()
                .stacksTo(16)
                .rarity(Rarity.EPIC));
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (!level.isClientSide) {
            player.addEffect(new MobEffectInstance(
                    MyMod.LUNAR_POWER.get(), 20 * 30, 1));
            player.displayClientMessage(
                    Component.literal("§d✦ Лунная сила пробуждается!"), true);
            stack.shrink(1);
        }
        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide);
    }
}
