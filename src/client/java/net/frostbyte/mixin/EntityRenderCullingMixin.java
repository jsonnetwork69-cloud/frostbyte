package net.frostbyte.mixin;

import net.frostbyte.config.FrostByteConfig;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.entity.EntityRenderDispatcher;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Skips entity rendering setup for entities that are far outside the visible range.
 * Only pure render work is skipped, never game logic or collision.
 */
@Mixin(EntityRenderDispatcher.class)
public class EntityRenderCullingMixin {
	private static final double FROSTBYTE_MAX_DISTANCE_SQR = 96.0 * 96.0;

	@Inject(method = "prepare", at = @At("HEAD"), cancellable = true)
	private void frostbyte$cullUnseen(Entity entity, double x, double y, double z, float partialTick, CallbackInfo ci) {
		if (!FrostByteConfig.entityCulling) return;

		Minecraft mc = Minecraft.getInstance();
		if (mc.player == null || entity == mc.player) return;
		if (entity.hasGlowingTag()) return;

		if (entity.distanceToSqr(mc.player) > FROSTBYTE_MAX_DISTANCE_SQR) {
			ci.cancel();
		}
	}
}
