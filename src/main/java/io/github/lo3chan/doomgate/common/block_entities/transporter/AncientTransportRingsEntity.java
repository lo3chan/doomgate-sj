package io.github.lo3chan.doomgate.common.block_entities.transporter;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.state.BlockState;
import io.github.lo3chan.doomgate.common.config.CommonTransporterConfig;
import io.github.lo3chan.doomgate.common.config.SyncedConfig;
import io.github.lo3chan.doomgate.common.init.BlockEntityInit;
import io.github.lo3chan.doomgate.common.init.TransporterInit;
import io.github.lo3chan.doomgate.common.sgjourney.transporter.transport_rings.ancient.AncientBlockEntityTransportRings;

public class AncientTransportRingsEntity extends AbstractTransportRingsEntity<AncientBlockEntityTransportRings>
{
	public AncientTransportRingsEntity(BlockPos pos, BlockState state)
	{
		super(BlockEntityInit.ANCIENT_TRANSPORT_RINGS.get(), TransporterInit.ANCIENT_TRANSPORT_RINGS.get(), pos, state, 0);
	}
	
	@Override
	public long getEnergyCapacity()
	{
		return SyncedConfig.ancient_transport_rings_energy_capacity.get();
	}
	
	@Override
	public long getMaxEnergyReceive()
	{
		return CommonTransporterConfig.ancient_transport_rings_max_energy_receive.get();
	}
}
