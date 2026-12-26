package io.github.lo3chan.doomgate.common.compatibility.jei;

import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.constants.VanillaTypes;
import mezz.jei.api.recipe.RecipeType;
import mezz.jei.api.registration.*;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.RecipeManager;
import io.github.lo3chan.doomgate.StargateJourney;
import io.github.lo3chan.doomgate.common.init.BlockInit;
import io.github.lo3chan.doomgate.common.init.ItemInit;
import io.github.lo3chan.doomgate.common.init.TabInit;
import io.github.lo3chan.doomgate.common.recipe.CrystallizingRecipe;
import org.jetbrains.annotations.NotNull;

import javax.annotation.Nonnull;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@JeiPlugin
public class SGJourneyJEIPlugin implements IModPlugin
{
	private static final ResourceLocation PLUGIN_LOCATION = StargateJourney.sgjourneyLocation("jei_plugin");
	private static final int PLAYER_INVENTORY_SLOT_COUNT = 36;
	
	@Override
	public @NotNull ResourceLocation getPluginUid()
	{
		return PLUGIN_LOCATION;
	}

	@Override
	public void registerCategories(IRecipeCategoryRegistration registration)
	{
		
		registration.addRecipeCategories(new CrystallizingRecipeCategory.Crystallizer(registration.getJeiHelpers().getGuiHelper()));
		registration.addRecipeCategories(new CrystallizingRecipeCategory.AdvancedCrystallizer(registration.getJeiHelpers().getGuiHelper()));
	}
	
	@Override
	public void registerRecipes(@NotNull IRecipeRegistration registration)
	{
		RecipeManager recipeManager = Objects.requireNonNull(Minecraft.getInstance().level).getRecipeManager();
		
		
		// Crystallizer
		
		List<RecipeHolder<CrystallizingRecipe.Crystallizer>> crystallizerHolders = recipeManager.getAllRecipesFor(CrystallizingRecipe.Crystallizer.TYPE);
		ArrayList<CrystallizingRecipe.Crystallizer> crystallizerRecipes = new ArrayList<>();
		for(RecipeHolder<CrystallizingRecipe.Crystallizer> holder : crystallizerHolders)
		{
			crystallizerRecipes.add(holder.value());
		}
		registration.addRecipes(CrystallizingRecipeCategory.Crystallizer.TYPE, crystallizerRecipes);
		
		// Advanced Crystallizer

		List<RecipeHolder<CrystallizingRecipe.AdvancedCrystallizer>> advancedCrystallizerHolders = recipeManager.getAllRecipesFor(CrystallizingRecipe.AdvancedCrystallizer.TYPE);
		ArrayList<CrystallizingRecipe.AdvancedCrystallizer> advancedCrystallizerRecipes = new ArrayList<>();
		for(RecipeHolder<CrystallizingRecipe.AdvancedCrystallizer> holder : advancedCrystallizerHolders)
		{
			advancedCrystallizerRecipes.add(holder.value());
		}
		registration.addRecipes(CrystallizingRecipeCategory.AdvancedCrystallizer.TYPE, advancedCrystallizerRecipes);
		
		registration.getIngredientManager().removeIngredientsAtRuntime(VanillaTypes.ITEM_STACK, TabInit.getHiddenItems());
	}
	
	@Override
	public void registerRecipeCatalysts(@Nonnull IRecipeCatalystRegistration registration)
	{
		// Crystallizers
		
		
		// Crystallizers
		
		var crystallizerItem = BlockInit.CRYSTALLIZER.asItem();
		if(crystallizerItem != null)
			registration.addRecipeCatalyst(new ItemStack(crystallizerItem), CrystallizingRecipeCategory.Crystallizer.TYPE);
		
		var advancedCrystallizerItem = BlockInit.ADVANCED_CRYSTALLIZER.asItem();
		if(advancedCrystallizerItem != null)
			registration.addRecipeCatalyst(new ItemStack(advancedCrystallizerItem), CrystallizingRecipeCategory.AdvancedCrystallizer.TYPE);
	}
	
	@Override
	public void registerItemSubtypes(ISubtypeRegistration registration)
	{
		registration.registerSubtypeInterpreter(ItemInit.STARGATE_VARIANT_CRYSTAL.get(), SGJourneyItemSubtypeInterpreter.StargateVariant.INSTANCE);
		registration.registerSubtypeInterpreter(ItemInit.STARGATE_UPGRADE_CRYSTAL.get(), SGJourneyItemSubtypeInterpreter.StargateUpgrade.INSTANCE);
		
		
		registration.registerSubtypeInterpreter(BlockInit.SANDSTONE_CARTOUCHE.get().asItem(), SGJourneyItemSubtypeInterpreter.Cartouche.INSTANCE);
		registration.registerSubtypeInterpreter(BlockInit.RED_SANDSTONE_CARTOUCHE.get().asItem(), SGJourneyItemSubtypeInterpreter.Cartouche.INSTANCE);
		registration.registerSubtypeInterpreter(BlockInit.STONE_CARTOUCHE.get().asItem(), SGJourneyItemSubtypeInterpreter.Cartouche.INSTANCE);
		
		registration.registerSubtypeInterpreter(BlockInit.SANDSTONE_SYMBOL.get().asItem(), SGJourneyItemSubtypeInterpreter.SymbolBlock.INSTANCE);
		registration.registerSubtypeInterpreter(BlockInit.RED_SANDSTONE_SYMBOL.get().asItem(), SGJourneyItemSubtypeInterpreter.SymbolBlock.INSTANCE);
		registration.registerSubtypeInterpreter(BlockInit.STONE_SYMBOL.get().asItem(), SGJourneyItemSubtypeInterpreter.SymbolBlock.INSTANCE);
		
		registration.registerSubtypeInterpreter(BlockInit.GOAULD_TRANSPORT_RINGS.get().asItem(), SGJourneyItemSubtypeInterpreter.GenerationStep.INSTANCE);
		registration.registerSubtypeInterpreter(BlockInit.GOAULD_RING_PANEL.get().asItem(), SGJourneyItemSubtypeInterpreter.GenerationStep.INSTANCE);
		
		registration.registerSubtypeInterpreter(BlockInit.UNIVERSE_DHD.get().asItem(), SGJourneyItemSubtypeInterpreter.GenerationStep.INSTANCE);
		registration.registerSubtypeInterpreter(BlockInit.MILKY_WAY_DHD.get().asItem(), SGJourneyItemSubtypeInterpreter.GenerationStep.INSTANCE);
		registration.registerSubtypeInterpreter(BlockInit.PEGASUS_DHD.get().asItem(), SGJourneyItemSubtypeInterpreter.GenerationStep.INSTANCE);
		registration.registerSubtypeInterpreter(BlockInit.CLASSIC_DHD.get().asItem(), SGJourneyItemSubtypeInterpreter.GenerationStep.INSTANCE);
		registration.registerSubtypeInterpreter(BlockInit.ANDROMEDA_DHD.get().asItem(), SGJourneyItemSubtypeInterpreter.GenerationStep.INSTANCE);
		
		registration.registerSubtypeInterpreter(BlockInit.UNIVERSE_STARGATE.get().asItem(), SGJourneyItemSubtypeInterpreter.Stargate.INSTANCE);
		registration.registerSubtypeInterpreter(BlockInit.MILKY_WAY_STARGATE.get().asItem(), SGJourneyItemSubtypeInterpreter.Stargate.INSTANCE);
		registration.registerSubtypeInterpreter(BlockInit.PEGASUS_STARGATE.get().asItem(), SGJourneyItemSubtypeInterpreter.Stargate.INSTANCE);
		registration.registerSubtypeInterpreter(BlockInit.TOLLAN_STARGATE.get().asItem(), SGJourneyItemSubtypeInterpreter.Stargate.INSTANCE);
		registration.registerSubtypeInterpreter(BlockInit.CLASSIC_STARGATE.get().asItem(), SGJourneyItemSubtypeInterpreter.Stargate.INSTANCE);
		registration.registerSubtypeInterpreter(BlockInit.ANDROMEDA_STARGATE.get().asItem(), SGJourneyItemSubtypeInterpreter.Stargate.INSTANCE);
	}
	
	//TODO custom recipe transfer handlers
	@Override
	public void registerRecipeTransferHandlers(IRecipeTransferRegistration registration) {
		/*
		JEI contains "BUG"/missing feature that would allow transfer more than a single item for input slots
		https://github.com/mezz/JustEnoughItems/issues/3146
		Can be solved with own custom RecipeTransferHandler implementation
		 */
		
	}
}
