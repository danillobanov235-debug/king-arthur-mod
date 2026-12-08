package com.example.kingarthur.entity;

import com.example.kingarthur.registry.ModEntities;
import com.example.kingarthur.registry.ModItems;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;

public class KingArthurEntity extends PathfinderMob {
    private static final String QUEST_DONE = "KingArthurQuestComplete";

    public KingArthurEntity(EntityType<? extends PathfinderMob> type, Level level) {
        super(type, level);
        this.setCustomName(Component.literal("Король Артур"));
        this.setCustomNameVisible(true);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return PathfinderMob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 40.0D)
                .add(Attributes.MOVEMENT_SPEED, 0.25D)
                .add(Attributes.FOLLOW_RANGE, 24.0D);
    }

    @Override
    protected InteractionResult mobInteract(Player player, InteractionHand hand) {
        if (hand != InteractionHand.MAIN_HAND) return InteractionResult.PASS;

        if (!level().isClientSide && player instanceof ServerPlayer serverPlayer) {
            if (serverPlayer.getPersistentData().getBoolean(QUEST_DONE)) {
                serverPlayer.sendSystemMessage(Component.literal("Король Артур: Спасибо, храбрый путник. Экскалибур теперь в твоих руках!"));
            } else if (countDiamonds(serverPlayer) >= 3) {
                removeDiamonds(serverPlayer, 3);
                serverPlayer.getInventory().add(ModItems.EXCALIBUR.get().getDefaultInstance());
                serverPlayer.getPersistentData().putBoolean(QUEST_DONE, true);
                serverPlayer.sendSystemMessage(Component.literal("Король Артур: Ты принёс три алмаза! Прими Экскалибур и стань защитником зимнего королевства!"));
            } else {
                serverPlayer.sendSystemMessage(Component.literal("Король Артур: Приветствую! Принеси мне 3 алмаза, и я вручу тебе легендарный Экскалибур."));
                serverPlayer.sendSystemMessage(Component.literal("Королевское задание: найди 3 алмаза и вернись ко мне."));
            }
        }
        return InteractionResult.sidedSuccess(level().isClientSide);
    }

    private int countDiamonds(Player player) {
        return player.getInventory().items.stream()
                .filter(stack -> stack.is(Items.DIAMOND))
                .mapToInt(stack -> stack.getCount()).sum();
    }

    private void removeDiamonds(Player player, int amount) {
        int left = amount;
        for (var stack : player.getInventory().items) {
            if (left <= 0) break;
            if (stack.is(Items.DIAMOND)) {
                int take = Math.min(left, stack.getCount());
                stack.shrink(take);
                left -= take;
            }
        }
    }

}
