package io.github.lo3chan.doomgate.common.sgjourney.memory_entry;

import net.minecraft.ChatFormatting;
import net.minecraft.nbt.CompoundTag;
import io.github.lo3chan.doomgate.common.sgjourney.Address;
import io.github.lo3chan.doomgate.common.sgjourney.StargateConnection;

public class StargateConnectionEntry extends MemoryEntry<StargateConnection.Result> implements IAddressEntry<Address.Immutable>
{
	public static final String STARGATE_CONNECTION_RESULT = "stargate_connection_result";
	
	public StargateConnectionEntry(CompoundTag tag)
	{
		super(tag);
	}
	
	public StargateConnectionEntry(String name, long timeStamp, StargateConnection.Result entry)
	{
		super(name, timeStamp, Type.STARGATE_CONNECTION_RESULT, entry);
	}
	
	@Override
	protected void saveEntry(CompoundTag tag)
	{
		tag.put(STARGATE_CONNECTION_RESULT, entry.save());
	}
	
	@Override
	protected StargateConnection.Result loadEntry(CompoundTag tag)
	{
		StargateConnection.Result result = new StargateConnection.Result();
		result.load(tag.getCompound(STARGATE_CONNECTION_RESULT));
		return result;
	}
	
	@Override
	public ChatFormatting getChatFormatting()
	{
		return ChatFormatting.DARK_BLUE;
	}
	
	@Override
	public Address.Immutable getAddressEntry()
	{
		return entry.address();
	}
}
