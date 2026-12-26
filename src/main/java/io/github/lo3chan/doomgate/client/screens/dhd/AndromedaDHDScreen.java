package io.github.lo3chan.doomgate.client.screens.dhd;

import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import io.github.lo3chan.doomgate.StargateJourney;
import io.github.lo3chan.doomgate.client.widgets.dhd.AndromedaDHDBigButton;
import io.github.lo3chan.doomgate.client.widgets.dhd.AndromedaDHDSymbolButton;
import io.github.lo3chan.doomgate.common.menu.dhd.AndromedaDHDMenu;

public class AndromedaDHDScreen extends AbstractDHDScreen<AndromedaDHDMenu>
{
	public AndromedaDHDScreen(AndromedaDHDMenu menu, Inventory playerInventory, Component title)
	{
		super(menu, playerInventory, title, StargateJourney.sgjourneyLocation("textures/gui/dhd/andromeda/andromeda_dhd_background.png"));
	}
	
	@Override
	public void init()
	{
		super.init();
		addRenderableWidget(new AndromedaDHDBigButton.Dialing(leftPos + 69, topPos + 69, menu, button ->
		{
			engageStargate();
			onClose();
		}));
		
		AndromedaDHDSymbolButton.AndromedaButton defaultButton;
		for(int i = 0; i < 42; i++)
		{
			defaultButton = AndromedaDHDSymbolButton.AndromedaButton.values()[i];
			addRenderableWidget(new AndromedaDHDSymbolButton.Dialing(leftPos, topPos, menu, width, height, i, AndromedaDHDSymbolButton.CANON_SYMBOLS[i], defaultButton,
				button ->
				{
					encodeSymbol(((AndromedaDHDSymbolButton.Dialing) button).getSymbol());
					if(!menu.getDHD().getAddress().canGrow())
						onClose();
				}));
		}
	}
}
