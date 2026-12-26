package io.github.lo3chan.doomgate.common.init;

import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;
import io.github.lo3chan.doomgate.StargateJourney;
import io.github.lo3chan.doomgate.common.world.features.CrystalPatchFeature;
import io.github.lo3chan.doomgate.common.world.features.configuration.CrystalPatchConfiguration;

public class FeatureInit
{
	//============================================================================================
	//***************************************Basic Features***************************************
	//============================================================================================
	
    public static final DeferredRegister<Feature<?>> FEATURES = DeferredRegister.create(Registries.FEATURE, StargateJourney.MODID);
	
    
    
	public static final Feature<CrystalPatchConfiguration> CRYSTAL_PATCH_FEATURE = register("crystal_patch", new CrystalPatchFeature(CrystalPatchConfiguration.CODEC));
	
	
	
	private static <C extends FeatureConfiguration, F extends Feature<C>> F register(String name, F feature)
    {
		FEATURES.register(name, () -> feature);
        return feature;
    }
	
	public static void register(IEventBus eventBus)
	{
		FEATURES.register(eventBus);
	}
	
	//============================================================================================
	//****************************************Feature Keys****************************************
	//============================================================================================
	
	
    
    
	public static void bootstrap(BootstrapContext<ConfiguredFeature<?, ?>> context)
	{
	}
	
	
	
	public static ResourceKey<ConfiguredFeature<?, ?>> createKey(String name)
    {
        return ResourceKey.create(Registries.CONFIGURED_FEATURE, StargateJourney.sgjourneyLocation(name));
    }
	
	private static <FC extends FeatureConfiguration, F extends Feature<FC>> void register(BootstrapContext<ConfiguredFeature<?, ?>> context, ResourceKey<ConfiguredFeature<?, ?>> configuredFeatureKey, F feature, FC configuration)
    {
        context.register(configuredFeatureKey, new ConfiguredFeature<>(feature, configuration));
    }
}
