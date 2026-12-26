package io.github.lo3chan.doomgate.compat.emi;

import dev.emi.emi.api.recipe.BasicEmiRecipe;
import dev.emi.emi.api.recipe.EmiRecipeCategory;
import dev.emi.emi.api.stack.EmiIngredient;
import dev.emi.emi.api.stack.EmiStack;
import dev.emi.emi.api.widget.WidgetHolder;
import net.minecraft.core.NonNullList;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.neoforged.neoforge.fluids.FluidStack;
import io.github.lo3chan.doomgate.common.recipe.LiquidizingRecipe;

/**
 * EMI wrapper for both liquidizer recipe types (naquadah_liquidizing and naquadah_heavy_liquidizing).
 */
public class LiquidizingEmiRecipe extends BasicEmiRecipe
{
	private final RecipeHolder<? extends LiquidizingRecipe> holder;
	private final LiquidizingRecipe recipe;
	private final EmiIngredient fluidInput;
	private final EmiIngredient itemInput;
	private final EmiStack fluidOutput;
	private final net.minecraft.resources.ResourceLocation texture;

	public LiquidizingEmiRecipe(EmiRecipeCategory category, RecipeHolder<? extends LiquidizingRecipe> holder,
			net.minecraft.resources.ResourceLocation texture)
	{
		super(category, holder.id(), 176, 85);
		this.holder = holder;
		this.recipe = holder.value();
		this.texture = texture;

		FluidStack in = recipe.getInputFluid();
		this.fluidInput = EmiStack.of(in.getFluid(), in.getAmount());

		NonNullList<Ingredient> ingredients = recipe.getIngredients();
		this.itemInput = EmiIngredient.of(ingredients.get(0));

		FluidStack out = recipe.getOutputFluid();
		this.fluidOutput = EmiStack.of(out.getFluid(), out.getAmount());

		this.inputs.add(fluidInput);
		this.inputs.add(itemInput);
		this.outputs.add(fluidOutput);
	}

	@Override
	public void addWidgets(WidgetHolder widgets)
	{
		widgets.addTexture(texture, 0, 0, 176, 85, 0, 0);
		// Input tank
		widgets.addTank(fluidInput, 34, 17, 16, 52, recipe.getInputFluid().getAmount());
		// Upper item slot
		widgets.addSlot(itemInput, 62, 17);
		// Output tank
		widgets.addTank(fluidOutput, 90, 17, 16, 52, recipe.getOutputFluid().getAmount()).recipeContext(this);
	}

	@Override
	public RecipeHolder<?> getBackingRecipe()
	{
		return holder;
	}
}
