package lowfiremodel;

import lowfiremodel.config.LowFireModelConfig;
import me.shedaniel.autoconfig.AutoConfig;
import me.shedaniel.autoconfig.serializer.GsonConfigSerializer;
import net.fabricmc.api.ClientModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class LowFireModelClient implements ClientModInitializer {
	public static final String MOD_ID = "low-fire-model";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);
	public static LowFireModelConfig config;
	@Override
	public void onInitializeClient() {
		LOGGER.info("Low Fire Model loaded!");
		AutoConfig.register(LowFireModelConfig.class, GsonConfigSerializer::new);
		config = AutoConfig.getConfigHolder(LowFireModelConfig.class).getConfig();
	}
}