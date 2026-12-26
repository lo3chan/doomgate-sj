package io.github.lo3chan.doomgate.common.world;

import java.util.Set;
import java.util.concurrent.CompletableFuture;

import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.DatapackBuiltinEntriesProvider;
import io.github.lo3chan.doomgate.StargateJourney;
import io.github.lo3chan.doomgate.common.init.FeatureInit;
import io.github.lo3chan.doomgate.common.init.PlacedFeatureInit;
import io.github.lo3chan.doomgate.common.init.StructurePlacementInit;

public class WorldGenProvider extends DatapackBuiltinEntriesProvider
{
	public static final RegistrySetBuilder BUILDER = new RegistrySetBuilder()
			.add(Registries.CONFIGURED_FEATURE, FeatureInit::bootstrap)
			.add(Registries.PLACED_FEATURE, PlacedFeatureInit::bootstrap);
	
	public WorldGenProvider(PackOutput output, CompletableFuture<Provider> registries)
	{
		super(output, registries, BUILDER, Set.of(StargateJourney.MODID));
	}
	
}
