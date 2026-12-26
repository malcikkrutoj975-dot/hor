package com.guest.mod;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.item.*;
import net.minecraftforge.common.ForgeSpawnEggItem;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.*;

@Mod(GuestMod.ID)
public class GuestMod {
    public static final String ID = "guestmod";
    static final DeferredRegister<EntityType<?>> ENTITIES = DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, ID);
    static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, ID);

    public static final RegistryObject<EntityType<Guest>> GUEST = ENTITIES.register("guest",
            () -> EntityType.Builder.of(Guest::new, MobCategory.MONSTER).sized(0.8F, 3.4F).build("guest"));
    public static final RegistryObject<Item> SCYTHE = ITEMS.register("scythe", ScytheItem::new);
    public static final RegistryObject<Item> MASK = ITEMS.register("mask", MaskItem::new);
    public static final RegistryObject<Item> HEART = ITEMS.register("heart", HeartItem::new);
    public static final RegistryObject<Item> EGG = ITEMS.register("guest_egg",
            () -> new ForgeSpawnEggItem(GUEST, 0x141012, 0xC8C4B4, new Item.Properties()));

    public GuestMod(FMLJavaModLoadingContext context) {
        IEventBus bus = context.getModEventBus();
        ENTITIES.register(bus);
        ITEMS.register(bus);
        bus.addListener((EntityAttributeCreationEvent e) -> e.put(GUEST.get(), Guest.attributes().build()));
        bus.addListener((BuildCreativeModeTabContentsEvent e) -> {
            if (e.getTabKey() == CreativeModeTabs.COMBAT) {
                e.accept(SCYTHE.get());
                e.accept(MASK.get());
                e.accept(HEART.get());
                e.accept(EGG.get());
            }
        });
    }
}
