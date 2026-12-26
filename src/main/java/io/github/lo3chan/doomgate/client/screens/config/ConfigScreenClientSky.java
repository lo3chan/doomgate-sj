package io.github.lo3chan.doomgate.client.screens.config;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import io.github.lo3chan.doomgate.client.screens.config.ConfigList.BooleanConfigEntry;
import io.github.lo3chan.doomgate.common.config.ClientSkyConfig;

public class ConfigScreenClientSky extends Screen
{
	private final Screen parentScreen;
	
	private static final int BACK_BUTTON_WIDTH = 200;
    private static final int BACK_BUTTON_HEIGHT = 20;
    private static final int BACK_BUTTON_TOP_OFFSET = 26;
    
    private static final int OPTIONS_LIST_TOP_HEIGHT = 24;
    private static final int OPTIONS_LIST_BOTTOM_OFFSET = 32;
    private static final int OPTIONS_LIST_ITEM_HEIGHT = 25;

	
	protected ConfigScreenClientSky(Screen parentScreen)
	{
		super(Component.translatable("gui.doomgate.config_sky"));
		this.parentScreen = parentScreen;
	}

	
	@Override
    public void init()
    {
		super.init();
		
		ConfigList configList = new ConfigList(minecraft, this.width,
				this.height - OPTIONS_LIST_TOP_HEIGHT - OPTIONS_LIST_BOTTOM_OFFSET, OPTIONS_LIST_TOP_HEIGHT, OPTIONS_LIST_ITEM_HEIGHT);
		configList.add(new BooleanConfigEntry(Component.translatable("gui.doomgate.custom_abydos_sky"), this.width, ClientSkyConfig.custom_abydos_sky));
		configList.add(new BooleanConfigEntry(Component.translatable("gui.doomgate.custom_chulak_sky"), this.width, ClientSkyConfig.custom_chulak_sky));
		configList.add(new BooleanConfigEntry(Component.translatable("gui.doomgate.custom_unitas_sky"), this.width, ClientSkyConfig.custom_unitas_sky));
		configList.add(new BooleanConfigEntry(Component.translatable("gui.doomgate.custom_rima_sky"), this.width, ClientSkyConfig.custom_rima_sky));
		configList.add(new BooleanConfigEntry(Component.translatable("gui.doomgate.custom_tollan_sky"), this.width, ClientSkyConfig.custom_tollan_sky));
		configList.add(new BooleanConfigEntry(Component.translatable("gui.doomgate.custom_cavum_tenebrae_sky"), this.width, ClientSkyConfig.custom_cavum_tenebrae_sky));
		
		configList.add(new BooleanConfigEntry(Component.translatable("gui.doomgate.custom_lantea_sky"), this.width, ClientSkyConfig.custom_lantea_sky));
		configList.add(new BooleanConfigEntry(Component.translatable("gui.doomgate.custom_athos_sky"), this.width, ClientSkyConfig.custom_athos_sky));
		
		configList.add(new BooleanConfigEntry(Component.translatable("gui.doomgate.custom_destiny_sky"), this.width, ClientSkyConfig.custom_destiny_sky));
		
		this.addRenderableWidget(configList);

		this.addRenderableWidget(Button.builder(CommonComponents.GUI_BACK, 
				(button) -> this.minecraft.setScreen(this.parentScreen))
				.bounds((this.width - BACK_BUTTON_WIDTH) / 2, this.height - BACK_BUTTON_TOP_OFFSET, BACK_BUTTON_WIDTH, BACK_BUTTON_HEIGHT).build());
    }
	
	@Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick)
    {
		super.render(graphics, mouseX, mouseY, partialTick);
        graphics.drawCenteredString(this.font, this.title, this.width / 2, 8, 16777215);
    }
	
}
