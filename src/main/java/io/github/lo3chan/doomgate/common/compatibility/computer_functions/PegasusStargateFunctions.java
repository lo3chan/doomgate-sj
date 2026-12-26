package io.github.lo3chan.doomgate.common.compatibility.computer_functions;

import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import io.github.lo3chan.doomgate.common.block_entities.stargate.PegasusStargateEntity;
import io.github.lo3chan.doomgate.common.misc.Conversion;
import io.github.lo3chan.doomgate.common.sgjourney.PointOfOrigin;
import io.github.lo3chan.doomgate.common.sgjourney.Symbols;

public class PegasusStargateFunctions
{
	//============================================================================================
	//*********************************Advanced Crystal Interface*********************************
	//============================================================================================
	
	public static boolean dynamicSymbols(PegasusStargateEntity stargate, boolean dynamicSymbols)
	{
		return stargate.dynamicSymbols(dynamicSymbols);
	}
	
	public static boolean overrideSymbols(PegasusStargateEntity stargate, String symbolString)
	{
		ResourceKey<Symbols> symbols = Conversion.stringToSymbols(symbolString);
		if(symbols != null)
			return stargate.overrideSymbols(symbols);
		
		return false;
	}
	
	public static boolean overridePointOfOrigin(PegasusStargateEntity stargate, String pointOfOriginString)
	{
		ResourceKey<PointOfOrigin> pointOfOrigin = Conversion.stringToPointOfOrigin(pointOfOriginString);
		if(pointOfOrigin != null)
			return stargate.overridePointOfOrigin(pointOfOrigin);
		
		return false;
	}
}
