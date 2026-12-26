package io.github.lo3chan.doomgate.common.sgjourney.dhd;

import io.github.lo3chan.doomgate.common.misc.AutoCache;
import io.github.lo3chan.doomgate.api.dhd.DHD;
import io.github.lo3chan.doomgate.api.stargate.DHDControlledStargate;

public abstract class SGJourneyDHD implements DHD
{
	public final AutoCache.Receiver<DHD, DHDControlledStargate> stargateCache = new AutoCache.Receiver<>(this);
	
	@Override
	public AutoCache.Receiver<DHD, DHDControlledStargate> receiverCache()
	{
		return stargateCache;
	}
}
