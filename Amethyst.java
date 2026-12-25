package amethyst;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.minecraft.util.Identifier;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import org.lwjgl.glfw.GLFW;
import java.util.List;

public class Amethyst implements ClientModInitializer {
    public static final Module ESP = new Module("ESP", "Подсветка мобов и игроков", mc -> {}, mc -> {});
    public static final List<Module> MODULES = List.of(
        new Module("Fly", "Полёт",
            mc -> { mc.player.getAbilities().allowFlying = true; },
            mc -> {
                var a = mc.player.getAbilities();
                if (!mc.player.isCreative() && !mc.player.isSpectator()) { a.allowFlying = false; a.flying = false; }
            }),
        new Module("Sprint", "Бег без двойного нажатия",
            mc -> { if (mc.player.forwardSpeed > 0) mc.player.setSprinting(true); }, mc -> {}),
        new Module("Fullbright", "Видно в темноте",
            mc -> mc.player.addStatusEffect(new StatusEffectInstance(StatusEffects.NIGHT_VISION, 400, 0, false, false)),
            mc -> mc.player.removeStatusEffect(StatusEffects.NIGHT_VISION)),
        ESP);

    @Override
    public void onInitializeClient() {
        KeyBinding menu = KeyBindingHelper.registerKeyBinding(
            new KeyBinding("Меню Amethyst Client", GLFW.GLFW_KEY_RIGHT_SHIFT,
                KeyBinding.Category.create(Identifier.of("amethyst", "main"))));

        ClientTickEvents.END_CLIENT_TICK.register(mc -> {
            if (mc.player == null) return;
            while (menu.wasPressed()) mc.setScreen(new Menu());
            MODULES.forEach(m -> m.tick(mc));
        });

        HudElementRegistry.addLast(Identifier.of("amethyst", "hud"), (ctx, delta) -> {
            var mc = MinecraftClient.getInstance();
            if (mc.options.hudHidden) return;
            ctx.drawTextWithShadow(mc.textRenderer, "AMETHYST CLIENT", 6, 6, 0xFFB79CFF);
            int y = 20;
            for (Module m : MODULES) {
                if (!m.on) continue;
                ctx.fill(4, y - 2, 6, y + 9, 0xFF7DE2D1);
                ctx.drawTextWithShadow(mc.textRenderer, m.name, 10, y, 0xFFF1EEFF);
                y += 12;
            }
        });
    }
}
