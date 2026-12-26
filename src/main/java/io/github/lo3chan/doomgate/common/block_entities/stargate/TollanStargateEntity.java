package io.github.lo3chan.doomgate.common.block_entities.stargate;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import io.github.lo3chan.doomgate.StargateJourney;
import io.github.lo3chan.doomgate.common.compatibility.cctweaked.CCTweakedCompatibility;
import io.github.lo3chan.doomgate.common.compatibility.cctweaked.SGJourneyPeripheralWrapper;
import io.github.lo3chan.doomgate.common.compatibility.cctweaked.peripherals.StargatePeripheral;
import io.github.lo3chan.doomgate.common.config.CommonStargateConfig;
import io.github.lo3chan.doomgate.common.data.StargateNetwork;
import io.github.lo3chan.doomgate.common.init.BlockEntityInit;
import io.github.lo3chan.doomgate.common.init.StargateInit;
import io.github.lo3chan.doomgate.common.sgjourney.StargateInfo.ChevronLockSpeed;
import io.github.lo3chan.doomgate.common.sgjourney.stargate.tollan.TollanBlockEntityStargate;
import io.github.lo3chan.doomgate.common.sgjourney.stargate.tollan.TollanStargate;

import javax.annotation.Nullable;

public class TollanStargateEntity extends AbstractStargateEntity<TollanBlockEntityStargate>
{
	public static final int TOTAL_SYMBOLS = 48;
	
	public static final float TOLLAN_THICKNESS = 5.0F;
	public static final float VERTICAL_CENTER_TOLLAN_HEIGHT = 0F;
	public static final float HORIZONTAL_CENTER_TOLLAN_HEIGHT = (TOLLAN_THICKNESS / 2) / 16;
	
	public TollanStargateEntity(BlockPos pos, BlockState state)
	{
		super(BlockEntityInit.TOLLAN_STARGATE.get(), StargateInit.TOLLAN.get(), StargateJourney.sgjourneyLocation("tollan"), pos, state,
				TOTAL_SYMBOLS, 2, VERTICAL_CENTER_TOLLAN_HEIGHT, HORIZONTAL_CENTER_TOLLAN_HEIGHT);
	}

	@Override
	protected int getMaxObstructiveBlocks()
	{
		return CommonStargateConfig.max_obstructive_blocks_tollan.get();
	}

	@Override
	public void playRotationSound() {}

	@Override
	public void stopRotationSound() {}

	@Override
	public ChevronLockSpeed getChevronLockSpeed(boolean doKawoosh)
	{
		return doKawoosh ? TollanStargate.CHEVRON_LOCK_SPEED : ChevronLockSpeed.FAST;
	}

	@Override
	public void registerInterfaceMethods(SGJourneyPeripheralWrapper<StargatePeripheral> wrapper)
	{
		CCTweakedCompatibility.Stargate.registerTollanStargateMethods(wrapper);
	}
	
	@Override
	@Nullable
	protected TollanBlockEntityStargate fetchStargate()
	{
		if(level.isClientSide())
			return new TollanBlockEntityStargate(getStargateType(), level.getServer(), this);
		
		TollanBlockEntityStargate stargate = StargateNetwork.get(level).getStargate(TollanBlockEntityStargate.class, this.id9ChevronAddress);
		if(stargate != null)
			setupAutoCache(stargate.controllerCache());
		
		return stargate;
	}
	
	public static void tick(Level level, BlockPos pos, BlockState state, TollanStargateEntity stargate)
	{
		AbstractStargateEntity.tick(level, pos, state, stargate);
		
		if(!level.isClientSide())
		{
			TollanBlockEntityStargate blockEntityStargate = stargate.getStargate();
			if(blockEntityStargate != null)
				blockEntityStargate.tick(stargate);
		}
	}
}
