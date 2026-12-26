package io.github.lo3chan.doomgate.client.render.entity;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import io.github.lo3chan.doomgate.StargateJourney;
import io.github.lo3chan.doomgate.client.Layers;
import io.github.lo3chan.doomgate.client.models.entity.AbydosLizardModel;
import io.github.lo3chan.doomgate.common.entities.AbydosLizard;

public class AbydosLizardRenderer extends MobRenderer<AbydosLizard, AbydosLizardModel>
{
	private static final ResourceLocation ABYDOS_LIZARD_LOCATION = StargateJourney.sgjourneyLocation("textures/entity/abydos_lizard.png");
	
	public AbydosLizardRenderer(EntityRendererProvider.Context context)
	{
		super(context, new AbydosLizardModel(context.bakeLayer(Layers.GOAULD)), 0.3F);
	}
	
	@Override
	protected float getFlipDegrees(AbydosLizard abydosLizard) {
		return 180.0F;
	}
	   
	@Override
	public ResourceLocation getTextureLocation(AbydosLizard abydosLizard)
	{
		return ABYDOS_LIZARD_LOCATION;
	}
}
