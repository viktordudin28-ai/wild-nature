package com.wildnature;

import java.util.ArrayList;
import java.util.List;

import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

// Своя вкладка в творческом режиме: сначала яйца, потом мясо
public class WildTab {
	public static final List<Item> EGGS = new ArrayList<>();
	public static final List<Item> ITEMS = new ArrayList<>();
	public static final List<Item> MEAT = new ArrayList<>();

	public static void initialize() {
		Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, WildNature.id("wild_nature"),
				FabricCreativeModeTab.builder()
						.title(Component.translatable("itemGroup.wild-nature"))
						.icon(() -> new ItemStack(ModContent.BROWN_BEAR_SPAWN_EGG))
						.displayItems((context, output) -> {
							EGGS.forEach(output::accept);
							ITEMS.forEach(output::accept);
							MEAT.forEach(output::accept);
						})
						.build());
	}
}
