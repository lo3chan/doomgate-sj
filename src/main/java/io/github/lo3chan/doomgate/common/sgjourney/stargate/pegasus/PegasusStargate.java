package io.github.lo3chan.doomgate.common.sgjourney.stargate.pegasus;

import net.minecraft.server.MinecraftServer;
import io.github.lo3chan.doomgate.common.config.CommonStargateConfig;
import io.github.lo3chan.doomgate.common.sgjourney.StargateInfo;
import io.github.lo3chan.doomgate.common.sgjourney.stargate.SGJourneyStargate;
import io.github.lo3chan.doomgate.common.sgjourney.stargate.StargateType;

public abstract class PegasusStargate extends SGJourneyStargate
{
	public PegasusStargate(StargateType<?> type, MinecraftServer server)
	{
		super(type, server);
	}
	
	public static final StargateInfo.ChevronLockSpeed CHEVRON_LOCK_SPEED = CommonStargateConfig.pegasus_chevron_lock_speed.get();
	
	
	
	@Override
	public StargateInfo.ChevronLockSpeed getChevronLockSpeed(boolean doKawoosh)
	{
		return doKawoosh ? CHEVRON_LOCK_SPEED : StargateInfo.ChevronLockSpeed.FAST;
	}
}
