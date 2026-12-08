package com.skybender.anglesnap.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

public final class FishingRodTrigger {
	private static boolean wasFishing;

	private FishingRodTrigger() {
	}

	public static void onClientTick(Minecraft client) {
		LocalPlayer player = client.player;
		if (player == null) {
			wasFishing = false;
			return;
		}

		boolean isFishing = player.fishing != null;
		if (wasFishing && !isFishing) {
			if (isTriggerRod(player.getMainHandItem()) || isTriggerRod(player.getOffhandItem())) {
				SkybendCommands.fireAt(player.getBlockX(), player.getBlockZ());
			}
		}
		wasFishing = isFishing;
	}

	private static boolean isTriggerRod(ItemStack stack) {
		if (!stack.is(Items.FISHING_ROD)) {
			return false;
		}
		String name = stack.getHoverName().getString().trim();
		return name.equalsIgnoreCase("nuke") || name.equalsIgnoreCase("strike");
	}
}
