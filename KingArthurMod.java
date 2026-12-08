package com.example.kingarthur;

import com.example.kingarthur.entity.KingArthurEntity;
import com.example.kingarthur.registry.ModEntities;
import com.example.kingarthur.registry.ModItems;
import net.minecraft.world.entity.SpawnPlacements;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(KingArthurMod.MODID)
public class KingArthurMod {
    public static final String MODID = "kingarthur";

    public KingArthurMod() {
        IEventBus bus = FMLJavaModLoadingContext.get().getModEventBus();
        ModItems.ITEMS.register(bus);
        ModEntities.ENTITY_TYPES.register(bus);
    }
}
