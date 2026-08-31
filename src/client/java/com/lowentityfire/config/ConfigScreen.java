package com.lowentityfire.config;

import com.mojang.serialization.Codec;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.Minecraft;
import net.minecraft.client.OptionInstance;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.options.OptionsSubScreen;
import net.minecraft.network.chat.Component;

import static net.minecraft.client.Options.genericValueLabel;

// config screen mostly taken from legoraft's simple armor hud
@Environment(EnvType.CLIENT)
public class ConfigScreen extends OptionsSubScreen {
    private final Screen parent;

    public ConfigScreen(Screen parent) {
        super(parent, Minecraft.getInstance().options, Component.translatable("config.title"));
        this.parent = parent;
    }

    @Override
    protected void addOptions() {
        assert this.list != null;

        // fire height slider, ripped from actual options code
        OptionInstance<Integer> heightSlider = new OptionInstance<>(
                "config.height",
                OptionInstance.noTooltip(),
                (caption, value) -> genericValueLabel(caption, Component.translatable("config.height.title", value)),
                new OptionInstance.IntRange(0, 100).xmap(value -> value, value -> value, true),
                Codec.intRange(0, 100),
                Config.HEIGHT,
                value -> Config.HEIGHT = value
        );

        this.list.addSmall(
                OptionInstance.createBoolean("config.enabled", Config.ENABLED, v -> Config.ENABLED = v),
                heightSlider
        );
    }

    @Override
    public void onClose() {
        Config.save();
        this.minecraft.setScreenAndShow(this.parent);
    }
}
