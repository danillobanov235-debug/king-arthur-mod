package com.example.kingarthur.client;

import com.example.kingarthur.KingArthurMod;
import com.example.kingarthur.entity.KingArthurEntity;
import net.minecraft.client.model.VillagerModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;

public class KingArthurRenderer extends MobRenderer<KingArthurEntity, VillagerModel<KingArthurEntity>> {
    private static final ResourceLocation TEXTURE =
            new ResourceLocation("minecraft", "textures/entity/villager/villager.png");

    public KingArthurRenderer(EntityRendererProvider.Context context) {
        super(context, new VillagerModel<>(context.bakeLayer(ModelLayers.VILLAGER)), 0.5F);
    }

    @Override
    public ResourceLocation getTextureLocation(KingArthurEntity entity) {
        return TEXTURE;
    }
}
