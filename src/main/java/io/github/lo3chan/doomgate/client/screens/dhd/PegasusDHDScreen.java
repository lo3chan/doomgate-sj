package io.github.lo3chan.doomgate.client.screens.dhd;

import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import io.github.lo3chan.doomgate.StargateJourney;
import io.github.lo3chan.doomgate.client.widgets.dhd.GenericDHDSymbolButton;
import io.github.lo3chan.doomgate.client.widgets.dhd.PegasusDHDBigButton;
import io.github.lo3chan.doomgate.client.widgets.dhd.PegasusDHDSymbolButton;
import io.github.lo3chan.doomgate.common.menu.dhd.PegasusDHDMenu;

public class PegasusDHDScreen extends AbstractDHDScreen<PegasusDHDMenu>
{
	public PegasusDHDScreen(PegasusDHDMenu pMenu, Inventory pPlayerInventory, Component pTitle)
	{
		super(pMenu, pPlayerInventory, pTitle, StargateJourney.sgjourneyLocation("textures/gui/dhd/pegasus/pegasus_dhd_background.png"));
	}
	
	@Override
	public void init()
	{
		super.init();
		addRenderableWidget(new PegasusDHDBigButton.Dialing(leftPos + 69, topPos + 69, menu, button ->
		{
			engageStargate();
			onClose();
		}));
		
		GenericDHDSymbolButton.DefaultButton defaultButton;
		for(int i = 0; i < 39; i++)
		{
			defaultButton = GenericDHDSymbolButton.DefaultButton.values()[i];
			addRenderableWidget(new PegasusDHDSymbolButton.Dialing(leftPos, topPos, menu, width, height, i, PegasusDHDSymbolButton.CANON_SYMBOLS[i], defaultButton,
				button ->
				{
					encodeSymbol(((PegasusDHDSymbolButton.Dialing) button).getSymbol());
					if(!menu.getDHD().getAddress().canGrow())
						onClose();
				}));
		}
	}
}
