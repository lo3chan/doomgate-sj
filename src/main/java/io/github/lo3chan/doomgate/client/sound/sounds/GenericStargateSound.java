package io.github.lo3chan.doomgate.client.sound.sounds;

import net.minecraft.sounds.SoundEvent;
import io.github.lo3chan.doomgate.common.block_entities.stargate.AbstractStargateEntity;

public class GenericStargateSound extends StargateSound<AbstractStargateEntity<?>>
{
	public GenericStargateSound(AbstractStargateEntity<?> stargate, SoundEvent soundEvent, float volume)
	{
		super(stargate, soundEvent);
		this.volume = volume;
	}
	
	@Override
	public boolean isLooping()
	{
		return false;
	}

	@Override
	public float getMaxVolume()
	{
		return this.volume;
	}
}
