package io.github.lo3chan.doomgate.common.entities;

import io.github.lo3chan.doomgate.common.sgjourney.factions.AbstractFaction;

import javax.annotation.Nullable;

public interface FactionMember
{
	void setFaction(AbstractFaction faction);
	
	@Nullable
	AbstractFaction getFaction();
}
