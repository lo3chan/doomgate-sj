package io.github.lo3chan.doomgate.client.screens.dhd;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Renderable;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;
import net.neoforged.neoforge.network.PacketDistributor;
import io.github.lo3chan.doomgate.client.screens.SGJourneyMenuScreen;
import io.github.lo3chan.doomgate.common.config.ClientDHDConfig;
import io.github.lo3chan.doomgate.common.menu.dhd.AbstractDHDMenu;
import io.github.lo3chan.doomgate.common.packets.ServerboundDHDUpdatePacket;
import org.jetbrains.annotations.NotNull;

public abstract class AbstractDHDScreen<T extends AbstractDHDMenu<?>> extends SGJourneyMenuScreen<T>
{
	private final ResourceLocation texture;
	
	public static final Component SYMBOLS_TO_NUMBERS = Component.translatable("tooltip.doomgate.dhd.symbols_to_numbers");
	public static final Component NUMBERS_TO_SYMBOLS = Component.translatable("tooltip.doomgate.dhd.numbers_to_symbols");
	
	public AbstractDHDScreen(T menu, Inventory playerInventory, Component title, ResourceLocation texture)
	{
        super(menu, title);
        this.imageWidth = 192;
        this.imageHeight = 192;
        
        this.texture = texture;
    }
	
	public void engageStargate()
	{
		PacketDistributor.sendToServer(new ServerboundDHDUpdatePacket(menu.blockEntity.getBlockPos(), -1));
	}
	
	public void encodeSymbol(int symbol)
	{
		PacketDistributor.sendToServer(new ServerboundDHDUpdatePacket(menu.blockEntity.getBlockPos(), symbol));
	}
	
	@Override
	public boolean isPauseScreen()
	{
		return false;
	}

    @Override
    public void render(@NotNull GuiGraphics graphics, int mouseX, int mouseY, float delta)
    {
        renderBackground(graphics, mouseY, mouseY, delta);
		
		RenderSystem.setShader(GameRenderer::getPositionTexShader);
		RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
		RenderSystem.setShaderTexture(0, texture);
		
		graphics.blit(texture, leftPos, topPos, 0, 0, imageWidth, imageHeight);
		
		RenderSystem.disableDepthTest();
		for(Renderable renderable : this.renderables)
		{
			renderable.render(graphics, mouseX, mouseY, delta);
		}
		
		PoseStack posestack = graphics.pose();
		posestack.pushPose();
		posestack.translate((float) leftPos, (float) topPos, 0.0F);
		RenderSystem.applyModelViewMatrix();
		
		graphics.drawCenteredString(font, ClientDHDConfig.dhd_symbols_numbers.get() ? SYMBOLS_TO_NUMBERS : NUMBERS_TO_SYMBOLS, imageWidth / 2, imageHeight + 1, 0xFFFFFF);
		
		posestack.popPose();
		RenderSystem.applyModelViewMatrix();
		RenderSystem.enableDepthTest();
    }
}
