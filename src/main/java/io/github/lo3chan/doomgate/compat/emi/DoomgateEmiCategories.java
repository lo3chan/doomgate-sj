package io.github.lo3chan.doomgate.compat.emi;

import dev.emi.emi.api.recipe.EmiRecipeCategory;
import dev.emi.emi.api.stack.EmiStack;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import io.github.lo3chan.doomgate.StargateJourney;
import io.github.lo3chan.doomgate.common.init.BlockInit;

/**
 * EMI recipe categories for Doomgate's custom machine recipes.
 * IDs mirror the recipe type IDs (doomgate:crystallizing, etc.) and
 * textures reuse the existing JEI category backgrounds.
 */
public final class DoomgateEmiCategories
{
	public static final ResourceLocation CRYSTALLIZER_TEXTURE = StargateJourney.sgjourneyLocation("textures/gui/jei/crystallizer_gui.png");
	public static final ResourceLocation ADVANCED_CRYSTALLIZER_TEXTURE = StargateJourney.sgjourneyLocation("textures/gui/jei/advanced_crystallizer_gui.png");

	public static final EmiRecipeCategory CRYSTALLIZING = category(
			"crystallizing", BlockInit.CRYSTALLIZER.get().asItem(), "block.doomgate.crystallizer");
	public static final EmiRecipeCategory ADVANCED_CRYSTALLIZING = category(
			"advanced_crystallizing", BlockInit.ADVANCED_CRYSTALLIZER.get().asItem(), "block.doomgate.advanced_crystallizer");

	private DoomgateEmiCategories() {}

	private static EmiRecipeCategory category(String path, net.minecraft.world.level.ItemLike icon, String titleKey)
	{
		return new EmiRecipeCategory(StargateJourney.sgjourneyLocation(path), EmiStack.of(icon))
		{
			@Override
			public Component getName()
			{
				return Component.translatable(titleKey);
			}
		};
	}
}
