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

		registry.addWorkstation(DoomgateEmiCategories.CRYSTALLIZING, EmiStack.of(BlockInit.CRYSTALLIZER.get()));
		registry.addWorkstation(DoomgateEmiCategories.ADVANCED_CRYSTALLIZING, EmiStack.of(BlockInit.ADVANCED_CRYSTALLIZER.get()));

		Minecraft minecraft = Minecraft.getInstance();
		RecipeManager recipeManager = registry.getRecipeManager();
		HolderLookup.Provider registryAccess = minecraft.level.registryAccess();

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

	}
}
