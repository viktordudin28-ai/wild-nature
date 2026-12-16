package com.wildnature;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;

public class WildSounds {
	public static final SoundEvent BEAR_AMBIENT = register("bear_ambient");
	public static final SoundEvent BEAR_HURT = register("bear_hurt");
	public static final SoundEvent BEAR_DEATH = register("bear_death");
	public static final SoundEvent EAGLE_AMBIENT = register("eagle_ambient");
	public static final SoundEvent EAGLE_HURT = register("eagle_hurt");
	public static final SoundEvent OWL_AMBIENT = register("owl_ambient");
	public static final SoundEvent OWL_HURT = register("owl_hurt");

	private static SoundEvent register(String name) {
		Identifier id = WildNature.id(name);
		return Registry.register(BuiltInRegistries.SOUND_EVENT, id, SoundEvent.createVariableRangeEvent(id));
	}

	public static void initialize() {
		// загружает класс, чтобы звуки зарегистрировались
	}
}
