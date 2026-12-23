package com.phantasmalknight.alloy_fundamentals.mixin;

import com.phantasmalknight.alloy_fundamentals.tags.ModTags;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.piglin.Piglin;
import net.minecraft.world.entity.monster.piglin.PiglinAi;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.Optional;

@Mixin(PiglinAi.class)
public class PiglinAiMixin {

    @Unique
    private static int Constants$countRoseGoldPieces(LivingEntity entity) {
        int count = 0;
        for (EquipmentSlot slot : EquipmentSlotGroup.ARMOR) {
            if (entity.getItemBySlot(slot).is(ModTags.Items.ROSE_GOLD_ARMOR)) {
                count++;
            }
        }
        return count;
    }

    @Inject(method = "isWearingSafeArmor", at = @At("HEAD"), cancellable = true)
    private static void Constants$checkFullRoseGoldNeutrality(
            LivingEntity entity, CallbackInfoReturnable<Boolean> cir) {
        if (Constants$countRoseGoldPieces(entity) >= 2) {
            cir.setReturnValue(true);
        }
    }

    @Inject(method = "findNearestValidAttackTarget", at = @At("RETURN"), cancellable = true)
    private static void Constants$halveDetectionWithOnePiece(
            ServerLevel level,
            Piglin piglin,
            CallbackInfoReturnable<Optional<? extends LivingEntity>> cir) {
        cir.getReturnValue().ifPresent(target -> {
            if (Constants$countRoseGoldPieces(target) == 1) {
                double maxRange = piglin.getAttributeValue(Attributes.FOLLOW_RANGE) * 0.5;
                if (piglin.distanceToSqr(target) > maxRange * maxRange) {
                    cir.setReturnValue(Optional.empty());
                }
            }
        });
    }
}