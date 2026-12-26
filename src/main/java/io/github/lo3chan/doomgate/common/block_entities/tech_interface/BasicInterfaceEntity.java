package io.github.lo3chan.doomgate.common.block_entities.tech_interface;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import io.github.lo3chan.doomgate.common.config.CommonInterfaceConfig;
import io.github.lo3chan.doomgate.common.init.BlockEntityInit;

public class BasicInterfaceEntity extends AbstractInterfaceEntity
{
	public BasicInterfaceEntity(BlockPos pos, BlockState state)
	{
		super(BlockEntityInit.BASIC_INTERFACE.get(), pos, state, InterfaceType.BASIC);
	}
	
	protected BasicInterfaceEntity(BlockEntityType<?> type, BlockPos pos, BlockState state)
	{
		super(type, pos, state, InterfaceType.BASIC);
	}
	
	//============================================================================================
	//*******************************************Energy*******************************************
	//============================================================================================
	
	@Override
	public long getEnergyCapacity()
	{
		return CommonInterfaceConfig.basic_interface_capacity.get();
	}

	@Override
	public long getMaxEnergyReceive()
	{
		return CommonInterfaceConfig.basic_interface_max_transfer.get();
	}

	@Override
	public long getMaxEnergyExtract()
	{
		return 0;
	}
	
	@Override
	public long getMaxEnergyDeplete()
	{
		return CommonInterfaceConfig.basic_interface_max_transfer.get();
	}
}
