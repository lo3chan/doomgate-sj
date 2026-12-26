package io.github.lo3chan.doomgate.common.init;

import net.neoforged.neoforge.event.RegisterCommandsEvent;

public class MiscInit
{
	public static void registerCommands(RegisterCommandsEvent event)
	{
		CommandInit.register(event.getDispatcher());
	}
}
