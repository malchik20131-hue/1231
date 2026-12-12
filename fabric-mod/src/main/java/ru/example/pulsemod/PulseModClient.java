package ru.example.pulsemod;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;

/**
 * Клиентский мод в духе Pulse Visuals:
 *  - пульсирующее кольцо здоровья (чем меньше HP — тем быстрее и сильнее пульс);
 *  - вспышка-виньетка при получении урона;
 *  - HUD-виджет с FPS и координатами.
 */
public class PulseModClient implements ClientModInitializer {
    public static final String MOD_ID = "pulsemod";

    /** Тик «вспышки» при уроне (обратно отсчитывает длительность). */
    private int damageFlashTicks = 0;
    private float lastHealth = -1f;

    @Override
    public void onInitializeClient() {
        Identifier id = Identifier.fromNamespaceAndPath(MOD_ID, "pulse_hud");
        HudElementRegistry.addLast(id, this::render);

        // Отслеживаем урон игроку для вспышки
        ClientTickEvents.END_CLIENT_TICK.register(mc -> {
            LocalPlayer p = mc.player;
            if (p != null && lastHealth >= 0f && p.getHealth() < lastHealth) {
                damageFlashTicks = 12;
            }
            if (p != null) lastHealth = p.getHealth();
            if (damageFlashTicks > 0) damageFlashTicks--;
        });
    }

    private void render(GuiGraphics graphics, DeltaTracker deltaTracker) {
        Minecraft mc = Minecraft.getInstance();
        LocalPlayer player = mc.player;
        PulseConfig cfg = PulseConfig.INSTANCE;
        if (player == null || mc.options.hideGui) return;

        int sw = mc.getWindow().getGuiScaledWidth();
        int sh = mc.getWindow().getGuiScaledHeight();

        // --- Вспышка при уроне (красная виньетка по краям экрана) ---
        if (cfg.damageFlash && damageFlashTicks > 0) {
            float a = damageFlashTicks / 12f;
            int alpha = (int) (a * 90f);
            int col = (alpha << 24) | 0x00FF2020;
            int band = Math.max(2, (int) (sh * 0.06f));
            graphics.fill(0, 0, sw, band, col);
            graphics.fill(0, sh - band, sw, sh, col);
            graphics.fill(0, 0, band, sh, col);
            graphics.fill(sw - band, 0, sw, sh, col);
        }

        // --- FPS / координаты (левый верхний угол) ---
        if (cfg.infoHud) {
            String info = "FPS: " + mc.getFps()
                    + "\nXYZ: " + fmt(player.getX()) + " " + fmt(player.getY()) + " " + fmt(player.getZ());
            graphics.drawString(mc.font, info, 4, 4, 0xE0FFFFFF, true);
        }

        // --- Пульсирующее кольцо здоровья по центру ---
        if (!cfg.healthRing) return;

        float hp = player.getHealth();
        float maxHp = Math.max(1f, player.getMaxHealth());
        float ratio = Mth.clamp(hp / maxHp, 0f, 1f);

        // чем меньше HP — тем сильнее и быстрее пульсация
        float pulseSpeed = 0.5f + (1f - ratio) * 3f;
        long now = System.currentTimeMillis();
        float phase = ((now % (long) (1000f / pulseSpeed)) * 0.001f) * pulseSpeed;
        float pulse = Mth.sin(phase * Mth.TWO_PI * 0.5f) * (1f - ratio) * 3f;

        float cx = sw / 2f;
        float cy = sh / 2f + cfg.ringOffsetY;
        float radius = cfg.ringRadius + pulse;

        int color = blendColor(ratio);
        drawRing(graphics, cx, cy, radius, color, ratio);
    }

    private void drawRing(GuiGraphics g, float cx, float cy, float r, int color, float ratio) {
        int segments = 48;
        int filled = (int) (segments * ratio);
        for (int i = 0; i < segments; i++) {
            double a = (i / (double) segments) * Mth.TWO_PI - Mth.HALF_PI;
            int x = (int) (cx + Mth.cos((float) a) * r);
            int y = (int) (cy + Mth.sin((float) a) * r);
            int c = i < filled ? color : 0x40202020;
            g.fill(x, y, x + 1, y + 1, c);
        }
    }

    private int blendColor(float ratio) {
        // зелёный -> жёлтый -> красный
        float t = ratio;
        int r = (int) (255 * Mth.clamp(1.4f - t * 1.4f, 0.25f, 1f));
        int gr = (int) (255 * Mth.clamp(t * 1.6f, 0.15f, 1f));
        return (0xFF << 24) | (r << 16) | (gr << 8) | 40;
    }

    private String fmt(double d) {
        return String.format("%.1f", d);
    }
}
