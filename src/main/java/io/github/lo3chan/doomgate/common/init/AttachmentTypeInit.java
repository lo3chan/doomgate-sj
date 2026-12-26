package io.github.lo3chan.doomgate.common.init;

import com.mojang.serialization.Codec;
import net.minecraft.nbt.CompoundTag;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.attachment.AttachmentType;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;
import io.github.lo3chan.doomgate.StargateJourney;
import io.github.lo3chan.doomgate.common.capabilities.AncientGene;

import java.util.Objects;

public class AttachmentTypeInit
{
	public static final DeferredRegister<AttachmentType<?>> ATTACHMENT_TYPES = DeferredRegister.create(NeoForgeRegistries.Keys.ATTACHMENT_TYPES, StargateJourney.MODID);
	
	public static final DeferredHolder<AttachmentType<?>, AttachmentType<AncientGene.ATAGene>> ATA_GENE = ATTACHMENT_TYPES.register("ata_gene", () -> AttachmentType.builder(() -> AncientGene.ATAGene.UNDECIDED)
			.serialize(AncientGene.CODEC, ancientGene -> ancientGene != AncientGene.ATAGene.UNDECIDED)
			.copyHandler((ancientGene, holder, provider) -> ancientGene == AncientGene.ATAGene.UNDECIDED ? null : ancientGene)
			.build());
	
	public static void register(IEventBus eventBus)
	{
		ATTACHMENT_TYPES.register(eventBus);
	}
}
