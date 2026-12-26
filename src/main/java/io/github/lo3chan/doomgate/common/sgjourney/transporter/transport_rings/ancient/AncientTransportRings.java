package io.github.lo3chan.doomgate.common.sgjourney.transporter.transport_rings.ancient;

import net.minecraft.server.MinecraftServer;
import io.github.lo3chan.doomgate.common.sgjourney.transporter.transport_rings.SGJourneyTransportRings;
import io.github.lo3chan.doomgate.common.sgjourney.transporter.TransporterType;

public abstract class AncientTransportRings extends SGJourneyTransportRings
{
	public AncientTransportRings(TransporterType<?> type, MinecraftServer server)
	{
		super(type, server);
	}
}
