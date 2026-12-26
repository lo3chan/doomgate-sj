package io.github.lo3chan.doomgate.client.screens.dhd;

import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import io.github.lo3chan.doomgate.StargateJourney;
import io.github.lo3chan.doomgate.client.widgets.dhd.ClassicDHDBigButton;
import io.github.lo3chan.doomgate.client.widgets.dhd.ClassicDHDSymbolButton;
import io.github.lo3chan.doomgate.client.widgets.dhd.GenericDHDSymbolButton;
import io.github.lo3chan.doomgate.common.menu.dhd.ClassicDHDMenu;

public class ClassicDHDScreen extends AbstractDHDScreen<ClassicDHDMenu>
{
	public ClassicDHDScreen(ClassicDHDMenu menu, Inventory playerInventory, Component title)
	{
		super(menu, playerInventory, title, StargateJourney.sgjourneyLocation("textures/gui/dhd/classic/classic_dhd_background.png"));
	}
	
	@Override
	public void init()
	{
		super.init();
		addRenderableWidget(new ClassicDHDBigButton.Dialing(leftPos + 69, topPos + 69, menu, button ->
		{
			engageStargate();
			onClose();
		}));
		
		GenericDHDSymbolButton.DefaultButton defaultButton;
		for(int i = 0; i < 39; i++)
		{
			defaultButton = GenericDHDSymbolButton.DefaultButton.values()[i];
			addRenderableWidget(new ClassicDHDSymbolButton.Dialing(leftPos, topPos, menu, width, height, i, ClassicDHDSymbolButton.CANON_SYMBOLS[i], defaultButton,
				button ->
				{
					encodeSymbol(((ClassicDHDSymbolButton.Dialing) button).getSymbol());
					if(!menu.getDHD().getAddress().canGrow())
						onClose();
				}));
		}
	}
}
