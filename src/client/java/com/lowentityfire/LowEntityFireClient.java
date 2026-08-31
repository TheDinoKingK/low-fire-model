package com.lowentityfire;

import com.lowentityfire.config.Config;
import net.fabricmc.api.ClientModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class LowEntityFireClient implements ClientModInitializer {
	public static final Logger LOGGER = LoggerFactory.getLogger("low-entity-fire");
	public static final Config config = new Config();
	@Override
	public void onInitializeClient() {
		LOGGER.info("Low Entity Fire loaded!");
		config.load();
	}
}