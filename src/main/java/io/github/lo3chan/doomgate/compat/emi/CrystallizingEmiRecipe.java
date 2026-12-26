package io.github.lo3chan.doomgate.compat.emi;

import dev.emi.emi.api.recipe.BasicEmiRecipe;
import dev.emi.emi.api.recipe.EmiRecipeCategory;
import dev.emi.emi.api.stack.EmiIngredient;
import dev.emi.emi.api.stack.EmiStack;
import dev.emi.emi.api.widget.WidgetHolder;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.NonNullList;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.level.material.Fluid;
import net.neoforged.neoforge.fluids.FluidStack;
import io.github.lo3chan.doomgate.common.recipe.CrystallizingRecipe;

/**
 * EMI wrapper for both crystallizer recipe types (crystallizing and advanced_crystallizing).
 */
public class CrystallizingEmiRecipe extends BasicEmiRecipe
{
	private final RecipeHolder<? extends CrystallizingRecipe> holder;
	private final CrystallizingRecipe recipe;
	private final net.minecraft.resources.ResourceLocation texture;
	private final EmiIngredient fluidInput;
	private final EmiIngredient baseInput;
	private final EmiIngredient primaryInput;
	private final EmiIngredient secondaryInput;
	private final EmiStack output;

	public CrystallizingEmiRecipe(EmiRecipeCategory category, RecipeHolder<? extends CrystallizingRecipe> holder,
			net.minecraft.resources.ResourceLocation texture, HolderLookup.Provider registryAccess)
	{
		super(category, holder.id(), 176, 85);
		this.holder = holder;
		this.recipe = holder.value();
		this.texture = texture;

		FluidStack fluidStack = recipe.getInputFluid();
		Fluid fluid = fluidStack.getFluid();
		this.fluidInput = EmiStack.of(fluid, fluidStack.getAmount());

		NonNullList<Ingredient> ingredients = recipe.getIngredients();
		Ingredient baseIngredient = ingredients.get(0);
		Ingredient primaryIngredient = ingredients.get(1);
		Ingredient secondaryIngredient = ingredients.get(2);

		this.baseInput = EmiIngredient.of(baseIngredient, recipe.getAmountInSlot(0));
		this.primaryInput = EmiIngredient.of(primaryIngredient, recipe.getAmountInSlot(1));
		this.secondaryInput = EmiIngredient.of(secondaryIngredient, recipe.getAmountInSlot(2));

		ItemStack result = recipe.getResultItem(registryAccess);
		this.output = EmiStack.of(result);

		this.inputs.add(fluidInput);
		this.inputs.add(baseInput);
		if(recipe.depletePrimary())
			this.inputs.add(primaryInput);
		else
			this.catalysts.add(primaryInput);

		if(recipe.depleteSecondary())
			this.inputs.add(secondaryInput);
		else
			this.catalysts.add(secondaryInput);

		this.outputs.add(output);
	}

	@Override
	public void addWidgets(WidgetHolder widgets)
	{
		long fluidAmount = recipe.getInputFluid().getAmount();
		widgets.addTexture(texture, 0, 0, 176, 85, 0, 0);
		widgets.addTank(fluidInput, 34, 17, 16, 52, (int) fluidAmount);

		// Upper slot (crystal base)
		widgets.addSlot(baseInput, 71, 17);
		// Lower left slot (primary ingredient)
		widgets.addSlot(primaryInput, 55, 53).catalyst(!recipe.depletePrimary());
		// Lower right slot (secondary ingredient)
		widgets.addSlot(secondaryInput, 87, 53).catalyst(!recipe.depleteSecondary());
		// Result slot
		widgets.addSlot(output, 112, 36).recipeContext(this);
	}

	@Override
	public RecipeHolder<?> getBackingRecipe()
	{
		return holder;
	}
}
