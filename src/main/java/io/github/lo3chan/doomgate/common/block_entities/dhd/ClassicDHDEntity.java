package io.github.lo3chan.doomgate.common.block_entities.dhd;

import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.state.BlockState;
import io.github.lo3chan.doomgate.common.block_entities.StructureGenEntity;
import io.github.lo3chan.doomgate.common.config.CommonDHDConfig;
import io.github.lo3chan.doomgate.common.config.SyncedConfig;
import io.github.lo3chan.doomgate.common.init.BlockEntityInit;
import io.github.lo3chan.doomgate.common.init.ItemInit;
import io.github.lo3chan.doomgate.common.init.SoundInit;
import io.github.lo3chan.doomgate.common.sgjourney.PointOfOrigin;
import io.github.lo3chan.doomgate.common.sgjourney.Symbols;
import io.github.lo3chan.doomgate.common.sgjourney.dhd.classic.ClassicBlockEntityDHD;
import org.jetbrains.annotations.NotNull;

public class ClassicDHDEntity extends CrystalDHDEntity<ClassicBlockEntityDHD>
{
	public ClassicDHDEntity(BlockPos pos, BlockState state)
	{
		super(BlockEntityInit.CLASSIC_DHD.get(), pos, state);
	}
	
	@Override
	public void loadAdditional(CompoundTag tag, HolderLookup.Provider registries)
	{
		super.loadAdditional(tag, registries);
		
		symbolInfo().loadFromCompoundTag(tag, POINT_OF_ORIGIN, SYMBOLS);
	}
	
	@Override
	protected void saveAdditional(@NotNull CompoundTag tag, HolderLookup.Provider registries)
	{
		super.saveAdditional(tag, registries);
		
		symbolInfo().saveToCompoundTag(tag, POINT_OF_ORIGIN, SYMBOLS);
	}
	
	protected long buttonPressEnergyCost()
	{
		return CommonDHDConfig.classic_dhd_button_press_energy_cost.get();
	}
	
	@Override
	public long getEnergyCapacity()
	{
		return SyncedConfig.classic_dhd_energy_buffer_capacity.get();
	}
	
	@Override
	public long getMaxEnergyReceive()
	{
		return CommonDHDConfig.classic_dhd_max_energy_receive.get();
	}
	
	@Override
	public long maxEnergyTransfer()
	{
		return this.maxEnergyTransfer < 0 ? CommonDHDConfig.classic_dhd_max_energy_extract.get() : this.maxEnergyTransfer;
	}

	@Override
	protected SoundEvent getEnterSound()
	{
		return SoundInit.CLASSIC_DHD_ENTER.get();
	}

	@Override
	protected SoundEvent getPressSound()
	{
		return SoundInit.CLASSIC_DHD_PRESS.get();
	}
	
	@Override
	protected void generateEnergyCore()
	{
		// Port-2b: naquadah generator core/fuel rod removed; inert brass placeholder (power-free default, see StargateJourneyConfig).
		energyItemHandler.setStackInSlot(0, brassIngot());
		energyItemHandler.setStackInSlot(1, brassIngot());
	}

	private static ItemStack brassIngot()
	{
		return new ItemStack(BuiltInRegistries.ITEM.getOptional(ResourceLocation.fromNamespaceAndPath("create", "brass_ingot")).orElse(Items.IRON_INGOT));
	}
	
	@Override
	protected ClassicBlockEntityDHD fetchDHD()
	{
		return new ClassicBlockEntityDHD(this);
	}
	
	//============================================================================================
	//*****************************************Generation*****************************************
	//============================================================================================
	
	@Override
	public void generateAdditional(StructureGenEntity.Step generationStep)
	{
		if(generationStep == StructureGenEntity.Step.SETUP) // Set empty symbols before it's generated in a structure
		{
			if(!PointOfOrigin.isValid(level.getServer(), symbolInfo().pointOfOrigin()))
				symbolInfo().setPointOfOrigin(null);
			
			if(!Symbols.isValid(level.getServer(), symbolInfo().symbols()))
				symbolInfo().setSymbols(null);
		}
		else if(hasStargate()) // Copy from connected Stargate
			setSymbolsFromStargate();
		else // Generate from Dimension
			setLocalSymbols();
		
		crystalCache.recalculateCrystals();
	}
	
	@Override
	protected void generateCrystals()
	{
		crystalHandler.setStackInSlot(0, new ItemStack(ItemInit.LARGE_CONTROL_CRYSTAL.get()));
		crystalHandler.setStackInSlot(1, new ItemStack(ItemInit.ENERGY_CRYSTAL.get()));
		crystalHandler.setStackInSlot(2, new ItemStack(ItemInit.COMMUNICATION_CRYSTAL.get()));
		crystalHandler.setStackInSlot(3, new ItemStack(ItemInit.ENERGY_CRYSTAL.get()));
		crystalHandler.setStackInSlot(5, new ItemStack(ItemInit.ENERGY_CRYSTAL.get()));
		crystalHandler.setStackInSlot(7, new ItemStack(ItemInit.TRANSFER_CRYSTAL.get()));
	}
}
