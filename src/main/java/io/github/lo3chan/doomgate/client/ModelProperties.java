package io.github.lo3chan.doomgate.client;

import net.minecraft.resources.ResourceKey;
import net.neoforged.neoforge.client.model.data.ModelProperty;
import io.github.lo3chan.doomgate.common.sgjourney.Address;
import io.github.lo3chan.doomgate.common.sgjourney.PointOfOrigin;
import io.github.lo3chan.doomgate.common.sgjourney.Symbols;

public class ModelProperties
{
	public static final ModelProperty<Integer> SYMBOL_INDEX_PROPERTY = new ModelProperty<>(index -> index >= -1);
	public static final ModelProperty<ResourceKey<Symbols>> SYMBOLS_PROPERTY = new ModelProperty<>();
	public static final ModelProperty<ResourceKey<PointOfOrigin>> POINT_OF_ORIGIN_PROPERTY = new ModelProperty<>();
	public static final ModelProperty<Address> ADDRESS_PROPERTY = new ModelProperty<>();
}
