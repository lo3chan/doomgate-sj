package io.github.lo3chan.doomgate.common.blocks;

import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import io.github.lo3chan.doomgate.common.sgjourney.Address;
import io.github.lo3chan.doomgate.common.sgjourney.PointOfOrigin;
import io.github.lo3chan.doomgate.common.sgjourney.Symbols;

import javax.annotation.Nullable;

public interface SpecialSymbolBlock
{
	@Nullable
	default ResourceKey<PointOfOrigin> getPointOfOrigin(Level level, BlockPos pos, BlockState state)
	{
		return null;
	}
	
	@Nullable
	default ResourceKey<Symbols> getSymbols(Level level, BlockPos pos, BlockState state)
	{
		return null;
	}
	
	@Nullable
	default Address getAddress(Level level, BlockPos pos, BlockState state)
	{
		return null;
	}
}
