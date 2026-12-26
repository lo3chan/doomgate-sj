package io.github.lo3chan.doomgate.common.init;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import io.github.lo3chan.doomgate.StargateJourney;
import io.github.lo3chan.doomgate.common.block_entities.CartoucheBlockEntity;
import io.github.lo3chan.doomgate.common.block_entities.SymbolBlockEntity;
import io.github.lo3chan.doomgate.common.block_entities.dhd.*;
import io.github.lo3chan.doomgate.common.block_entities.stargate.*;
import io.github.lo3chan.doomgate.common.block_entities.tech.*;
import io.github.lo3chan.doomgate.common.block_entities.tech_interface.AdvancedCrystalInterfaceEntity;
import io.github.lo3chan.doomgate.common.block_entities.tech_interface.BasicInterfaceEntity;
import io.github.lo3chan.doomgate.common.block_entities.tech_interface.CrystalInterfaceEntity;
import io.github.lo3chan.doomgate.common.block_entities.transporter.AncientTransportRingsEntity;
import io.github.lo3chan.doomgate.common.block_entities.transporter.GoauldTransportRingsEntity;
import io.github.lo3chan.doomgate.common.block_entities.transporter_controller.GoauldRingPanelEntity;

public class BlockEntityInit
{
	public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES = DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, StargateJourney.MODID);
	
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<UniverseStargateEntity>> UNIVERSE_STARGATE = BLOCK_ENTITIES.register("universe_stargate",
            () -> BlockEntityType.Builder.of(UniverseStargateEntity::new, BlockInit.UNIVERSE_STARGATE.get()).build(null));
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<UniverseDHDEntity>> UNIVERSE_DHD = BLOCK_ENTITIES.register("universe_dhd",
		() -> BlockEntityType.Builder.of(UniverseDHDEntity::new, BlockInit.UNIVERSE_DHD.get()).build(null));
	
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<MilkyWayStargateEntity>> MILKY_WAY_STARGATE = BLOCK_ENTITIES.register("milky_way_stargate",
            () -> BlockEntityType.Builder.of(MilkyWayStargateEntity::new, BlockInit.MILKY_WAY_STARGATE.get()).build(null));
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<MilkyWayDHDEntity>> MILKY_WAY_DHD = BLOCK_ENTITIES.register("milky_way_dhd",
            () -> BlockEntityType.Builder.of(MilkyWayDHDEntity::new, BlockInit.MILKY_WAY_DHD.get()).build(null));
	
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PegasusStargateEntity>> PEGASUS_STARGATE = BLOCK_ENTITIES.register("pegasus_stargate",
            () -> BlockEntityType.Builder.of(PegasusStargateEntity::new, BlockInit.PEGASUS_STARGATE.get()).build(null));
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PegasusDHDEntity>> PEGASUS_DHD = BLOCK_ENTITIES.register("pegasus_dhd",
            () -> BlockEntityType.Builder.of(PegasusDHDEntity::new, BlockInit.PEGASUS_DHD.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<ClassicStargateEntity>> CLASSIC_STARGATE = BLOCK_ENTITIES.register("classic_stargate",
            () -> BlockEntityType.Builder.of(ClassicStargateEntity::new, BlockInit.CLASSIC_STARGATE.get()).build(null));
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<TollanStargateEntity>> TOLLAN_STARGATE = BLOCK_ENTITIES.register("tollan_stargate",
			() -> BlockEntityType.Builder.of(TollanStargateEntity::new, BlockInit.TOLLAN_STARGATE.get()).build(null));
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<ClassicDHDEntity>> CLASSIC_DHD = BLOCK_ENTITIES.register("classic_dhd",
            () -> BlockEntityType.Builder.of(ClassicDHDEntity::new, BlockInit.CLASSIC_DHD.get()).build(null));
	
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<AndromedaStargateEntity>> ANDROMEDA_STARGATE = BLOCK_ENTITIES.register("andromeda_stargate",
		() -> BlockEntityType.Builder.of(AndromedaStargateEntity::new, BlockInit.ANDROMEDA_STARGATE.get()).build(null));
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<AndromedaDHDEntity>> ANDROMEDA_DHD = BLOCK_ENTITIES.register("andromeda_dhd",
		() -> BlockEntityType.Builder.of(AndromedaDHDEntity::new, BlockInit.ANDROMEDA_DHD.get()).build(null));
	
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<AncientTransportRingsEntity>> ANCIENT_TRANSPORT_RINGS = BLOCK_ENTITIES.register("ancient_transport_rings",
			() -> BlockEntityType.Builder.of(AncientTransportRingsEntity::new, BlockInit.ANCIENT_TRANSPORT_RINGS.get()).build(null));
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<GoauldTransportRingsEntity>> GOAULD_TRANSPORT_RINGS = BLOCK_ENTITIES.register("goauld_transport_rings",
            () -> BlockEntityType.Builder.of(GoauldTransportRingsEntity::new, BlockInit.GOAULD_TRANSPORT_RINGS.get()).build(null));
	
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<GoauldRingPanelEntity>> GOAULD_RING_PANEL = BLOCK_ENTITIES.register("goauld_ring_panel",
            () -> BlockEntityType.Builder.of(GoauldRingPanelEntity::new, BlockInit.GOAULD_RING_PANEL.get()).build(null));
	
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<CartoucheBlockEntity.Sandstone>> SANDSTONE_CARTOUCHE = BLOCK_ENTITIES.register("sandstone_cartouche",
            () -> BlockEntityType.Builder.of(CartoucheBlockEntity.Sandstone::new, BlockInit.SANDSTONE_CARTOUCHE.get()).build(null));
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<CartoucheBlockEntity.RedSandstone>> RED_SANDSTONE_CARTOUCHE = BLOCK_ENTITIES.register("red_sandstone_cartouche",
			() -> BlockEntityType.Builder.of(CartoucheBlockEntity.RedSandstone::new, BlockInit.RED_SANDSTONE_CARTOUCHE.get()).build(null));
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<CartoucheBlockEntity.Stone>> STONE_CARTOUCHE = BLOCK_ENTITIES.register("stone_cartouche",
            () -> BlockEntityType.Builder.of(CartoucheBlockEntity.Stone::new, BlockInit.STONE_CARTOUCHE.get()).build(null));
	
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<SymbolBlockEntity.Stone>> STONE_SYMBOL = BLOCK_ENTITIES.register("stone_symbol",
            () -> BlockEntityType.Builder.of(SymbolBlockEntity.Stone::new, BlockInit.STONE_SYMBOL.get()).build(null));
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<SymbolBlockEntity.Sandstone>> SANDSTONE_SYMBOL = BLOCK_ENTITIES.register("sandstone_symbol",
            () -> BlockEntityType.Builder.of(SymbolBlockEntity.Sandstone::new, BlockInit.SANDSTONE_SYMBOL.get()).build(null));
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<SymbolBlockEntity.RedSandstone>> RED_SANDSTONE_SYMBOL = BLOCK_ENTITIES.register("red_sandstone_symbol",
			() -> BlockEntityType.Builder.of(SymbolBlockEntity.RedSandstone::new, BlockInit.RED_SANDSTONE_SYMBOL.get()).build(null));
	
	
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<BasicInterfaceEntity>> BASIC_INTERFACE = BLOCK_ENTITIES.register("basic_interface",
            () -> BlockEntityType.Builder.of(BasicInterfaceEntity::new, BlockInit.BASIC_INTERFACE.get()).build(null));
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<CrystalInterfaceEntity>> CRYSTAL_INTERFACE = BLOCK_ENTITIES.register("crystal_interface",
            () -> BlockEntityType.Builder.of(CrystalInterfaceEntity::new, BlockInit.CRYSTAL_INTERFACE.get()).build(null));
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<AdvancedCrystalInterfaceEntity>> ADVANCED_CRYSTAL_INTERFACE = BLOCK_ENTITIES.register("advanced_crystal_interface",
            () -> BlockEntityType.Builder.of(AdvancedCrystalInterfaceEntity::new, BlockInit.ADVANCED_CRYSTAL_INTERFACE.get()).build(null));
	
	
	
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<CrystallizerEntity>> CRYSTALLIZER = BLOCK_ENTITIES.register("crystallizer",
            () -> BlockEntityType.Builder.of(CrystallizerEntity::new, BlockInit.CRYSTALLIZER.get()).build(null));
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<AdvancedCrystallizerEntity>> ADVANCED_CRYSTALLIZER = BLOCK_ENTITIES.register("advanced_crystallizer",
            () -> BlockEntityType.Builder.of(AdvancedCrystallizerEntity::new, BlockInit.ADVANCED_CRYSTALLIZER.get()).build(null));
	
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<TransceiverEntity>> TRANSCEIVER = BLOCK_ENTITIES.register("transciever",
            () -> BlockEntityType.Builder.of(TransceiverEntity::new, BlockInit.TRANSCEIVER.get()).build(null));
	
	
	
	public static void register(IEventBus eventBus)
	{
		BLOCK_ENTITIES.register(eventBus);
		
		// Aliases
		BLOCK_ENTITIES.addAlias(StargateJourney.sgjourneyLocation("transport_rings"), StargateJourney.sgjourneyLocation("goauld_transport_rings"));
		BLOCK_ENTITIES.addAlias(StargateJourney.sgjourneyLocation("ring_panel"), StargateJourney.sgjourneyLocation("goauld_ring_panel"));
	}
}
