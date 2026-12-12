package ru.example.mymod;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;

/**
 * Эффект "Лунная сила": каждый тик восстанавливает 1 HP и даёт вспышки силы.
 */
public class LunarPowerEffect extends MobEffect {

    public LunarPowerEffect(MobEffectCategory category, int color) {
        super(category, color);
    }

    @Override
    public void applyEffectTick(LivingEntity entity, int amplifier) {
        // Лечение на величину эффекта (как Regeneration)
        entity.heal((float) (1 << amplifier));
        // Каждые 100 тиков — короткий эффект Силы
        if (entity.tickCount % 100 == 0) {
            entity.addEffect(new net.minecraft.world.effect.MobEffectInstance(
                    MobEffects.DAMAGE_BOOST, 60, amplifier));
        }
    }

    @Override
    public boolean isDurationEffectTick(int duration, int amplifier) {
        // Срабатывать каждые 25 тиков (как регенерация)
        int interval = 25 >> amplifier;
        return interval > 0 ? duration % interval == 0 : true;
    }
}
