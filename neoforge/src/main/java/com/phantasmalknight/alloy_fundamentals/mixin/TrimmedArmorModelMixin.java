package com.phantasmalknight.alloy_fundamentals.mixin;

import com.phantasmalknight.alloy_fundamentals.Constants;
import net.minecraft.SharedConstants;
import net.minecraft.client.gui.screens.TitleScreen;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.item.ItemModel;
import net.minecraft.client.renderer.item.ItemModelResolver;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.entity.ItemOwner;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.equipment.trim.ArmorTrim;
import net.neoforged.neoforge.client.model.item.TrimmedArmorModel;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(TrimmedArmorModel.class)
public class TrimmedArmorModelMixin {

    @Shadow @Final private ItemModel baseModel;

    @Inject(method = "update", at = @At("HEAD"), cancellable = true)
    private void alloyFundamentals$skipCustomTrimLayer(
            ItemStackRenderState state, ItemStack stack, ItemModelResolver resolver,
            ItemDisplayContext context, @Nullable ClientLevel level, @Nullable ItemOwner owner,
            int seed, CallbackInfo ci) {
        ArmorTrim trim = stack.get(DataComponents.TRIM);
        if (trim != null && trim.material().unwrapKey()
                .map(key -> key.identifier().getNamespace().equals(Constants.MOD_ID))
                .orElse(false)) {
            this.baseModel.update(state, stack, resolver, context, level, owner, seed);
            ci.cancel();
        }
    }
}