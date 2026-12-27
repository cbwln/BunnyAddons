package com.cbwln.bunnyaddons.mixin;

import com.cbwln.bunnyaddons.module.impl.Fullbright;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.renderpearl.api.textures.GpuTexture;
import net.minecraft.client.renderer.Lightmap;
import org.joml.Vector4f;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Lightmap.class)
public abstract class LightmapMixin {
    @Shadow @Final
    private GpuTexture texture;

    @Inject(method = "render", at = @At("HEAD"), cancellable = true)
    private void bunnyaddons$fullbright(CallbackInfo ci) {
        if (Fullbright.INSTANCE.getEnabled()) {
            RenderSystem.getDevice().createCommandEncoder().clearColorTexture(texture, new Vector4f(1.0f));
            ci.cancel();
        }
    }
}
