package io.github.lo3chan.doomgate.common.sgjourney.memory_entry;

import io.github.lo3chan.doomgate.common.sgjourney.TransporterID;

public interface ITransporterIDEntry<T extends TransporterID>
{
	T getTransporterIDEntry();
}
