package com.guest.mod;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = GuestMod.ID)
public class HeartItem extends Item {
    private static final String KEY = "PlayerPersisted";

    public HeartItem() { super(new Item.Properties()); }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player p, InteractionHand hand) {
        ItemStack stack = p.getItemInHand(hand);
        CompoundTag saved = p.getPersistentData().getCompound(KEY);
        int count = saved.getInt("guestHearts");
        if (count >= 5) return InteractionResultHolder.fail(stack);
        if (!level.isClientSide) {
            saved.putInt("guestHearts", count + 1);
            p.getPersistentData().put(KEY, saved);
            apply(p);
            stack.shrink(1);
        }
        return InteractionResultHolder.success(stack);
    }

    // keep the hearts after death
    @SubscribeEvent
    public static void clone(PlayerEvent.Clone e) {
        CompoundTag old = e.getOriginal().getPersistentData().getCompound(KEY);
        e.getEntity().getPersistentData().put(KEY, old.copy());
    }

    public static void apply(Player p) {
        int count = p.getPersistentData().getCompound(KEY).getInt("guestHearts");
        var health = p.getAttribute(Attributes.MAX_HEALTH);
        var id = ResourceLocation.fromNamespaceAndPath(GuestMod.ID, "hearts");
        health.removeModifier(id);
        if (count > 0) health.addPermanentModifier(new AttributeModifier(id, count * 4.0, AttributeModifier.Operation.ADD_VALUE));
    }
}
