package io.github.lo3chan.doomgate.client.render.entity;

import net.minecraft.client.renderer.entity.ArrowRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import io.github.lo3chan.doomgate.StargateJourney;
import io.github.lo3chan.doomgate.common.entities.TriniumArrow;

public class TriniumArrowRenderer extends ArrowRenderer<TriniumArrow>
{
	private static final ResourceLocation TEXTURE_LOCATION = StargateJourney.sgjourneyLocation("textures/entity/trinium_arrow.png");
	
	public TriniumArrowRenderer(EntityRendererProvider.Context context)
	{
		super(context);
	}
	
	@Override
	public ResourceLocation getTextureLocation(TriniumArrow triniumArrow)
	{
		return TEXTURE_LOCATION;
	}
}
