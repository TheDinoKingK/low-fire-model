package lowfiremodel.config;
import lowfiremodel.LowFireModel;
import net.fabricmc.loader.api.FabricLoader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

// most of this code is copied from legoraft's Simple Armor Hud config system.
public class Config {
    public static boolean ENABLED = true;
    public static int HEIGHT = 75;

    private static final Path CONFIG_PATH = FabricLoader.getInstance().getConfigDir().resolve("lowFireModel.properties");

    public static void write(Properties properties) {
        properties.setProperty("enabled", Boolean.toString(ENABLED));
        properties.setProperty("height", Integer.toString(HEIGHT));
    }

    public void read(Properties properties) {
        properties.getProperty("enabled", Boolean.toString(ENABLED));
        properties.getProperty("height", Integer.toString(HEIGHT));
    }

    public static void save() {
        Properties properties = new Properties();
        write(properties);

        if(!Files.exists(CONFIG_PATH)) {
            try {
                Files.createFile(CONFIG_PATH);
            } catch (IOException e) {
                LowFireModel.LOGGER.error("failed to create config file");
            }
        }

        try {
            properties.store(Files.newOutputStream(CONFIG_PATH), "lowFireModel config file");
        } catch (IOException e) {
            LowFireModel.LOGGER.error("failed to write config");
        }
    }

    public void load() {
        Properties properties = new Properties();

        if (!Files.exists(CONFIG_PATH)) {
            try {
                Files.createFile(CONFIG_PATH);
                save();
            } catch (IOException e) {
                LowFireModel.LOGGER.error("Failed to create config file");
            }
        }

        try {
            properties.load(Files.newInputStream(CONFIG_PATH));
        } catch (IOException e) {
            LowFireModel.LOGGER.error("Failed to read config");
        }

        read(properties);
    }
}
