package io.github.lo3chan.doomgate.client.widgets;

import net.minecraft.network.chat.Component;
import io.github.lo3chan.doomgate.StargateJourney;

public class TransceiverButton extends SGJourneyButton
{
	public TransceiverButton(int x, int y, Component component, Component tooltip, OnPress press)
	{
		super(StargateJourney.sgjourneyLocation("textures/gui/transceiver/transceiver_widgets.png"), x, y, 16, 10, component, tooltip, press);
	}

    public TransceiverButton(int x, int y, Component component, OnPress press)
	{
		this(x, y, component, component, press);
	}
}
