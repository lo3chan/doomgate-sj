package io.github.lo3chan.doomgate.common.init;

import com.google.common.collect.Sets;
import net.minecraft.world.item.*;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.common.ItemAbility;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import io.github.lo3chan.doomgate.StargateJourney;
import io.github.lo3chan.doomgate.common.config.CommonIrisConfig;
import io.github.lo3chan.doomgate.common.items.*;
import io.github.lo3chan.doomgate.common.items.crystals.*;
import io.github.lo3chan.doomgate.common.items.energy_cores.FusionCoreItem;

import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class ItemInit
{
	public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(StargateJourney.MODID);
	
	// Materials
	//TODO Enriched Naquadah
	
	
	
	//TODO Refined Trinium
	
	// Crafting Items
	
	public static final DeferredItem<Item> REACTION_CHAMBER = ITEMS.register("reaction_chamber",
			() -> new Item(new Item.Properties().fireResistant()));
	public static final DeferredItem<Item> MATTER_PROJECTOR = ITEMS.register("matter_projector",
			() -> new Item(new Item.Properties().fireResistant().rarity(Rarity.UNCOMMON)));
	
	public static final DeferredItem<Item> ANCIENT_TRANSPORT_RING = ITEMS.register("ancient_transport_ring",
			() -> new Item(new Item.Properties().rarity(Rarity.RARE).fireResistant()));
	public static final DeferredItem<Item> GOAULD_TRANSPORT_RING = ITEMS.register("goauld_transport_ring",
			() -> new Item(new Item.Properties().rarity(Rarity.RARE).fireResistant()));
	
	public static final DeferredItem<Item> UNITY_SHARD = ITEMS.register("unity_shard",
			() -> new Item(new Item.Properties()));

	public static final DeferredItem<Item> CRYSTAL_BASE = ITEMS.register("crystal_base",
			() -> new Item(new Item.Properties().rarity(Rarity.UNCOMMON).stacksTo(16)));
	public static final DeferredItem<Item> ADVANCED_CRYSTAL_BASE = ITEMS.register("advanced_crystal_base",
			() -> new Item(new Item.Properties().rarity(Rarity.RARE).stacksTo(16)));
	
	// Food
	
	// Useful Items
	public static final DeferredItem<Item> SCHRODINGERS_MAP = ITEMS.register("schrodingers_map",
		() -> new SchrodingersMapItem(new Item.Properties().stacksTo(1)));
	
	public static final DeferredItem<Item> CHARCOAL_STICK = ITEMS.register("charcoal_stick",
		() -> new CharcoalStickItem(new Item.Properties().stacksTo(1)));
	public static final DeferredItem<Item> SYMBOL_PAPER = ITEMS.register("symbol_paper",
		() -> new SymbolPaperItem(new Item.Properties().stacksTo(1)));
	
	
	
	public static final DeferredItem<Item> GOAULD_RING_REMOTE = ITEMS.register("goauld_ring_remote",
			() -> new RingRemoteItem(new RingRemoteItem.Properties().stacksTo(1).rarity(Rarity.UNCOMMON)));
	
	
	
	public static final DeferredItem<Item> PDA = ITEMS.register("pda",
			() -> new PDAItem(new PDAItem.Properties().stacksTo(1).rarity(Rarity.RARE).fireResistant()));
	
	/*public static final DeferredItem<Item> UNIVERSE_DIALER = ITEMS.register("universe_dialer",
			() -> new DialerItem(new PDAItem.Properties().stacksTo(1).rarity(Rarity.UNCOMMON)));*/
	
	/*public static final DeferredItem<Item> LIQUID_NAQUADAH_REACTOR_CORE = ITEMS.register("liquid_naquadah_reactor_core",
			() -> new LiquidNaquadahReactorCoreItem(new LiquidNaquadahReactorCoreItem.Properties().stacksTo(1)));*/
	public static final DeferredItem<Item> FUSION_CORE = ITEMS.register("fusion_core",
			() -> new FusionCoreItem(new FusionCoreItem.Properties().stacksTo(1).rarity(Rarity.EPIC)));
	
	public static final DeferredItem<Item> ZPM = ITEMS.register("zero_point_module",
			() -> new ZeroPointModule(new ZeroPointModule.Properties().stacksTo(1).rarity(Rarity.EPIC)));
	
	
	public static final DeferredItem<ArcheologistNotebook> ARCHEOLOGIST_NOTEBOOK = ITEMS.register("archeologist_notebook",
			() -> new ArcheologistNotebook(new Item.Properties().stacksTo(1)));
	
	// Crystals
	public static final DeferredItem<Item> CRYSTAL_ADAPTER = ITEMS.register("crystal_adapter",
			() -> new Item(new Item.Properties().rarity(Rarity.UNCOMMON).stacksTo(16)));
	public static final DeferredItem<ControlCrystalItem> CONTROL_CRYSTAL = ITEMS.register("control_crystal",
			() -> new ControlCrystalItem(new Item.Properties().rarity(Rarity.UNCOMMON).stacksTo(16)));
	public static final DeferredItem<ControlCrystalItem> LARGE_CONTROL_CRYSTAL = ITEMS.register("large_control_crystal",
			() -> new ControlCrystalItem.Large(new Item.Properties().rarity(Rarity.UNCOMMON).stacksTo(16)));
	public static final DeferredItem<MemoryCrystalItem> MEMORY_CRYSTAL = ITEMS.register("memory_crystal",
			() -> new MemoryCrystalItem(new Item.Properties().rarity(Rarity.UNCOMMON).stacksTo(16)));
	public static final DeferredItem<MaterializationCrystalItem> MATERIALIZATION_CRYSTAL = ITEMS.register("materialization_crystal",
			() -> new MaterializationCrystalItem(new Item.Properties().rarity(Rarity.UNCOMMON).stacksTo(16)));
	public static final DeferredItem<EnergyCrystalItem> ENERGY_CRYSTAL = ITEMS.register("energy_crystal",
			() -> new EnergyCrystalItem(new Item.Properties().rarity(Rarity.UNCOMMON).stacksTo(16)));
	public static final DeferredItem<TransferCrystalItem> TRANSFER_CRYSTAL = ITEMS.register("transfer_crystal",
			() -> new TransferCrystalItem(new Item.Properties().rarity(Rarity.UNCOMMON).stacksTo(16)));
	public static final DeferredItem<CommunicationCrystalItem> COMMUNICATION_CRYSTAL = ITEMS.register("communication_crystal",
			() -> new CommunicationCrystalItem(new Item.Properties().rarity(Rarity.UNCOMMON).stacksTo(16)));
	
	public static final DeferredItem<Item> ADVANCED_CRYSTAL_ADAPTER = ITEMS.register("advanced_crystal_adapter",
			() -> new Item(new Item.Properties().rarity(Rarity.RARE).stacksTo(16)));
	public static final DeferredItem<ControlCrystalItem> ADVANCED_CONTROL_CRYSTAL = ITEMS.register("advanced_control_crystal",
			() -> new ControlCrystalItem.Advanced(new Item.Properties().rarity(Rarity.RARE).stacksTo(16)));
	public static final DeferredItem<MemoryCrystalItem> ADVANCED_MEMORY_CRYSTAL = ITEMS.register("advanced_memory_crystal",
			() -> new MemoryCrystalItem.Advanced(new Item.Properties().rarity(Rarity.RARE).stacksTo(16)));
	public static final DeferredItem<MaterializationCrystalItem> ADVANCED_MATERIALIZATION_CRYSTAL = ITEMS.register("advanced_materialization_crystal",
			() -> new MaterializationCrystalItem.Advanced(new Item.Properties().rarity(Rarity.RARE).stacksTo(16)));
	public static final DeferredItem<EnergyCrystalItem> ADVANCED_ENERGY_CRYSTAL = ITEMS.register("advanced_energy_crystal",
			() -> new EnergyCrystalItem.Advanced(new Item.Properties().rarity(Rarity.RARE).stacksTo(16)));
	public static final DeferredItem<TransferCrystalItem> ADVANCED_TRANSFER_CRYSTAL = ITEMS.register("advanced_transfer_crystal",
			() -> new TransferCrystalItem.Advanced(new Item.Properties().rarity(Rarity.RARE).stacksTo(16)));
	public static final DeferredItem<CommunicationCrystalItem> ADVANCED_COMMUNICATION_CRYSTAL = ITEMS.register("advanced_communication_crystal",
			() -> new CommunicationCrystalItem.Advanced(new Item.Properties().rarity(Rarity.RARE).stacksTo(16)));

	public static final DeferredItem<StargateUpgradeItem> STARGATE_UPGRADE_CRYSTAL = ITEMS.register("stargate_upgrade_crystal",
			() -> new StargateUpgradeItem(new Item.Properties().rarity(Rarity.RARE).stacksTo(16)));
	public static final DeferredItem<StargateVariantItem> STARGATE_VARIANT_CRYSTAL = ITEMS.register("stargate_variant_crystal",
			() -> new StargateVariantItem(new Item.Properties().rarity(Rarity.RARE).stacksTo(16)));
	
	// Tools
	public static final DeferredItem<GraverItem> WOODEN_GRAVER = ITEMS.register("wooden_graver",
		() -> new GraverItem(Tiers.WOOD, new Item.Properties()));
	public static final DeferredItem<GraverItem> STONE_GRAVER = ITEMS.register("stone_graver",
		() -> new GraverItem(Tiers.STONE, new Item.Properties()));
	//TODO COPPER_GRAVER
	public static final DeferredItem<GraverItem> IRON_GRAVER = ITEMS.register("iron_graver",
		() -> new GraverItem(Tiers.IRON, new Item.Properties()));
	public static final DeferredItem<GraverItem> GOLDEN_GRAVER = ITEMS.register("golden_graver",
		() -> new GraverItem(Tiers.GOLD, new Item.Properties()));
	public static final DeferredItem<GraverItem> DIAMOND_GRAVER = ITEMS.register("diamond_graver",
		() -> new GraverItem(Tiers.DIAMOND, new Item.Properties()));
	public static final DeferredItem<GraverItem> NETHERITE_GRAVER = ITEMS.register("netherite_graver",
		() -> new GraverItem(Tiers.NETHERITE, new Item.Properties()));
	
	
	
	
	// Armor
	
	
	
	
	
	
	
	
	public static final DeferredItem<CallForwardingDevice> CALL_FORWARDING_DEVICE = ITEMS.register("call_forwarding_device",
			() -> new CallForwardingDevice(new Item.Properties().rarity(Rarity.RARE).stacksTo(1).fireResistant()));
	
	public static final DeferredItem<CrystalComputerItem> POCKET_CRYSTAL_COMPUTER = ITEMS.register("pocket_crystal_computer",
			() -> new CrystalComputerItem(new Item.Properties().rarity(Rarity.UNCOMMON).stacksTo(1)));
	
	public static final DeferredItem<GDOItem> GDO = ITEMS.register("gdo",
			() -> new GDOItem(new Item.Properties().stacksTo(1)));
	
	public static final DeferredItem<AutoDialerItem> AUTO_DIALER = ITEMS.register("auto_dialer",
		() -> new AutoDialerItem(new Item.Properties().rarity(Rarity.EPIC).stacksTo(1).fireResistant()));
	
	/*public static final RegistryObject<DialerItem> ANCIENT_REMOTE = ITEMS.register("ancient_remote",
			() -> new DialerItem(new Item.Properties().stacksTo(1)));*/
	
	// Shielding
	public static final DeferredItem<Item> STARGATE_SHIELDING_RING = ITEMS.register("stargate_shielding_ring",
			() -> new Item(new Item.Properties().stacksTo(1)));
	
	// Irises
	public static final DeferredItem<StargateIrisItem> COPPER_IRIS = ITEMS.register("copper_iris",
			() -> new StargateIrisItem(new Item.Properties().stacksTo(1), StargateIrisItem.COPPER_IRIS, () -> CommonIrisConfig.copper_iris_durability.get()));
	public static final DeferredItem<StargateIrisItem> IRON_IRIS = ITEMS.register("iron_iris",
			() -> new StargateIrisItem(new Item.Properties().stacksTo(1), StargateIrisItem.IRON_IRIS, () -> CommonIrisConfig.iron_iris_durability.get()));
	public static final DeferredItem<StargateIrisItem> GOLDEN_IRIS = ITEMS.register("golden_iris",
			() -> new StargateIrisItem(new Item.Properties().stacksTo(1), StargateIrisItem.GOLD_IRIS, () -> CommonIrisConfig.gold_iris_durability.get()));
	public static final DeferredItem<StargateIrisItem> DIAMOND_IRIS = ITEMS.register("diamond_iris",
			() -> new StargateIrisItem(new Item.Properties().stacksTo(1), StargateIrisItem.DIAMOND_IRIS, () -> CommonIrisConfig.diamond_iris_durability.get()));
	public static final DeferredItem<StargateIrisItem> NETHERITE_IRIS = ITEMS.register("netherite_iris",
			() -> new StargateIrisItem(new Item.Properties().stacksTo(1).fireResistant(), StargateIrisItem.NETHERITE_IRIS, () -> CommonIrisConfig.netherite_iris_durability.get()));
	
	public static final DeferredItem<StargateIrisItem> NAQUADAH_IRIS = ITEMS.register("naquadah_iris",
			() -> new StargateIrisItem(new Item.Properties().stacksTo(1).fireResistant(), StargateIrisItem.NAQUADAH_IRIS, () -> CommonIrisConfig.naquadah_iris_durability.get()));
	public static final DeferredItem<StargateIrisItem> NAQUADAH_COPPER_IRIS = ITEMS.register("naquadah_copper_iris",
			() -> new StargateIrisItem(new Item.Properties().stacksTo(1).fireResistant(), StargateIrisItem.NAQUADAH_COPPER_ALLOY_IRIS, () -> CommonIrisConfig.naquadah_copper_alloy_iris_durability.get()));
	public static final DeferredItem<StargateIrisItem> NAQUADAH_IRON_IRIS = ITEMS.register("naquadah_iron_iris",
			() -> new StargateIrisItem(new Item.Properties().stacksTo(1).fireResistant(), StargateIrisItem.NAQUADAH_IRON_ALLOY_IRIS, () -> CommonIrisConfig.naquadah_iron_alloy_iris_durability.get()));
	public static final DeferredItem<StargateIrisItem> TRINIUM_IRIS = ITEMS.register("trinium_iris",
			() -> new StargateIrisItem(new Item.Properties().stacksTo(1), StargateIrisItem.TRINIUM_IRIS, () -> CommonIrisConfig.trinium_iris_durability.get()));

	public static final DeferredItem<StargateIrisItem> BRONZE_IRIS = ITEMS.register("bronze_iris",
			() -> new StargateIrisItem(new Item.Properties().stacksTo(1), StargateIrisItem.BRONZE_IRIS, () -> CommonIrisConfig.bronze_iris_durability.get()));
	public static final DeferredItem<StargateIrisItem> STEEL_IRIS = ITEMS.register("steel_iris",
			() -> new StargateIrisItem(new Item.Properties().stacksTo(1), StargateIrisItem.STEEL_IRIS, () -> CommonIrisConfig.steel_iris_durability.get()));
	
	/*public static final DeferredItem<BatteryItem> SMALL_NAQUADAH_BATTERY = ITEMS.register("small_naquadah_battery",
			() -> new BatteryItem(new Item.Properties().rarity(Rarity.RARE).stacksTo(1)));*/
	
	
	// Banner Patterns
	/*public static final DeferredItem<BannerPatternItem> EYE_OF_RA_BANNER_PATTERN = ITEMS.register("eye_of_ra_banner_pattern",
		() -> new BannerPatternItem(TagInit.BannerPatterns.EYE_OF_RA, (new Item.Properties()).stacksTo(1).rarity(Rarity.UNCOMMON)));*/
		
	
	public static void register(IEventBus eventBus)
	{
		ITEMS.register(eventBus);
		
		// Aliases
		ITEMS.addAlias(StargateJourney.sgjourneyLocation("transport_rings"), StargateJourney.sgjourneyLocation("goauld_transport_rings"));
		ITEMS.addAlias(StargateJourney.sgjourneyLocation("ring_panel"), StargateJourney.sgjourneyLocation("goauld_ring_panel"));
		
		ITEMS.addAlias(StargateJourney.sgjourneyLocation("ring_remote"), StargateJourney.sgjourneyLocation("goauld_ring_remote"));
	}
	
	public static Set<ItemAbility> ofItemAbilities(ItemAbility... actions)
	{
		return Stream.of(actions).collect(Collectors.toCollection(Sets::newIdentityHashSet));
	}
}
