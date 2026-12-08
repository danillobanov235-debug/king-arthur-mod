package com.example.kingarthur.registry;

import com.example.kingarthur.KingArthurMod;
import com.example.kingarthur.entity.KingArthurEntity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModEntities {
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES =
            DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, KingArthurMod.MODID);

    public static final RegistryObject<EntityType<KingArthurEntity>> KING_ARTHUR =
            ENTITY_TYPES.register("king_arthur", () -> EntityType.Builder
                    .of(KingArthurEntity::new, MobCategory.MISC)
                    .sized(0.6F, 1.95F)
                    .clientTrackingRange(10)
                    .build("king_arthur"));
}
