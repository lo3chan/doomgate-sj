package io.github.lo3chan.doomgate.common.compatibility.cctweaked;

import io.github.lo3chan.doomgate.common.block_entities.tech_interface.AbstractInterfaceEntity;
import io.github.lo3chan.doomgate.common.compatibility.cctweaked.peripherals.InterfacePeripheral;

public class SGJourneyPeripheralWrapper<T extends InterfacePeripheral>
{
	protected T peripheral;
	protected AbstractInterfaceEntity.InterfaceType type;
	
	public SGJourneyPeripheralWrapper(T peripheral, AbstractInterfaceEntity.InterfaceType type)
	{
		this.peripheral = peripheral;
		this.type = type;
	}
	
	public T getPeripheral()
	{
		return this.peripheral;
	}
	
	public AbstractInterfaceEntity.InterfaceType getType()
	{
		return this.type;
	}
}
