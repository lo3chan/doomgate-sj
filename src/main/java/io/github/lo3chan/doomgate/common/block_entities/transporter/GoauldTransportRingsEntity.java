package io.github.lo3chan.doomgate.common.block_entities.transporter;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.state.BlockState;
import io.github.lo3chan.doomgate.common.config.CommonTransporterConfig;
import io.github.lo3chan.doomgate.common.config.SyncedConfig;
import io.github.lo3chan.doomgate.common.init.BlockEntityInit;
import io.github.lo3chan.doomgate.common.init.TransporterInit;
import io.github.lo3chan.doomgate.common.sgjourney.transporter.transport_rings.goauld.GoauldBlockEntityTransportRings;

public class GoauldTransportRingsEntity extends AbstractTransportRingsEntity<GoauldBlockEntityTransportRings>
{
	public GoauldTransportRingsEntity(BlockPos pos, BlockState state)
	{
		super(BlockEntityInit.GOAULD_TRANSPORT_RINGS.get(), TransporterInit.GOAULD_TRANSPORT_RINGS.get(), pos, state, 1);
	}
	
	@Override
	public long getEnergyCapacity()
	{
		return SyncedConfig.goauld_transport_rings_energy_capacity.get();
	}
	
	@Override
	public long getMaxEnergyReceive()
	{
		return CommonTransporterConfig.goauld_transport_rings_max_energy_receive.get();
	}
}
