package io.github.lo3chan.doomgate.client.widgets;

import net.minecraft.network.chat.Component;
import io.github.lo3chan.doomgate.StargateJourney;

public class TransceiverLargeButton extends SGJourneyButton
{
	public TransceiverLargeButton(int x, int y, Component component, Component tooltip, OnPress press)
	{
		super(StargateJourney.sgjourneyLocation("textures/gui/transceiver/transceiver_widgets.png"), x, y, 20, 20, 16, 0, component, tooltip, press);
	}
}
