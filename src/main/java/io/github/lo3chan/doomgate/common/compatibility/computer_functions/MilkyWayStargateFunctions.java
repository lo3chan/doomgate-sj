package io.github.lo3chan.doomgate.common.compatibility.computer_functions;

import io.github.lo3chan.doomgate.common.block_entities.stargate.MilkyWayStargateEntity;
import io.github.lo3chan.doomgate.common.sgjourney.StargateInfo;

public class MilkyWayStargateFunctions
{
	//============================================================================================
	//**************************************Basic Interface***************************************
	//============================================================================================
	
	// rotateClockwise()
	// Should handle following exceptions
	/*if(stargate.isChevronOpen())
			throw new LuaException("Can't rotate while chevron is open");
	else if(desiredSymbol != -1 && stargate.isSymbolOutOfBounds(desiredSymbol))
		throw new LuaException("Symbol out of bounds <-1, " + (stargate.totalSymbols() - 1) + ">");*/
	
	// rotateCounterClockwise()
	// Should handle following exceptions
	/*if(stargate.isChevronOpen())
			throw new LuaException("Can't rotate while chevron is open");
	else if(desiredSymbol != -1 && stargate.isSymbolOutOfBounds(desiredSymbol))
		throw new LuaException("Symbol out of bounds <-1, " + (stargate.totalSymbols() - 1) + ">");*/
	
	public static StargateInfo.Feedback openChevron(MilkyWayStargateEntity stargate)
	{
		return stargate.openChevron().feedback();
	}
	
	public static StargateInfo.Feedback closeChevron(MilkyWayStargateEntity stargate)
	{
		return stargate.closeChevron().feedback();
	}
	
	public static boolean isChevronOpen(MilkyWayStargateEntity stargate)
	{
		return stargate.isChevronOpen();
	}
}
