package com.Tropfen_33.sophisticated_backpack_slot_balancer;

import com.Tropfen_33.sophisticated_backpack_slot_balancer.config.BackpackConfig;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Mod(SophisticatedBackpackSlotBalancer.MOD_ID)
public class SophisticatedBackpackSlotBalancer {
	public static final String MOD_ID = "sophisticated_backpack_slot_balancer";
	public static final Logger LOGGER = LoggerFactory.getLogger("SophisticatedBackpackSlotBalancer");

	public SophisticatedBackpackSlotBalancer(IEventBus modEventBus, ModContainer container) {
		container.registerConfig(ModConfig.Type.COMMON, BackpackConfig.SPEC, "sophisticated_backpack_slot_balancer-common.toml");
		modEventBus.addListener(BackpackConfig::onConfigEvent);
	}
}
