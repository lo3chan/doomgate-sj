package io.github.lo3chan.doomgate.common.sgjourney.transporter.transport_rings.goauld;

import net.minecraft.server.MinecraftServer;
import io.github.lo3chan.doomgate.common.sgjourney.transporter.transport_rings.SGJourneyTransportRings;
import io.github.lo3chan.doomgate.common.sgjourney.transporter.TransporterType;

public abstract class GoauldTransportRings extends SGJourneyTransportRings
{
	public GoauldTransportRings(TransporterType<?> type, MinecraftServer server)
	{
		super(type, server);
	}
}
