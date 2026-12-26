package io.github.lo3chan.doomgate.client.sound.sounds;

import net.minecraft.sounds.SoundEvent;
import io.github.lo3chan.doomgate.common.block_entities.stargate.AbstractStargateEntity;
import io.github.lo3chan.doomgate.common.config.ClientStargateConfig;
import io.github.lo3chan.doomgate.common.sgjourney.StargateConnection;

public class WormholeIdleSound extends StargateSound<AbstractStargateEntity<?>>
{
	private static final float VOLUME_MIN = 0.0F;
	private static final float VOLUME_MAX = 1.0F;
	
	public WormholeIdleSound(AbstractStargateEntity<?> stargate, SoundEvent soundEvent)
	{
		super(stargate, soundEvent);
		this.volume = VOLUME_MIN;
		this.looping = true;
	}

	@Override
	public void tick()
	{
		if(stargate.isConnected() && stargate.getKawooshTime() >= StargateConnection.KAWOOSH_DURATION)
			fadeIn();
		else
			fadeOut();
		
		if(getDistanceFromSource() > ClientStargateConfig.stargate_max_sound_distance.get())
			this.stopSound();
		
		super.tick();
	}
	
	private void fadeIn()
	{
		if(this.volume < VOLUME_MAX)
			this.volume += 0.05F;
	}
	
	private void fadeOut()
	{
		if(this.volume >= VOLUME_MIN)
			this.volume -= 0.05F;
	}
}
