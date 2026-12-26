package io.github.lo3chan.doomgate.client.models.entity;

import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelPart;
import io.github.lo3chan.doomgate.common.entities.Anthropoid;

public class AnthropoidModel<T extends Anthropoid> extends HumanoidModel<T>
{
	public AnthropoidModel(ModelPart root)
	{
		super(root);
	}
}
