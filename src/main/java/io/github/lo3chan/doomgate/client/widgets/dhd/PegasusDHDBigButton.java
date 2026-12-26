package io.github.lo3chan.doomgate.client.widgets.dhd;

import io.github.lo3chan.doomgate.StargateJourney;
import io.github.lo3chan.doomgate.common.menu.dhd.IDHDMenu;
import io.github.lo3chan.doomgate.common.menu.dhd.PegasusDHDMenu;

public abstract class PegasusDHDBigButton<M extends IDHDMenu> extends DHDBigButton<M>
{
	public PegasusDHDBigButton(int x, int y, M menu, OnPress press)
	{
		super(x, y, menu, press, StargateJourney.sgjourneyLocation("textures/gui/dhd/pegasus/pegasus_dhd_big_blue_button.png"));
	}
	
	
	
	public static class Dialing extends PegasusDHDBigButton<PegasusDHDMenu>
	{
		public Dialing(int x, int y, PegasusDHDMenu menu, OnPress press)
		{
			super(x, y, menu, press);
		}
	}
}
