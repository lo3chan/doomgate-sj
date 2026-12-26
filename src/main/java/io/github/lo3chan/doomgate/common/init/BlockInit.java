package io.github.lo3chan.doomgate.common.init;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.util.ColorRGBA;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import io.github.lo3chan.doomgate.StargateJourney;
import io.github.lo3chan.doomgate.common.blocks.*;
import io.github.lo3chan.doomgate.common.blocks.dhd.*;
import io.github.lo3chan.doomgate.common.blocks.stargate.*;
import io.github.lo3chan.doomgate.common.blocks.stargate.shielding.GenericShieldingBlock;
import io.github.lo3chan.doomgate.common.blocks.tech.*;
import io.github.lo3chan.doomgate.common.blocks.tech_interface.AdvancedCrystalInterfaceBlock;
import io.github.lo3chan.doomgate.common.blocks.tech_interface.BasicInterfaceBlock;
import io.github.lo3chan.doomgate.common.blocks.tech_interface.CrystalInterfaceBlock;
import io.github.lo3chan.doomgate.common.blocks.transporter.AncientTransportRingsBlock;
import io.github.lo3chan.doomgate.common.blocks.transporter.GoauldTransportRingsBlock;
import io.github.lo3chan.doomgate.common.blocks.transporter_controller.GoauldRingPanelBlock;
import io.github.lo3chan.doomgate.common.config.CommonInterfaceConfig;
import io.github.lo3chan.doomgate.common.config.CommonTechConfig;
import io.github.lo3chan.doomgate.common.items.blocks.*;

import java.util.function.Supplier;
import java.util.function.ToIntFunction;


//A class for initializing blocks
public class BlockInit
{
	public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(StargateJourney.MODID);
	
	// Stargates
	public static final DeferredBlock<UniverseStargateBlock> UNIVERSE_STARGATE = registerStargateBlock("universe_stargate",
			() -> new UniverseStargateBlock(BlockBehaviour.Properties.of().mapColor(MapColor.METAL).strength(5.0F, 600.0F)
					.sound(SoundType.METAL).noOcclusion()), Rarity.EPIC);
	public static final DeferredBlock<UniverseStargateRingBlock> UNIVERSE_RING = BLOCKS.register("universe_ring",
			() -> new UniverseStargateRingBlock(BlockBehaviour.Properties.of().mapColor(MapColor.METAL).strength(5.0F, 600.0F)
					.sound(SoundType.METAL).noOcclusion()));
	public static final DeferredBlock<GenericShieldingBlock> UNIVERSE_SHIELDING =  BLOCKS.register("universe_shielding",
			() -> new GenericShieldingBlock(BlockBehaviour.Properties.of().mapColor(MapColor.METAL).strength(5.0F, 6.0F)
					.sound(SoundType.METAL).noOcclusion(), 7.0D, 1.0D));
	
	public static final DeferredBlock<MilkyWayStargateBlock> MILKY_WAY_STARGATE = registerStargateBlock("milky_way_stargate",
			() -> new MilkyWayStargateBlock(BlockBehaviour.Properties.of().mapColor(MapColor.METAL).strength(6.0F, 1200.0F)
					.sound(SoundType.METAL).noOcclusion()), Rarity.EPIC);
	public static final DeferredBlock<MilkyWayStargateRingBlock> MILKY_WAY_RING = BLOCKS.register("milky_way_ring",
			() -> new MilkyWayStargateRingBlock(BlockBehaviour.Properties.of().mapColor(MapColor.METAL).strength(6.0F, 1200.0F)
					.sound(SoundType.METAL).noOcclusion()));
	public static final DeferredBlock<GenericShieldingBlock> MILKY_WAY_SHIELDING =  BLOCKS.register("milky_way_shielding",
			() -> new GenericShieldingBlock(BlockBehaviour.Properties.of().mapColor(MapColor.METAL).strength(5.0F, 6.0F)
					.sound(SoundType.METAL).noOcclusion(), 7.0D, 1.0D));
	
	public static final DeferredBlock<PegasusStargateBlock> PEGASUS_STARGATE = registerStargateBlock("pegasus_stargate",
			() -> new PegasusStargateBlock(BlockBehaviour.Properties.of().mapColor(MapColor.METAL).strength(6.0F, 1200.0F)
					.sound(SoundType.METAL).noOcclusion()), Rarity.EPIC);
	public static final DeferredBlock<PegasusStargateRingBlock> PEGASUS_RING = BLOCKS.register("pegasus_ring",
			() -> new PegasusStargateRingBlock(BlockBehaviour.Properties.of().mapColor(MapColor.METAL).strength(6.0F, 1200.0F)
					.sound(SoundType.METAL).noOcclusion()));
	public static final DeferredBlock<GenericShieldingBlock> PEGASUS_SHIELDING =  BLOCKS.register("pegasus_shielding",
			() -> new GenericShieldingBlock(BlockBehaviour.Properties.of().mapColor(MapColor.METAL).strength(5.0F, 6.0F)
					.sound(SoundType.METAL).noOcclusion(), 7.0D, 1.0D));
	
	public static final DeferredBlock<ClassicStargateBlock> CLASSIC_STARGATE = registerStargateBlock("classic_stargate",
			() -> new ClassicStargateBlock(BlockBehaviour.Properties.of().mapColor(MapColor.METAL).strength(5.0F, 600.0F)
					.sound(SoundType.METAL).noOcclusion()), Rarity.UNCOMMON);
	public static final DeferredBlock<ClassicStargateRingBlock> CLASSIC_RING = BLOCKS.register("classic_ring",
			() -> new ClassicStargateRingBlock(BlockBehaviour.Properties.of().mapColor(MapColor.METAL).strength(5.0F, 600.0F)
					.sound(SoundType.METAL).noOcclusion()));
	public static final DeferredBlock<GenericShieldingBlock> CLASSIC_SHIELDING =  BLOCKS.register("classic_shielding",
			() -> new GenericShieldingBlock(BlockBehaviour.Properties.of().mapColor(MapColor.METAL).strength(5.0F, 6.0F)
					.sound(SoundType.METAL).noOcclusion(), 7.0D, 1.0D));
	public static final DeferredBlock<ClassicStargateBaseBlock> CLASSIC_STARGATE_BASE_BLOCK = registerBlock("classic_stargate_base_block",
			() -> new ClassicStargateBaseBlock(BlockBehaviour.Properties.of().mapColor(MapColor.METAL).strength(5.0F, 600.0F)), Rarity.UNCOMMON, 64);
	public static final DeferredBlock<Block> CLASSIC_STARGATE_CHEVRON_BLOCK = registerBlock("classic_stargate_chevron_block",
			() -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.METAL).strength(5.0F, 600.0F)), Rarity.UNCOMMON, 64);
	public static final DeferredBlock<Block> CLASSIC_STARGATE_RING_BLOCK = registerBlock("classic_stargate_ring_block",
			() -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.METAL).strength(5.0F, 600.0F)), Rarity.UNCOMMON, 64);
	
	public static final DeferredBlock<TollanStargateBlock> TOLLAN_STARGATE = registerStargateBlock("tollan_stargate",
			() -> new TollanStargateBlock(BlockBehaviour.Properties.of().mapColor(MapColor.METAL).strength(6.0F, 1200.0F)
					.sound(SoundType.METAL).noOcclusion()), Rarity.EPIC);
	public static final DeferredBlock<TollanStargateRingBlock> TOLLAN_RING = BLOCKS.register("tollan_ring",
			() -> new TollanStargateRingBlock(BlockBehaviour.Properties.of().mapColor(MapColor.METAL).strength(6.0F, 1200.0F)
					.sound(SoundType.METAL).noOcclusion()));
	
	public static final DeferredBlock<AndromedaStargateBlock> ANDROMEDA_STARGATE = registerStargateBlock("andromeda_stargate",
		() -> new AndromedaStargateBlock(BlockBehaviour.Properties.of().mapColor(MapColor.METAL).strength(6.0F, 1200.0F)
			.sound(SoundType.METAL).noOcclusion()), Rarity.EPIC);
	public static final DeferredBlock<AndromedaStargateRingBlock> ANDROMEDA_RING = BLOCKS.register("andromeda_ring",
		() -> new AndromedaStargateRingBlock(BlockBehaviour.Properties.of().mapColor(MapColor.METAL).strength(6.0F, 1200.0F)
			.sound(SoundType.METAL).noOcclusion()));
	public static final DeferredBlock<GenericShieldingBlock> ANDROMEDA_SHIELDING =  BLOCKS.register("andromeda_shielding",
		() -> new GenericShieldingBlock(BlockBehaviour.Properties.of().mapColor(MapColor.METAL).strength(5.0F, 6.0F)
			.sound(SoundType.METAL).noOcclusion(), 7.0D, 1.0D));
	// DHDs
	public static final DeferredBlock<UniverseDHDBlock> UNIVERSE_DHD = registerDHDBlock("universe_dhd",
		() -> new UniverseDHDBlock(BlockBehaviour.Properties.of().mapColor(MapColor.METAL).strength(5.0F, 9.0F)
			.sound(SoundType.METAL).noOcclusion()), Rarity.RARE);
	
	public static final DeferredBlock<MilkyWayDHDBlock> MILKY_WAY_DHD = registerDHDBlock("milky_way_dhd",
			() -> new MilkyWayDHDBlock(BlockBehaviour.Properties.of().mapColor(MapColor.METAL).strength(5.0F, 9.0F)
					.sound(SoundType.METAL).noOcclusion()), Rarity.RARE);
	
	public static final DeferredBlock<PegasusDHDBlock> PEGASUS_DHD = registerDHDBlock("pegasus_dhd",
			() -> new PegasusDHDBlock(BlockBehaviour.Properties.of().mapColor(MapColor.METAL).strength(5.0F, 9.0F)
					.sound(SoundType.METAL).noOcclusion()), Rarity.RARE);
	
	public static final DeferredBlock<ClassicDHDBlock> CLASSIC_DHD = registerDHDBlock("classic_dhd",
			() -> new ClassicDHDBlock(BlockBehaviour.Properties.of().mapColor(MapColor.METAL).strength(5.0F, 6.0F)
					.sound(SoundType.METAL).noOcclusion()), Rarity.UNCOMMON);
	
	public static final DeferredBlock<AndromedaDHDBlock> ANDROMEDA_DHD = registerDHDBlock("andromeda_dhd",
			() -> new AndromedaDHDBlock(BlockBehaviour.Properties.of().mapColor(MapColor.METAL).strength(5.0F, 9.0F)
				.sound(SoundType.METAL).noOcclusion()), Rarity.RARE);
	
	public static final DeferredBlock<ChevronBlock> UNIVERSE_STARGATE_CHEVRON = registerBlock("universe_stargate_chevron",
			() -> new ChevronBlock(BlockBehaviour.Properties.of().strength(3.0F)
					.requiresCorrectToolForDrops().noOcclusion().noCollission()
					.lightLevel(litBlockEmission(7))), Rarity.UNCOMMON, 16);
	
	public static final DeferredBlock<WeatheringBearingBlock> UNIVERSE_STARGATE_BEARING = registerBearingBlock("universe_stargate_bearing",
		() -> new WeatheringBearingBlock(SGJourneyWeatheringBlock.WeatherState.UNAFFECTED, BlockBehaviour.Properties.of().mapColor(MapColor.METAL).strength(3.0F)
			.requiresCorrectToolForDrops().noOcclusion(), 15, 7), Rarity.UNCOMMON, 16);
	public static final DeferredBlock<WeatheringBearingBlock> EXPOSED_UNIVERSE_STARGATE_BEARING = registerBearingBlock("exposed_universe_stargate_bearing",
		() -> new WeatheringBearingBlock(SGJourneyWeatheringBlock.WeatherState.EXPOSED, BlockBehaviour.Properties.of().mapColor(MapColor.METAL).strength(3.0F)
			.requiresCorrectToolForDrops().noOcclusion(), 12, 7), Rarity.UNCOMMON, 16);
	public static final DeferredBlock<WeatheringBearingBlock> WEATHERED_UNIVERSE_STARGATE_BEARING = registerBearingBlock("weathered_universe_stargate_bearing",
		() -> new WeatheringBearingBlock(SGJourneyWeatheringBlock.WeatherState.WEATHERED, BlockBehaviour.Properties.of().mapColor(MapColor.METAL).strength(3.0F)
			.requiresCorrectToolForDrops().noOcclusion(), 9, 7), Rarity.UNCOMMON, 16);
	public static final DeferredBlock<WeatheringBearingBlock> OXIDIZED_UNIVERSE_STARGATE_BEARING = registerBearingBlock("oxidized_universe_stargate_bearing",
		() -> new WeatheringBearingBlock(SGJourneyWeatheringBlock.WeatherState.OXIDIZED, BlockBehaviour.Properties.of().mapColor(MapColor.METAL).strength(3.0F)
			.requiresCorrectToolForDrops().noOcclusion(), 6, 6), Rarity.UNCOMMON, 16);
	public static final DeferredBlock<WaxedBearingBlock> WAXED_UNIVERSE_STARGATE_BEARING = registerBearingBlock("waxed_universe_stargate_bearing",
		() -> new WaxedBearingBlock(BlockBehaviour.Properties.of().mapColor(MapColor.METAL).strength(3.0F)
			.requiresCorrectToolForDrops().noOcclusion(), 15, 7), Rarity.UNCOMMON, 16);
	public static final DeferredBlock<WaxedBearingBlock> WAXED_EXPOSED_UNIVERSE_STARGATE_BEARING = registerBearingBlock("waxed_exposed_universe_stargate_bearing",
		() -> new WaxedBearingBlock(BlockBehaviour.Properties.of().mapColor(MapColor.METAL).strength(3.0F)
			.requiresCorrectToolForDrops().noOcclusion(), 12, 7), Rarity.UNCOMMON, 16);
	public static final DeferredBlock<WaxedBearingBlock> WAXED_WEATHERED_UNIVERSE_STARGATE_BEARING = registerBearingBlock("waxed_weathered_universe_stargate_bearing",
		() -> new WaxedBearingBlock(BlockBehaviour.Properties.of().mapColor(MapColor.METAL).strength(3.0F)
			.requiresCorrectToolForDrops().noOcclusion(), 9, 7), Rarity.UNCOMMON, 16);
	public static final DeferredBlock<WaxedBearingBlock> WAXED_OXIDIZED_UNIVERSE_STARGATE_BEARING = registerBearingBlock("waxed_oxidized_universe_stargate_bearing",
		() -> new WaxedBearingBlock(BlockBehaviour.Properties.of().mapColor(MapColor.METAL).strength(3.0F)
			.requiresCorrectToolForDrops().noOcclusion(), 6, 6), Rarity.UNCOMMON, 16);
	// Transporters
	public static final DeferredBlock<AncientTransportRingsBlock> ANCIENT_TRANSPORT_RINGS = registerTransporterBlock("ancient_transport_rings",
			() -> new AncientTransportRingsBlock(BlockBehaviour.Properties.of().mapColor(MapColor.METAL).strength(6.0F)
					.sound(SoundType.METAL).noOcclusion()), Rarity.RARE);
	public static final DeferredBlock<GoauldTransportRingsBlock> GOAULD_TRANSPORT_RINGS = registerTransporterBlock("goauld_transport_rings",
			() -> new GoauldTransportRingsBlock(BlockBehaviour.Properties.of().mapColor(MapColor.METAL).strength(6.0F)
					.sound(SoundType.METAL).noOcclusion()), Rarity.RARE);
	// Transporter Controllers
	public static final DeferredBlock<GoauldRingPanelBlock> GOAULD_RING_PANEL = registerTransporterControllerBlock("goauld_ring_panel",
			() -> new GoauldRingPanelBlock(BlockBehaviour.Properties.of().mapColor(MapColor.METAL).strength(6.0F)
					.sound(SoundType.METAL).noOcclusion()), Rarity.RARE);
	// Natural Blocks
	public static final DeferredBlock<ColoredFallingBlock> SULFUR_SAND = registerBlock("sulfur_sand",
			() -> new ColoredFallingBlock(new ColorRGBA(16443180), BlockBehaviour.Properties.of().mapColor(MapColor.SAND).strength(0.5F).sound(SoundType.SAND)));
	
	public static final DeferredBlock<BuddingUnityBlock> BUDDING_UNITY = registerBlock("budding_unity",
			() -> new BuddingUnityBlock(BlockBehaviour.Properties.of().mapColor(MapColor.SAND).strength(0.5F).sound(SoundType.SAND).randomTicks()));
	
	public static final DeferredBlock<UnityClusterBlock> SMALL_UNITY_BUD = registerBlock("small_unity_bud",
			() -> new UnityClusterBlock(3, 4, BlockBehaviour.Properties.of().mapColor(MapColor.DIAMOND).strength(1.5F).sound(SoundType.GLASS).requiresCorrectToolForDrops()));
	public static final DeferredBlock<UnityClusterBlock> MEDIUM_UNITY_BUD = registerBlock("medium_unity_bud",
			() -> new UnityClusterBlock(4, 3, BlockBehaviour.Properties.of().mapColor(MapColor.DIAMOND).strength(1.5F).sound(SoundType.GLASS).requiresCorrectToolForDrops()));
	public static final DeferredBlock<UnityClusterBlock> LARGE_UNITY_BUD = registerBlock("large_unity_bud",
			() -> new UnityClusterBlock(5, 3, BlockBehaviour.Properties.of().mapColor(MapColor.DIAMOND).strength(1.5F).sound(SoundType.GLASS).requiresCorrectToolForDrops()));
	public static final DeferredBlock<UnityClusterBlock> UNITY_CLUSTER = registerBlock("unity_cluster",
			() -> new UnityClusterBlock(7, 3, BlockBehaviour.Properties.of().mapColor(MapColor.DIAMOND).strength(1.5F).sound(SoundType.GLASS).requiresCorrectToolForDrops()));
	
	// Ores
	// Raw Blocks
	// Liquids
	// Naquadah Blocks
	
	
	
	
	
	// Naquadah-Copper Blocks
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	// Naquadah-Iron Blocks
	
	
	
	
	
	// Trinium Blocks
	
	
	
	
	
	// Archeology Blocks
	public static final DeferredBlock<GoldenIdolBlock> GOLDEN_IDOL = registerBlock("golden_idol",
			() -> new GoldenIdolBlock(BlockBehaviour.Properties.of().mapColor(MapColor.GOLD).strength(3.0F, 6.0F)
					.sound(SoundType.METAL).requiresCorrectToolForDrops()), Rarity.UNCOMMON, 16);
	
	public static final DeferredBlock<ArcheologyTableBlock> ARCHEOLOGY_TABLE = registerBlock("archeology_table",
			() -> new ArcheologyTableBlock(BlockBehaviour.Properties.of().mapColor(MapColor.WOOD).strength(2.0F, 3.0F)
					.sound(SoundType.WOOD)
					.noOcclusion()));
	// Decoration Blocks
	public static final DeferredBlock<FirePitBlock> FIRE_PIT = registerBlock("fire_pit",
			() -> new FirePitBlock(BlockBehaviour.Properties.of().mapColor(MapColor.TERRACOTTA_ORANGE).instabreak()
			.sound(SoundType.STONE), 15, ParticleTypes.FLAME));
	
	public static final DeferredBlock<Block> SANDSTONE_WITH_LAPIS = registerBlock("sandstone_with_lapis",
			() -> new RotatedPillarBlock(BlockBehaviour.Properties.of().mapColor(MapColor.SAND).strength(0.8F).requiresCorrectToolForDrops()));
	public static final DeferredBlock<RotatedPillarBlock> SANDSTONE_WITH_GOLD = registerBlock("sandstone_with_gold",
			() -> new RotatedPillarBlock(BlockBehaviour.Properties.of().mapColor(MapColor.SAND).strength(0.8F).requiresCorrectToolForDrops()));
	public static final DeferredBlock<RotatedPillarBlock> SANDSTONE_HIEROGLYPHS = registerBlock("sandstone_hieroglyphs",
			() -> new RotatedPillarBlock(BlockBehaviour.Properties.of().mapColor(MapColor.SAND).strength(0.8F).requiresCorrectToolForDrops()));
	public static final DeferredBlock<SecretSwitchBlock> SANDSTONE_SWITCH = registerBlock("sandstone_switch",
			() -> new SecretSwitchBlock(BlockBehaviour.Properties.of().mapColor(MapColor.SAND).strength(0.8F).requiresCorrectToolForDrops()));
	
	public static final DeferredBlock<Block> RED_SANDSTONE_WITH_LAPIS = registerBlock("red_sandstone_with_lapis",
			() -> new RotatedPillarBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_ORANGE).strength(0.8F).requiresCorrectToolForDrops()));
	public static final DeferredBlock<Block> RED_SANDSTONE_WITH_GOLD = registerBlock("red_sandstone_with_gold",
			() -> new RotatedPillarBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_ORANGE).strength(0.8F).requiresCorrectToolForDrops()));
	public static final DeferredBlock<Block> RED_SANDSTONE_GLYPHS = registerBlock("red_sandstone_glyphs",
			() -> new RotatedPillarBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_ORANGE).strength(0.8F).requiresCorrectToolForDrops()));
	public static final DeferredBlock<SecretSwitchBlock> RED_SANDSTONE_SWITCH = registerBlock("red_sandstone_switch",
		() -> new SecretSwitchBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_ORANGE).strength(0.8F).requiresCorrectToolForDrops()));
	// Cartouches
	public static final DeferredBlock<CartoucheBlock> SANDSTONE_CARTOUCHE = registerCartoucheBlock("sandstone_cartouche",
			() -> new CartoucheBlock.Sandstone(BlockBehaviour.Properties.of().mapColor(MapColor.SAND).strength(0.8F).requiresCorrectToolForDrops()));
	public static final DeferredBlock<CartoucheBlock> RED_SANDSTONE_CARTOUCHE = registerCartoucheBlock("red_sandstone_cartouche",
			() -> new CartoucheBlock.RedSandstone(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_ORANGE).strength(0.8F).requiresCorrectToolForDrops()));
	public static final DeferredBlock<CartoucheBlock> STONE_CARTOUCHE = registerCartoucheBlock("stone_cartouche",
			() -> new CartoucheBlock.Stone(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(1.5F, 6.0F).requiresCorrectToolForDrops()));
	// Symbols
	public static final DeferredBlock<SymbolBlock> SANDSTONE_SYMBOL = registerSymbolBlock("sandstone_symbol",
			() -> new SymbolBlock.Sandstone(BlockBehaviour.Properties.of().mapColor(MapColor.SAND).strength(0.8F).requiresCorrectToolForDrops()));
	public static final DeferredBlock<SymbolBlock> RED_SANDSTONE_SYMBOL = registerSymbolBlock("red_sandstone_symbol",
			() -> new SymbolBlock.RedSandstone(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_ORANGE).strength(0.8F).requiresCorrectToolForDrops()));
	public static final DeferredBlock<SymbolBlock> STONE_SYMBOL = registerSymbolBlock("stone_symbol",
			() -> new SymbolBlock.Stone(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(1.5F, 6.0F).requiresCorrectToolForDrops()));
	// Tech
	
	public static final DeferredBlock<BasicInterfaceBlock> BASIC_INTERFACE = registerInterfaceBlock("basic_interface",
			() -> new BasicInterfaceBlock(BlockBehaviour.Properties.of().mapColor(MapColor.METAL).isRedstoneConductor(BlockInit::never).strength(5.0F, 6.0F)),
			() -> CommonInterfaceConfig.basic_interface_capacity.get(), Rarity.COMMON);
	public static final DeferredBlock<CrystalInterfaceBlock> CRYSTAL_INTERFACE = registerInterfaceBlock("crystal_interface",
			() -> new CrystalInterfaceBlock(BlockBehaviour.Properties.of().mapColor(MapColor.METAL).isRedstoneConductor(BlockInit::never).strength(5.0F, 6.0F)),
			() -> CommonInterfaceConfig.crystal_interface_capacity.get(), Rarity.UNCOMMON);
	public static final DeferredBlock<AdvancedCrystalInterfaceBlock> ADVANCED_CRYSTAL_INTERFACE = registerInterfaceBlock("advanced_crystal_interface",
			() -> new AdvancedCrystalInterfaceBlock(BlockBehaviour.Properties.of().mapColor(MapColor.METAL).isRedstoneConductor(BlockInit::never).strength(5.0F, 6.0F)),
			() -> CommonInterfaceConfig.advanced_crystal_interface_capacity.get(), Rarity.RARE);
	
	
	
	
	public static final DeferredBlock<CrystallizerBlock> CRYSTALLIZER = registerBlock("crystallizer",
			() -> new CrystallizerBlock(BlockBehaviour.Properties.of().mapColor(MapColor.METAL).strength(5.0F, 6.0F)), Rarity.UNCOMMON, 1);
	public static final DeferredBlock<AdvancedCrystallizerBlock> ADVANCED_CRYSTALLIZER = registerBlock("advanced_crystallizer",
			() -> new AdvancedCrystallizerBlock(BlockBehaviour.Properties.of().mapColor(MapColor.METAL).strength(5.0F, 6.0F)), Rarity.RARE, 1);

	public static final DeferredBlock<TransceiverBlock> TRANSCEIVER = registerBlock("transceiver",
			() -> new TransceiverBlock(BlockBehaviour.Properties.of().mapColor(MapColor.METAL).strength(3.0F, 6.0F)), 1);
	
	// Cables
	
	
	private static ToIntFunction<BlockState> litBlockEmission(int lightValue)
	{
		return state -> state.getValue(BlockStateProperties.LIT) ? lightValue : 0;
	}
	
	private static <T extends Block>DeferredBlock<T> registerBlock(String name, Supplier<T> block)
	{
		DeferredBlock<T> toReturn = BLOCKS.register(name, block);
		
		registerBlockItem(name, toReturn);
		
		return toReturn;
	}
	private static <T extends Block>DeferredBlock<T> registerBlock(String name, Supplier<T> block, int stacksTo)
	{
		DeferredBlock<T> toReturn = BLOCKS.register(name, block);
		
		registerBlockItem(name, toReturn, stacksTo);
		
		return toReturn;
	}
	private static <T extends Block>DeferredBlock<T> registerBlock(String name, Supplier<T> block, Rarity rarity, int stacksTo)
	{
		DeferredBlock<T> toReturn = BLOCKS.register(name, block);
		
		registerBlockItem(name, toReturn, rarity, stacksTo);
		
		return toReturn;
	}
	
	private static <T extends Block>DeferredBlock<T> registerStargateBlock(String name, Supplier<T> block, Rarity rarity)
	{
		DeferredBlock<T> toReturn = BLOCKS.register(name, block);

		registerStargateBlockItem(name, toReturn, rarity, 1);
		
		return toReturn;
	}
	
	private static <T extends Block>DeferredBlock<T> registerTransporterBlock(String name, Supplier<T> block, Rarity rarity)
	{
		DeferredBlock<T> toReturn = BLOCKS.register(name, block);

		registerTransporterBlockItem(name, toReturn, rarity, 1);
		
		return toReturn;
	}
	
	private static <T extends Block>DeferredBlock<T> registerDHDBlock(String name, Supplier<T> block, Rarity rarity)
	{
		DeferredBlock<T> toReturn = BLOCKS.register(name, block);

		registerDHDItem(name, toReturn, rarity, 1);
		
		return toReturn;
	}
	
	private static <T extends Block>DeferredBlock<T> registerTransporterControllerBlock(String name, Supplier<T> block, Rarity rarity)
	{
		DeferredBlock<T> toReturn = BLOCKS.register(name, block);
		
		registerTransporterControllerItem(name, toReturn, rarity, 1);
		
		return toReturn;
	}
	
	private static <T extends Block>DeferredBlock<T> registerCartoucheBlock(String name, Supplier<T> block)
	{
		DeferredBlock<T> toReturn = BLOCKS.register(name, block);
		
		registerCartoucheBlockItem(name, toReturn, 1);
		
		return toReturn;
	}
	
	private static <T extends Block>DeferredBlock<T> registerSymbolBlock(String name, Supplier<T> block)
	{
		DeferredBlock<T> toReturn = BLOCKS.register(name, block);
		
		registerSymbolBlockItem(name, toReturn, 1);
		
		return toReturn;
	}
	
	private static <T extends Block>DeferredBlock<T> registerEnergyBlock(String name, Supplier<T> block, EnergyBlockItem.CapacityGetter getter, Rarity rarity)
	{
		DeferredBlock<T> toReturn = BLOCKS.register(name, block);
		
		registerEnergyBlockItem(name, toReturn, getter, rarity);
		
		return toReturn;
	}
	
	private static <T extends Block>DeferredBlock<T> registerInterfaceBlock(String name, Supplier<T> block, EnergyBlockItem.CapacityGetter getter, Rarity rarity)
	{
		DeferredBlock<T> toReturn = BLOCKS.register(name, block);
		
		registerInterfaceBlockItem(name, toReturn, getter, rarity);
		
		return toReturn;
	}
	
	private static <T extends Block>DeferredBlock<T> registerBearingBlock(String name, Supplier<T> block, Rarity rarity, int stacksTo)
	{
		DeferredBlock<T> toReturn = BLOCKS.register(name, block);
		
		registerBearingBlockItem(name, toReturn, rarity, stacksTo);
		
		return toReturn;
	}
	
	private static <T extends Block>DeferredItem<Item> registerBlockItem(String name, DeferredBlock<T> block)
	{
		return ItemInit.ITEMS.register(name, () -> new BlockItem(block.get(), new Item.Properties()));
	}
	
	private static <T extends Block> DeferredItem<Item> registerBlockItem(String name, DeferredBlock<T> block, int stacksTo)
	{
		return ItemInit.ITEMS.register(name, () -> new BlockItem(block.get(), new Item.Properties().stacksTo(stacksTo)));
	}
	
	private static <T extends Block> DeferredItem<Item> registerBlockItem(String name, DeferredBlock<T> block, Rarity rarity, int stacksTo)
	{
		return ItemInit.ITEMS.register(name, () -> new BlockItem(block.get(), new Item.Properties().rarity(rarity).stacksTo(stacksTo)));
	}
	
	private static <T extends Block> DeferredItem<Item> registerStargateBlockItem(String name, DeferredBlock<T> block, Rarity rarity, int stacksTo)
	{
		return ItemInit.ITEMS.register(name, () -> new StargateBlockItem(block.get(), new Item.Properties().rarity(rarity).stacksTo(stacksTo).fireResistant()));
	}
	
	private static <T extends Block> DeferredItem<Item> registerTransporterBlockItem(String name, DeferredBlock<T> block, Rarity rarity, int stacksTo)
	{
		return ItemInit.ITEMS.register(name, () -> new TransporterBlockItem(block.get(), new Item.Properties().rarity(rarity).stacksTo(stacksTo).fireResistant()));
	}
	
	private static <T extends Block> DeferredItem<Item> registerDHDItem(String name, DeferredBlock<T> block, Rarity rarity, int stacksTo)
	{
		return ItemInit.ITEMS.register(name, () -> new DHDItem(block.get(), new Item.Properties().rarity(rarity).stacksTo(stacksTo)));
	}
	
	private static <T extends Block>DeferredItem<Item> registerTransporterControllerItem(String name, DeferredBlock<T> block, Rarity rarity, int stacksTo)
	{
		return ItemInit.ITEMS.register(name, () -> new TransporterControllerItem(block.get(), new Item.Properties().rarity(rarity).stacksTo(stacksTo)));
	}
	
	private static <T extends Block>DeferredItem<Item> registerCartoucheBlockItem(String name, DeferredBlock<T> block, int stacksTo)
	{
		return ItemInit.ITEMS.register(name, () -> new CartoucheBlockItem(block.get(), new Item.Properties().stacksTo(stacksTo)));
	}
	
	private static <T extends Block>DeferredItem<Item> registerSymbolBlockItem(String name, DeferredBlock<T> block, int stacksTo)
	{
		return ItemInit.ITEMS.register(name, () -> new SymbolBlockItem(block.get(), new Item.Properties().stacksTo(stacksTo)));
	}
	
	private static <T extends Block>DeferredItem<Item> registerEnergyBlockItem(String name, DeferredBlock<T> block, EnergyBlockItem.CapacityGetter getter, Rarity rarity)
	{
		return ItemInit.ITEMS.register(name, () -> new EnergyBlockItem.Getter(block.get(), new Item.Properties().rarity(rarity).stacksTo(1), getter));
	}
	
	private static <T extends Block>DeferredItem<Item> registerInterfaceBlockItem(String name, DeferredBlock<T> block, EnergyBlockItem.CapacityGetter getter, Rarity rarity)
	{
		return ItemInit.ITEMS.register(name, () -> new InterfaceBlockItem(block.get(), new Item.Properties().rarity(rarity).stacksTo(1), getter));
	}
	
	private static <T extends Block>DeferredItem<Item> registerBearingBlockItem(String name, DeferredBlock<T> block, Rarity rarity, int stacksTo)
	{
		return ItemInit.ITEMS.register(name, () -> new BearingBlockItem(block.get(), new Item.Properties().rarity(rarity).stacksTo(stacksTo)));
	}
	
	public static void register(IEventBus eventBus)
	{
		BLOCKS.register(eventBus);
		
		// Aliases
		BLOCKS.addAlias(StargateJourney.sgjourneyLocation("transport_rings"), StargateJourney.sgjourneyLocation("goauld_transport_rings"));
		BLOCKS.addAlias(StargateJourney.sgjourneyLocation("ring_panel"), StargateJourney.sgjourneyLocation("goauld_ring_panel"));
	}
	
	
	
	private static boolean never(BlockState state, BlockGetter getter, BlockPos pos)
	{
		return false;
	}
}
