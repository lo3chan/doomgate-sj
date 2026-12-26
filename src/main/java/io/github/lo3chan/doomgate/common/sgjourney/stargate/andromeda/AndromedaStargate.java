package io.github.lo3chan.doomgate.common.sgjourney.stargate.andromeda;

import net.minecraft.server.MinecraftServer;
import io.github.lo3chan.doomgate.common.config.CommonStargateConfig;
import io.github.lo3chan.doomgate.common.sgjourney.StargateInfo;
import io.github.lo3chan.doomgate.common.sgjourney.stargate.SGJourneyStargate;
import io.github.lo3chan.doomgate.common.sgjourney.stargate.StargateType;

public abstract class AndromedaStargate extends SGJourneyStargate
{
	public static final StargateInfo.ChevronLockSpeed CHEVRON_LOCK_SPEED = CommonStargateConfig.andromeda_chevron_lock_speed.get();
	
	public AndromedaStargate(StargateType<?> type, MinecraftServer server)
	{
		super(type, server);
	}
	
	
	
	@Override
	public StargateInfo.ChevronLockSpeed getChevronLockSpeed(boolean doKawoosh)
	{
		return doKawoosh ? CHEVRON_LOCK_SPEED : StargateInfo.ChevronLockSpeed.FAST;
	}
}
