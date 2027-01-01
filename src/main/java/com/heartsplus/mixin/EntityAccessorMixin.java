package com.heartsplus.mixin;

import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

/**
 * Reads Entity.invulnerableTime without a direct field access. The field is
 * public in 26.1-26.2 and private in 26.3; the accessor is generated inside
 * Entity, so one jar works across the whole 26.x line.
 */
@Mixin(Entity.class)
public interface EntityAccessorMixin {
	@Accessor("invulnerableTime")
	int heartsplus$getInvulnerableTime();
}
