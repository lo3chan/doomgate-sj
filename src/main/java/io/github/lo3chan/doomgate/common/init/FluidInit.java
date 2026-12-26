package io.github.lo3chan.doomgate.common.init;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.material.Fluid;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;
import io.github.lo3chan.doomgate.StargateJourney;

// Port-2b: naquadah fluids removed (liquid/heavy liquid naquadah). Register kept empty.
public class FluidInit
{
	public static final DeferredRegister<Fluid> FLUIDS = DeferredRegister.create(Registries.FLUID, StargateJourney.MODID);

	public static void register(IEventBus eventBus)
	{
		FLUIDS.register(eventBus);
	}
}
