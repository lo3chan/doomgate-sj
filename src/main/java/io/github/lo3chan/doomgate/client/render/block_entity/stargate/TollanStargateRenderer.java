package io.github.lo3chan.doomgate.client.render.block_entity.stargate;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import io.github.lo3chan.doomgate.client.models.block_entity.TollanStargateModel;
import io.github.lo3chan.doomgate.client.resourcepack.stargate_variant.TollanStargateVariant;
import io.github.lo3chan.doomgate.common.block_entities.stargate.TollanStargateEntity;
import io.github.lo3chan.doomgate.common.blocks.stargate.AbstractStargateBaseBlock;
import io.github.lo3chan.doomgate.common.blocks.stargate.AbstractStargateBlock;
import io.github.lo3chan.doomgate.common.blockstates.Orientation;

public class TollanStargateRenderer extends AbstractStargateRenderer<TollanStargateEntity, TollanStargateVariant, TollanStargateModel>
{
	/*public static final int WORMHOLE_R = 50;
	public static final int WORMHOLE_G = 100;
	public static final int WORMHOLE_B = 240;
	public static final int WORMHOLE_ALPHA = 255;*/
	
	public TollanStargateRenderer(BlockEntityRendererProvider.Context context)
	{
		super(context, new TollanStargateModel(), 0.125F, true, 38F);
	}

	@Override
	public void render(TollanStargateEntity stargate, float partialTick, PoseStack stack,
	                   MultiBufferSource source, int combinedLight, int combinedOverlay)
	{
		TollanStargateVariant stargateVariant = this.stargateModel.getClientVariant(stargate);
		
		BlockState blockstate = stargate.getBlockState();
		Direction facing = blockstate.getValue(AbstractStargateBlock.FACING);
		Vec3 center = stargate.getRelativeCenter();
		Orientation orientation = blockstate.getValue(AbstractStargateBaseBlock.ORIENTATION);
	    
	    this.renderCover(stargate, stack, source, combinedLight, combinedOverlay);
		
        stack.pushPose();
        
        double shiftBase = orientation.getIndex() *  0.5;
		double shiftX = center.x();
        double shiftY = center.y();
		double shiftZ = center.z();
        
		if(orientation != Orientation.REGULAR)
		{
			if(facing.getAxis() == Direction.Axis.X)
				shiftX += facing.getAxisDirection().getStep() * shiftBase;
			else
				shiftZ += facing.getAxisDirection().getStep() * shiftBase;
			
		}
        stack.translate(shiftX, shiftY, shiftZ);
        
        stack.mulPose(Axis.YP.rotationDegrees(-facing.toYRot()));
        
        if(orientation == Orientation.UPWARD)
            stack.mulPose(Axis.XP.rotationDegrees(-90));
        else if(orientation == Orientation.DOWNWARD)
            stack.mulPose(Axis.XP.rotationDegrees(90));
        
        this.stargateModel.renderStargate(stargate, stargateVariant, partialTick, stack, source, combinedLight, combinedOverlay);
		
        this.renderWormhole(stargate, stargateVariant, stack, source, partialTick, combinedLight, combinedOverlay);
		
	    stack.popPose();
	}
	
}
