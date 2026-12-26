package io.github.lo3chan.doomgate.client.render.entity;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import io.github.lo3chan.doomgate.StargateJourney;
import io.github.lo3chan.doomgate.client.Layers;
import io.github.lo3chan.doomgate.client.models.entity.GoauldModel;
import io.github.lo3chan.doomgate.client.models.entity.MastadgeModel;
import io.github.lo3chan.doomgate.common.entities.Goauld;
import io.github.lo3chan.doomgate.common.entities.Mastadge;

public class MastadgeRenderer extends MobRenderer<Mastadge, MastadgeModel>
{
	private static final ResourceLocation MASTADGE_LOCATION = StargateJourney.sgjourneyLocation("textures/entity/mastadge.png");
	
	public MastadgeRenderer(EntityRendererProvider.Context context)
	{
		super(context, new MastadgeModel(context.bakeLayer(Layers.MASTADGE)), 0.3F);
	}
	
	@Override
	public ResourceLocation getTextureLocation(Mastadge mastadge)
	{
		return MASTADGE_LOCATION;
	}
}
