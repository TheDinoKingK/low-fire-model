package lowfiremodel;

import lowfiremodel.config.Config;
import net.fabricmc.api.ClientModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class LowFireModelClient implements ClientModInitializer {
	public static final Logger LOGGER = LoggerFactory.getLogger("low-fire-model");
	public static final Config config = new Config();
	@Override
	public void onInitializeClient() {
		LOGGER.info("Low Fire Model loaded!");
		config.load();
	}
}