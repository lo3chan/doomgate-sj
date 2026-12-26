package io.github.lo3chan.doomgate.common.init;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.EntityType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;
import io.github.lo3chan.doomgate.StargateJourney;

// Port-2b: all 7 SJ entity types removed (2 projectiles + 5 mobs). Register kept empty.
public class EntityInit
{
	public static final DeferredRegister<EntityType<?>> ENTITIES = DeferredRegister.create(Registries.ENTITY_TYPE, StargateJourney.MODID);

	public static void register(IEventBus eventBus)
	{
		ENTITIES.register(eventBus);
	}
}
