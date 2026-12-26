package io.github.lo3chan.doomgate.client;

import net.minecraft.client.model.geom.ModelLayerLocation;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import io.github.lo3chan.doomgate.StargateJourney;
import io.github.lo3chan.doomgate.client.models.block_entity.TransportRingModel;

public class Layers
{
	// Transport Rings
	public static final ModelLayerLocation TRANSPORT_RING_LAYER = new ModelLayerLocation(StargateJourney.sgjourneyLocation("transport_ring"), "main");
	
	public static void registerLayers(EntityRenderersEvent.RegisterLayerDefinitions event)
	{
		// Transport Rings
		event.registerLayerDefinition(TRANSPORT_RING_LAYER, TransportRingModel::createRingLayer);
		
	}

}
