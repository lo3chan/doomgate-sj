package io.github.lo3chan.doomgate.client.render;

import net.minecraft.client.model.HumanoidModel;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.client.extensions.common.IClientItemExtensions;
import io.github.lo3chan.doomgate.client.models.entity.JackalArmorModel;
import org.jetbrains.annotations.NotNull;

public class JackalArmorRenderProperties implements IClientItemExtensions
{
	public static final JackalArmorRenderProperties INSTANCE = new JackalArmorRenderProperties();
	
	@Override
	public @NotNull HumanoidModel<?> getHumanoidArmorModel(LivingEntity entityLiving, ItemStack itemStack, EquipmentSlot armorSlot, HumanoidModel<?> defaultModel)
	{
		return JackalArmorModel.INSTANCE;
	}
}
