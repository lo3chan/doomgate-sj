package io.github.lo3chan.doomgate.client.render.block_entity.stargate;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import io.github.lo3chan.doomgate.client.models.block_entity.AndromedaStargateModel;
import io.github.lo3chan.doomgate.client.resourcepack.stargate_variant.AndromedaStargateVariant;
import io.github.lo3chan.doomgate.common.block_entities.stargate.AndromedaStargateEntity;
import io.github.lo3chan.doomgate.common.blocks.stargate.AbstractStargateBaseBlock;
import io.github.lo3chan.doomgate.common.blocks.stargate.AbstractStargateBlock;
import io.github.lo3chan.doomgate.common.blockstates.Orientation;

public class AndromedaStargateRenderer extends AbstractStargateRenderer<AndromedaStargateEntity, AndromedaStargateVariant, AndromedaStargateModel>
{
	public AndromedaStargateRenderer(BlockEntityRendererProvider.Context context)
	{
		super(context, new AndromedaStargateModel(), 0.25F, false, 84F);
	}
	
	@Override
	public void render(AndromedaStargateEntity stargate, float partialTick, PoseStack stack,
	                   MultiBufferSource source, int combinedLight, int combinedOverlay)
	{
		AndromedaStargateVariant stargateVariant = this.stargateModel.getClientVariant(stargate);
		
		BlockState blockstate = stargate.getBlockState();
		float facing = blockstate.getValue(AbstractStargateBlock.FACING).toYRot();
		Vec3 center = stargate.getRelativeCenter();
		Orientation orientation = blockstate.getValue(AbstractStargateBaseBlock.ORIENTATION);
	    
	    this.renderCover(stargate, stack, source, combinedLight, combinedOverlay);
		
        stack.pushPose();
		stack.translate(center.x(), center.y(), center.z());
        stack.mulPose(Axis.YP.rotationDegrees(-facing));
        
        if(orientation == Orientation.UPWARD)
            stack.mulPose(Axis.XP.rotationDegrees(-90));
        else if(orientation == Orientation.DOWNWARD)
            stack.mulPose(Axis.XP.rotationDegrees(90));
        
		//stack.translate(0, -0.15, 0);
        
        this.stargateModel.renderStargate(stargate, stargateVariant, partialTick, stack, source, combinedLight, combinedOverlay);

		irisModel.renderIris(stargate, stack, source, combinedLight, combinedOverlay, stargate.irisInfo().getIrisProgress(partialTick));
		
        this.renderWormhole(stargate, stargateVariant, stack, source, partialTick, combinedLight, combinedOverlay);
		
        //shieldModel.renderShield(stargate, stack, source, combinedLight, combinedOverlay); //TODO Check if these things render correctly with Oculus
		
	    stack.popPose();
	}
	
}
