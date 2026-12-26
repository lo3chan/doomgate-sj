package io.github.lo3chan.doomgate.compat.emi;

import dev.emi.emi.api.EmiEntrypoint;
import dev.emi.emi.api.EmiPlugin;
import dev.emi.emi.api.EmiRegistry;
import net.minecraft.client.Minecraft;
import net.minecraft.core.HolderLookup;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.RecipeManager;
import dev.emi.emi.api.stack.EmiStack;
import io.github.lo3chan.doomgate.common.init.BlockInit;
import io.github.lo3chan.doomgate.common.init.RecipeTypeInit;
import io.github.lo3chan.doomgate.common.recipe.CrystallizingRecipe;
import io.github.lo3chan.doomgate.common.recipe.LiquidizingRecipe;

/**
 * Fork-native EMI plugin (EMI 1.1.24, NeoForge 1.21.1).
 * Discovered by EMI's ModFileScanData @EmiEntrypoint scan; the main mod never
 * references this package, so the class is not loaded when EMI is absent.
 */
@EmiEntrypoint
public class DoomgateEmiPlugin implements EmiPlugin
{
	@Override
	public void register(EmiRegistry registry)
	{
		registry.addCategory(DoomgateEmiCategories.CRYSTALLIZING);
		registry.addCategory(DoomgateEmiCategories.ADVANCED_CRYSTALLIZING);
		registry.addCategory(DoomgateEmiCategories.NAQUADAH_LIQUIDIZING);
		registry.addCategory(DoomgateEmiCategories.HEAVY_NAQUADAH_LIQUIDIZING);

		registry.addWorkstation(DoomgateEmiCategories.CRYSTALLIZING, EmiStack.of(BlockInit.CRYSTALLIZER.get()));
		registry.addWorkstation(DoomgateEmiCategories.ADVANCED_CRYSTALLIZING, EmiStack.of(BlockInit.ADVANCED_CRYSTALLIZER.get()));
		registry.addWorkstation(DoomgateEmiCategories.NAQUADAH_LIQUIDIZING, EmiStack.of(BlockInit.NAQUADAH_LIQUIDIZER.get()));
		registry.addWorkstation(DoomgateEmiCategories.HEAVY_NAQUADAH_LIQUIDIZING, EmiStack.of(BlockInit.HEAVY_NAQUADAH_LIQUIDIZER.get()));

		Minecraft minecraft = Minecraft.getInstance();
		RecipeManager recipeManager = registry.getRecipeManager();
		if(recipeManager == null)
			return;
		HolderLookup.Provider registryAccess = minecraft.level != null ? minecraft.level.registryAccess() : null;
		if(registryAccess == null)
			return;

		// Crystallizer
		for(RecipeHolder<CrystallizingRecipe.Crystallizer> holder : recipeManager.getAllRecipesFor(RecipeTypeInit.CRYSTALLIZING_TYPE.get()))
		{
			registry.addRecipe(new CrystallizingEmiRecipe(DoomgateEmiCategories.CRYSTALLIZING, holder,
					DoomgateEmiCategories.CRYSTALLIZER_TEXTURE, registryAccess));
		}

		// Advanced Crystallizer
		for(RecipeHolder<CrystallizingRecipe.AdvancedCrystallizer> holder : recipeManager.getAllRecipesFor(RecipeTypeInit.ADVANCED_CRYSTALLIZING_TYPE.get()))
		{
			registry.addRecipe(new CrystallizingEmiRecipe(DoomgateEmiCategories.ADVANCED_CRYSTALLIZING, holder,
					DoomgateEmiCategories.ADVANCED_CRYSTALLIZER_TEXTURE, registryAccess));
		}

		// Naquadah Liquidizer
		for(RecipeHolder<LiquidizingRecipe.NaquadahLiquidizer> holder : recipeManager.getAllRecipesFor(RecipeTypeInit.LIQUIDIZING_TYPE.get()))
		{
			registry.addRecipe(new LiquidizingEmiRecipe(DoomgateEmiCategories.NAQUADAH_LIQUIDIZING, holder,
					DoomgateEmiCategories.LIQUIDIZER_TEXTURE));
		}

		// Heavy Naquadah Liquidizer
		for(RecipeHolder<LiquidizingRecipe.HeavyNaquadahLiquidizer> holder : recipeManager.getAllRecipesFor(RecipeTypeInit.HEAVY_LIQUIDIZING_TYPE.get()))
		{
			registry.addRecipe(new LiquidizingEmiRecipe(DoomgateEmiCategories.HEAVY_NAQUADAH_LIQUIDIZING, holder,
					DoomgateEmiCategories.HEAVY_LIQUIDIZER_TEXTURE));
		}
	}
}
