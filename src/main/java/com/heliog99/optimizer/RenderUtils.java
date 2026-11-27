package com.heliog99.optimizer;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.Camera;
import net.minecraft.util.math.Vec3d;
import org.joml.Vector3f;

public class RenderUtils {
    public static final double DIST_8X8_SQ = 60.0 * 60.0;
    public static final double DIST_4X4_SQ = 110.0 * 110.0;
    public static final double DIST_2X2_SQ = 170.0 * 170.0;
    public static final double SIMPLIFY_ENTITY_DIST_SQ = 40.0 * 40.0;
    public static final double BLOCK_ANIM_DIST_SQ = 48.0 * 48.0;
    private static final double MAX_ENTITY_DIST_SQ = 190.0 * 190.0;
    private static final double MAX_PARTICLE_DIST_SQ = 32.0 * 32.0;

    public static int getTargetMipLevel(double distSq) {
        if (distSq > DIST_2X2_SQ) return 3;
        else if (distSq > DIST_4X4_SQ) return 2;
        else if (distSq > DIST_8X8_SQ) return 1;
        return 0;
    }

    public static double getDistanceSqToCamera(double targetX, double targetY, double targetZ) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.gameRenderer == null) return 0.0;
        Vec3d camPos = client.gameRenderer.getCamera().getPos();
        double dx = targetX - camPos.x;
        double dy = targetY - camPos.y;
        double dz = targetZ - camPos.z;
        return dx * dx + dy * dy + dz * dz;
    }

    public static boolean shouldSimplifyEntity(double targetX, double targetY, double targetZ) {
        if (shouldCull(targetX, targetY, targetZ, false)) return true;
        return getDistanceSqToCamera(targetX, targetY, targetZ) > SIMPLIFY_ENTITY_DIST_SQ;
    }

    public static boolean shouldSkipBlockAnimation(double targetX, double targetY, double targetZ) {
        if (shouldCull(targetX, targetY, targetZ, false)) return true;
        return getDistanceSqToCamera(targetX, targetY, targetZ) > BLOCK_ANIM_DIST_SQ;
    }

    public static boolean shouldCull(double targetX, double targetY, double targetZ, boolean isParticle) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player == null || client.gameRenderer == null) return false;
        if (!client.options.getPerspective().isFirstPerson()) return false;

        Camera camera = client.gameRenderer.getCamera();
        Vec3d camPos = camera.getPos();
        double dx = targetX - camPos.x;
        double dy = targetY - camPos.y;
        double dz = targetZ - camPos.z;
        double distSq = dx * dx + dy * dy + dz * dz;

        double maxDist = isParticle ? MAX_PARTICLE_DIST_SQ : MAX_ENTITY_DIST_SQ;
        if (distSq > maxDist) return true;
        if (distSq < 9.0) return false;

        Vector3f lookVec = camera.getHorizontalPlane();
        double dot = (dx * lookVec.x) + (dy * lookVec.y) + (dz * lookVec.z);
        return dot < -1.5;
    }
}
