package com.guest.mod.client;

import com.guest.mod.Guest;
import com.guest.mod.GuestMod;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = GuestMod.ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ClientEvents {
    static final ModelLayerLocation LAYER = new ModelLayerLocation(
            ResourceLocation.fromNamespaceAndPath(GuestMod.ID, "guest"), "main");
    static final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath(GuestMod.ID, "textures/entity/guest.png");

    @SubscribeEvent
    public static void layers(EntityRenderersEvent.RegisterLayerDefinitions e) {
        e.registerLayerDefinition(LAYER, GuestModel::createLayer);
    }

    @SubscribeEvent
    public static void renderers(EntityRenderersEvent.RegisterRenderers e) {
        e.registerEntityRenderer(GuestMod.GUEST.get(), ctx ->
                new MobRenderer<Guest, GuestModel>(ctx, new GuestModel(ctx.bakeLayer(LAYER)), 0.5F) {
                    @Override public ResourceLocation getTextureLocation(Guest g) { return TEXTURE; }
                });
    }
}
