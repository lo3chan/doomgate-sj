package io.github.lo3chan.doomgate.client.widgets;

import net.minecraft.network.chat.Component;
import io.github.lo3chan.doomgate.StargateJourney;

public class DumpTankButton extends SGJourneyButton
{
	public DumpTankButton(int x, int y, OnPress press)
	{
		super(StargateJourney.sgjourneyLocation("textures/gui/widgets.png"), x, y, 10, 10, Component.empty(), Component.translatable("tooltip.doomgate.dump_tank"), press);
	}
}
