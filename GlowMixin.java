package amethyst.mixin;

import amethyst.Amethyst;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(MinecraftClient.class)
public class GlowMixin {
    @Inject(method = "hasOutline", at = @At("HEAD"), cancellable = true)
    private void amethystEsp(Entity e, CallbackInfoReturnable<Boolean> cir) {
        if (Amethyst.ESP.on && e instanceof LivingEntity) cir.setReturnValue(true);
    }
}
