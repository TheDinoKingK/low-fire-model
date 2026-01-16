package lowfiremodel.config;
import me.shedaniel.autoconfig.ConfigData;
import me.shedaniel.autoconfig.annotation.Config;
import lowfiremodel.LowFireModelClient;
import me.shedaniel.autoconfig.annotation.ConfigEntry;

// crappy cloth auto config implementation (I don't understand the docs)
@Config(name = LowFireModelClient.MOD_ID)
public class LowFireModelConfig implements ConfigData {
    @ConfigEntry.Gui.Excluded
    private final int sliderMax = 150;

    @ConfigEntry.BoundedDiscrete(max = sliderMax)
    public long FIRE_HEIGHT = 75;
    @ConfigEntry.BoundedDiscrete(max = sliderMax)
    public long FIRE_WIDTH = 100;
    @ConfigEntry.BoundedDiscrete(max = sliderMax)
    public long FIRE_DEPTH = 100;

    public boolean FIRE_ADJUSTMENTS = true;
}
