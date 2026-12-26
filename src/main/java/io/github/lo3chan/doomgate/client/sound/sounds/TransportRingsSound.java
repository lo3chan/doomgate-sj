package io.github.lo3chan.doomgate.client.sound.sounds;

import net.minecraft.sounds.SoundEvent;
import io.github.lo3chan.doomgate.common.block_entities.transporter.AbstractTransportRingsEntity;

public class TransportRingsSound extends TransporterSound<AbstractTransportRingsEntity<?>>
{
	public TransportRingsSound(AbstractTransportRingsEntity<?> transporter, SoundEvent soundEvent, float volume)
	{
		super(transporter, soundEvent);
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
