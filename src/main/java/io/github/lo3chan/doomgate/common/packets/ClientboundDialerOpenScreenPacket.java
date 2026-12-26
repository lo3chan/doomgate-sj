package io.github.lo3chan.doomgate.common.packets;

import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.neoforged.neoforge.network.handling.IPayloadContext;
import io.github.lo3chan.doomgate.StargateJourney;
import io.github.lo3chan.doomgate.client.ClientAccess;
import io.github.lo3chan.doomgate.common.misc.StreamCodecHelper;

public record ClientboundDialerOpenScreenPacket() implements CustomPacketPayload
{
    public static final CustomPacketPayload.Type<ClientboundDialerOpenScreenPacket> TYPE =
            new CustomPacketPayload.Type<>(StargateJourney.sgjourneyLocation("s2c_dialer_open_screen"));
    
    public static final StreamCodec<ByteBuf, ClientboundDialerOpenScreenPacket> STREAM_CODEC = StreamCodecHelper.ofNothing(ClientboundDialerOpenScreenPacket::new);
    
    @Override
    public CustomPacketPayload.Type<? extends CustomPacketPayload> type()
    {
        return TYPE;
    }
    
    public static void handle(ClientboundDialerOpenScreenPacket packet, IPayloadContext ctx)
    {
        ctx.enqueueWork(() -> {
        	ClientAccess.updateDialer();
        });
    }
}


