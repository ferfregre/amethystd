package amethyst;

import net.minecraft.client.MinecraftClient;
import java.util.function.Consumer;

public class Module {
    public final String name, info;
    public boolean on;
    private final Consumer<MinecraftClient> tick, off;

    Module(String name, String info, Consumer<MinecraftClient> tick, Consumer<MinecraftClient> off) {
        this.name = name; this.info = info; this.tick = tick; this.off = off;
    }
    void tick(MinecraftClient mc) { if (on) tick.accept(mc); }
    void toggle(MinecraftClient mc) { on = !on; if (!on && mc.player != null) off.accept(mc); }
}
