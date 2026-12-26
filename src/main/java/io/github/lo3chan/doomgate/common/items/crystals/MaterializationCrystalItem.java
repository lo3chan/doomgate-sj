package io.github.lo3chan.doomgate.common.items.crystals;

import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import io.github.lo3chan.doomgate.common.misc.ComponentHelper;

import java.util.List;

public class MaterializationCrystalItem extends AbstractCrystalItem
{
	//TODO Free absolute range increase
	
	public MaterializationCrystalItem(Properties properties)
	{
		super(properties);
	}
	
	@Override
	public final CrystalCache.Type getType()
	{
		return CrystalCache.Type.MATERIALIZATION;
	}

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltipComponents, TooltipFlag tooltipFlag)
    {
        tooltipComponents.add(ComponentHelper.description("tooltip.doomgate.materialization_crystal.description"));

        super.appendHoverText(stack, context, tooltipComponents, tooltipFlag);
    }
    
    public static class Advanced extends MaterializationCrystalItem
    {
    	public Advanced(Properties properties)
		{
			super(properties);
		}
		
		@Override
		public boolean isAdvanced()
		{
			return true;
		}
    }
}
