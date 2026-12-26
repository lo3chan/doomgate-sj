package io.github.lo3chan.doomgate.common.sgjourney.stargate.classic;

import net.minecraft.server.MinecraftServer;
import io.github.lo3chan.doomgate.common.config.CommonStargateConfig;
import io.github.lo3chan.doomgate.common.sgjourney.StargateInfo;
import io.github.lo3chan.doomgate.common.sgjourney.stargate.SGJourneySpawnerStargate;
import io.github.lo3chan.doomgate.common.sgjourney.stargate.SpawnerStargate;
import io.github.lo3chan.doomgate.common.sgjourney.stargate.StargateType;

public class ClassicSpawnerStargate extends SGJourneySpawnerStargate implements SpawnerStargate
{
	public static final StargateInfo.ChevronLockSpeed CHEVRON_LOCK_SPEED = CommonStargateConfig.classic_chevron_lock_speed.get();
	
	public ClassicSpawnerStargate(StargateType<?> type, MinecraftServer server)
	{
		super(type, server);
	}
	
	@Override
	public StargateInfo.ChevronLockSpeed getChevronLockSpeed(boolean doKawoosh)
	{
		return doKawoosh ? CHEVRON_LOCK_SPEED : StargateInfo.ChevronLockSpeed.FAST;
	}
}
