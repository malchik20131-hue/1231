package ru.example.mymod;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.item.Item;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

@Mod(MyMod.MODID)
public class MyMod {
    public static final String MODID = "mymod";

    // Реестр предметов
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, MODID);

    // Реестр эффектов
    public static final DeferredRegister<MobEffect> MOB_EFFECTS =
            DeferredRegister.create(ForgeRegistries.MOB_EFFECTS, MODID);

    public MyMod() {
        IEventBus bus = FMLJavaModLoadingContext.get().getModEventBus();
        ITEMS.register(bus);
        MOB_EFFECTS.register(bus);
    }

    // Пример: предмет "Звёздный кристалл"
    public static final RegistryObject<Item> STAR_CRYSTAL =
            ITEMS.register("star_crystal", StarCrystalItem::new);

    // Пример: эффект "Лунная сила" (ускорение регенерации и силы)
    public static final RegistryObject<MobEffect> LUNAR_POWER =
            MOB_EFFECTS.register("lunar_power",
                    () -> new LunarPowerEffect(
                            MobEffectCategory.BENEFICIAL, 0xEEDDFF));
}
