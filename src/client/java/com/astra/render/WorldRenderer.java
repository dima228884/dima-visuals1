package com.astra.render;

import com.astra.AstraClient;
import com.astra.module.impl.Hitboxes;
import com.astra.module.impl.Tracers;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderContext;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;

public final class WorldRenderer {
    public static void init() {
        WorldRenderEvents.AFTER_ENTITIES.register(WorldRenderer::render);
    }

    private static void render(WorldRenderContext ctx) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || mc.world == null) return;

        VertexConsumerProvider consumers = ctx.consumers();
        if (consumers == null) return;

        MatrixStack matrices = ctx.matrixStack();
        Vec3d cam = mc.gameRenderer.getCamera().getPos();

        Hitboxes hitboxes = AstraClient.manager.get(Hitboxes.class);
        Tracers tracers = AstraClient.manager.get(Tracers.class);
        double maxDist = tracers == null ? 64 : tracers.maxDist.value;

        for (Entity e : mc.world.getEntities()) {
            if (!(e instanceof LivingEntity living) || e == mc.player) continue;
            if (living.isInvisible()) continue;
            if (e.squaredDistanceTo(mc.player) > maxDist * maxDist) continue;

            boolean isPlayer = living instanceof PlayerEntity;
            if (hitboxes != null && hitboxes.enabled) {
                if (isPlayer || hitboxes.mobs.value) {
                    int argb = hitboxes.color.withAlpha(hitboxes.alpha.getInt() * 255 / 100);
                    drawBox(matrices, consumers, cam, living.getBoundingBox(), argb);
                }
            }

            if (tracers != null && tracers.enabled && isPlayer) {
                int argb = tracers.color.withAlpha(200);
                drawTracer(matrices, consumers, cam, living, argb);
            }
        }
    }

    private static void drawBox(MatrixStack matrices, VertexConsumerProvider consumers,
                                Vec3d cam, Box box, int argb) {
        VertexConsumer vc = consumers.getBuffer(RenderLayer.getLines());
        MatrixStack.Entry entry = matrices.peek();

        float x1 = (float) (box.minX - cam.x);
        float y1 = (float) (box.minY - cam.y);
        float z1 = (float) (box.minZ - cam.z);
        float x2 = (float) (box.maxX - cam.x);
        float y2 = (float) (box.maxY - cam.y);
        float z2 = (float) (box.maxZ - cam.z);

        line(entry, vc, x1, y1, z1, x2, y1, z1, argb);
        line(entry, vc, x2, y1, z1, x2, y1, z2, argb);
        line(entry, vc, x2, y1, z2, x1, y1, z2, argb);
        line(entry, vc, x1, y1, z2, x1, y1, z1, argb);
        line(entry, vc, x1, y2, z1, x2, y2, z1, argb);
        line(entry, vc, x2, y2, z1, x2, y2, z2, argb);
        line(entry, vc, x2, y2, z2, x1, y2, z2, argb);
        line(entry, vc, x1, y2, z2, x1, y2, z1, argb);
        line(entry, vc, x1, y1, z1, x1, y2, z1, argb);
        line(entry, vc, x2, y1, z1, x2, y2, z1, argb);
        line(entry, vc, x2, y1, z2, x2, y2, z2, argb);
        line(entry, vc, x1, y1, z2, x1, y2, z2, argb);
    }

    private static void drawTracer(MatrixStack matrices, VertexConsumerProvider consumers,
                                   Vec3d cam, LivingEntity e, int argb) {
        VertexConsumer vc = consumers.getBuffer(RenderLayer.getLines());
        MatrixStack.Entry entry = matrices.peek();

        float tx = (float) (e.getX() - cam.x);
        float ty = (float) (e.getY() + e.getHeight() / 2 - cam.y);
        float tz = (float) (e.getZ() - cam.z);

        // от точки чуть перед камерой к центру цели
        line(entry, vc, 0, -0.2f, 0, tx, ty, tz, argb);
    }

    private static void line(MatrixStack.Entry entry, VertexConsumer vc,
                             float x1, float y1, float z1,
                             float x2, float y2, float z2, int argb) {
        float r = (argb >> 16 & 255) / 255f;
        float g = (argb >> 8 & 255) / 255f;
        float b = (argb & 255) / 255f;
        float a = (argb >>> 24 & 255) / 255f;

        vc.vertex(entry, x1, y1, z1).color(r, g, b, a).normal(entry, 0, 1, 0);
        vc.vertex(entry, x2, y2, z2).color(r, g, b, a).normal(entry, 0, 1, 0);
    }
}
