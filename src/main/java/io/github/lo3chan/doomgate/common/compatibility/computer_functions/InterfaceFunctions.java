package io.github.lo3chan.doomgate.common.compatibility.computer_functions;

import io.github.lo3chan.doomgate.common.block_entities.tech_interface.AbstractInterfaceEntity;
import io.github.lo3chan.doomgate.common.sgjourney.Address;

import java.util.Map;

/**
 * Class with all functions that can be called on any of the Interface blocks
 */
public class InterfaceFunctions
{
	//============================================================================================
	//**************************************Basic Interface***************************************
	//============================================================================================
	
	public static long getEnergy(AbstractInterfaceEntity interfaceEntity)
	{
		return interfaceEntity.energyStorage.getTrueEnergyStored();
	}
	
	public static long getEnergyCapacity(AbstractInterfaceEntity interfaceEntity)
	{
		return interfaceEntity.energyStorage.getTrueMaxEnergyStored();
	}
	
	public static long getEnergyTarget(AbstractInterfaceEntity interfaceEntity)
	{
		return interfaceEntity.getEnergyTarget();
	}
	
	public static void setEnergyTarget(AbstractInterfaceEntity interfaceEntity, long energyTarget)
	{
		interfaceEntity.setEnergyTarget(energyTarget);
	}
	
	public static String addressToString(Map<Double, Double> addressTable)
	{
		return new Address.Immutable(addressTable).toString();
	}
}
