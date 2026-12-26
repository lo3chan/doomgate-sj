package io.github.lo3chan.doomgate.common.items;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.item.ArrowItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import io.github.lo3chan.doomgate.common.entities.TriniumArrow;
import org.jetbrains.annotations.NotNull;

import javax.annotation.Nullable;

public class TriniumArrowItem extends ArrowItem
{
	public TriniumArrowItem(Properties properties)
	{
		super(properties);
	}
	
	@Override
	public @NotNull AbstractArrow createArrow(Level level, ItemStack ammo, LivingEntity owner, @Nullable ItemStack weapon)
	{
		return new TriniumArrow(level, owner, ammo.copyWithCount(1), weapon);
	}
}
