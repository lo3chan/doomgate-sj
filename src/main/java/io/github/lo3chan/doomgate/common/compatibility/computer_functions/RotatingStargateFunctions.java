package io.github.lo3chan.doomgate.common.compatibility.computer_functions;

import io.github.lo3chan.doomgate.common.block_entities.stargate.RotatingStargateEntity;
import io.github.lo3chan.doomgate.common.block_entities.tech_interface.AbstractInterfaceEntity;
import io.github.lo3chan.doomgate.common.sgjourney.RotationDirection;
import io.github.lo3chan.doomgate.common.sgjourney.StargateInfo;

public class RotatingStargateFunctions
{
	//============================================================================================
	//**************************************Basic Interface***************************************
	//============================================================================================
	
	public static int getCurrentSymbol(RotatingStargateEntity<?> stargate)
	{
		return stargate.getCurrentSymbol();
	}
	
	public static boolean isCurrentSymbol(RotatingStargateEntity<?> stargate, int symbol)
	{
		return stargate.isCurrentSymbol(symbol);
	}
	
	public static StargateInfo.Feedback encodeChevron(RotatingStargateEntity<?> stargate)
	{
		return stargate.encodeChevron().feedback();
	}
	
	public static int getRotation(RotatingStargateEntity<?> stargate)
	{
		return stargate.getRotation();
	}
	
	public static double getRotationDegrees(RotatingStargateEntity<?> stargate)
	{
		return stargate.getRotationDegrees();
	}
	
	public static StargateInfo.Feedback rotateClockwise(AbstractInterfaceEntity interfaceEntity, RotatingStargateEntity<?> stargate, int desiredSymbol)
	{
		// Should handle following exception
		/*if(desiredSymbol != -1 && stargate.isSymbolOutOfBounds(desiredSymbol))
			throw new LuaException("Symbol out of bounds <-1, " + (stargate.totalSymbols() - 1) + ">");*/
		
		interfaceEntity.setStargateRotationDirection(RotationDirection.CLOCKWISE);
		return stargate.startRotation(desiredSymbol, RotationDirection.CLOCKWISE).feedback();
	}
	
	public static StargateInfo.Feedback rotateAntiClockwise(AbstractInterfaceEntity interfaceEntity, RotatingStargateEntity<?> stargate, int desiredSymbol)
	{
		// Should handle following exception
		/*if(desiredSymbol != -1 && stargate.isSymbolOutOfBounds(desiredSymbol))
			throw new LuaException("Symbol out of bounds <-1, " + (stargate.totalSymbols() - 1) + ">");*/
		
		interfaceEntity.setStargateRotationDirection(RotationDirection.ANTICLOCKWISE);
		return stargate.startRotation(desiredSymbol, RotationDirection.ANTICLOCKWISE).feedback();
	}
	
	public static StargateInfo.Feedback endRotation(RotatingStargateEntity<?> stargate)
	{
		return stargate.endRotation(true).feedback();
	}
}
