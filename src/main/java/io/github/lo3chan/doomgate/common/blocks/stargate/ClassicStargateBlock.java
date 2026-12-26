package io.github.lo3chan.doomgate.common.blocks.stargate;

import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerLevelAccess;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import io.github.lo3chan.doomgate.client.resourcepack.symbols.ClientPointOfOrigin;
import io.github.lo3chan.doomgate.client.resourcepack.symbols.ClientSymbols;
import io.github.lo3chan.doomgate.common.block_entities.stargate.AbstractStargateEntity;
import io.github.lo3chan.doomgate.common.block_entities.stargate.ClassicStargateEntity;
import io.github.lo3chan.doomgate.common.blocks.SpecialEngravableBlock;
import io.github.lo3chan.doomgate.common.blocks.stargate.shielding.AbstractShieldingBlock;
import io.github.lo3chan.doomgate.common.blockstates.Orientation;
import io.github.lo3chan.doomgate.common.blockstates.StargatePart;
import io.github.lo3chan.doomgate.common.config.CommonStargateConfig;
import io.github.lo3chan.doomgate.common.init.BlockEntityInit;
import io.github.lo3chan.doomgate.common.init.BlockInit;
import io.github.lo3chan.doomgate.common.init.ItemInit;
import io.github.lo3chan.doomgate.common.items.StargateUpgradeItem;
import io.github.lo3chan.doomgate.common.menu.graver.StargateEngravingMenu;
import io.github.lo3chan.doomgate.common.misc.ComponentHelper;
import io.github.lo3chan.doomgate.common.misc.Conversion;
import io.github.lo3chan.doomgate.common.misc.InventoryUtil;
import io.github.lo3chan.doomgate.common.misc.NetworkUtils;
import io.github.lo3chan.doomgate.common.sgjourney.PointOfOrigin;
import io.github.lo3chan.doomgate.common.sgjourney.Symbols;
import org.jetbrains.annotations.NotNull;

import javax.annotation.Nullable;
import java.util.List;
import java.util.Optional;

public class ClassicStargateBlock extends RotatingStargateBaseBlock implements SpecialEngravableBlock
{
	public ClassicStargateBlock(Properties properties)
	{
		super(properties, 8.0D, 0.0D);
	}
	
	@Nullable
	@Override
	public BlockEntity newBlockEntity(BlockPos pos, BlockState state) 
	{
		return new ClassicStargateEntity(pos, state);
	}
	
	@Override
	public AbstractStargateRingBlock getRing()
	{
		return BlockInit.CLASSIC_RING.get();
	}
	
	@Override
	public AbstractShieldingBlock getIris()
	{
		return BlockInit.CLASSIC_SHIELDING.get();
	}

	@Override
	public BlockState ringState()
	{
		return BlockInit.CLASSIC_RING.get().defaultBlockState();
	}
	
	public boolean upgradeStargate(Level level, BlockPos pos, Player player, InteractionHand hand)
	{
		if(!CommonStargateConfig.enable_classic_stargate_upgrades.get())
		{
			player.displayClientMessage(Component.translatable("block.doomgate.stargate.classic.upgrading_disabled"), true);
			return true;
		}
		
		ItemStack stack = player.getItemInHand(hand);
		Item item = stack.getItem();
		
		if(item instanceof StargateUpgradeItem upgrade)
		{
			Optional<AbstractStargateBaseBlock> baseBlock = upgrade.getStargateBaseBlock(stack);
			
			if(!baseBlock.isPresent())
			{
				player.displayClientMessage(Component.translatable("block.doomgate.stargate.classic.invalid_upgrade"), true);
				return true;
			}
			
			CompoundTag tag = new CompoundTag();

			BlockEntity oldEntity = level.getBlockEntity(pos);
			if(oldEntity instanceof AbstractStargateEntity<?> stargate)
			{
				if(stargate.isConnected())
				{
					player.displayClientMessage(Component.translatable("block.doomgate.stargate.classic.connected_during_upgrade"), true);
					return true;
				}
				
				if(!level.isClientSide())
					tag = stargate.serializeStargateInfo(new CompoundTag(), level.getServer().registryAccess());
			}
			
			Direction direction = level.getBlockState(pos).getValue(FACING);
			Orientation orientation = level.getBlockState(pos).getValue(ORIENTATION);
			
			// Check if there's enough space for the Stargate (Not all Stargates have the same size)
			for(StargatePart part : baseBlock.get().getParts())
			{
				BlockState partState = level.getBlockState(part.getRingPos(pos, direction, orientation));
				if(!part.equals(StargatePart.BASE) && (!partState.canBeReplaced() && !(partState.getBlock() instanceof AbstractStargateBlock)))
				{
					player.displayClientMessage(Component.translatable("block.doomgate.stargate.not_enough_space"), true);
					return true;
				}
			}
			
			if(oldEntity instanceof AbstractStargateEntity<?> stargate)
				stargate.markItemAsDropped(); // Prevents Stargate duplication
			
			if(level.getBlockState(pos).getBlock() instanceof AbstractStargateBaseBlock oldBaseBlock)
			{
				for(StargatePart part : oldBaseBlock.getParts())
				{
					level.setBlock(part.getRingPos(pos, direction, orientation), Blocks.AIR.defaultBlockState(), 3);
				}
				
				for(StargatePart part : baseBlock.get().getParts())
				{
					if(!part.equals(StargatePart.BASE))
					{
						level.setBlock(part.getRingPos(pos, direction, orientation), 
								baseBlock.get().getRing().defaultBlockState()
								.setValue(AbstractStargateRingBlock.PART, part)
								.setValue(AbstractStargateRingBlock.FACING, direction)
								.setValue(AbstractStargateRingBlock.ORIENTATION, orientation), 3);
					}
				}
				
				level.setBlock(pos, baseBlock.get().defaultBlockState()
						.setValue(AbstractStargateRingBlock.FACING, direction)
						.setValue(AbstractStargateRingBlock.ORIENTATION, orientation), 3);
				
				BlockEntity newEntity = level.getBlockEntity(pos);
				if(newEntity instanceof AbstractStargateEntity<?> stargate)
				{
					if(!level.isClientSide())
					{
						stargate.deserializeStargateInfo(tag, level.getServer().registryAccess(), true);
						stargate.addStargateToNetwork();
					}
				}
				
				if(!player.isCreative())
					stack.shrink(1);
			}
			
			return true;
		}
		
		return false;
	}
	
	@Override
	public ItemInteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hitResult)
	{
		if(player.getItemInHand(hand).is(ItemInit.STARGATE_UPGRADE_CRYSTAL.get()))
			return upgradeStargate(level, pos, player, hand) ? ItemInteractionResult.SUCCESS : ItemInteractionResult.FAIL;
		
		return super.useItemOn(stack, state, level, pos, player, hand, hitResult);
	}
	
	@Nullable
    @Override
    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState state, BlockEntityType<T> type)
	{
		return createTickerHelper(type, BlockEntityInit.CLASSIC_STARGATE.get(), ClassicStargateEntity::tick);
    }
	
    @Override
    public void appendHoverText(ItemStack stack, Item.TooltipContext context, List<Component> tooltipComponents, TooltipFlag tooltipFlag)
    {
		CompoundTag blockEntityTag = InventoryUtil.getBlockEntityTag(stack);
		
		ResourceKey<PointOfOrigin> pointOfOrigin = null;
		ResourceKey<Symbols> symbols = null;
		
		if(blockEntityTag != null)
		{
			if(blockEntityTag.contains(AbstractStargateEntity.POINT_OF_ORIGIN))
				pointOfOrigin = Conversion.stringToPointOfOrigin(blockEntityTag.getString(AbstractStargateEntity.POINT_OF_ORIGIN));
			
			if(blockEntityTag.contains(AbstractStargateEntity.SYMBOLS))
				symbols = Conversion.stringToSymbols(blockEntityTag.getString(AbstractStargateEntity.SYMBOLS));
		}
		
		tooltipComponents.add(ClientPointOfOrigin.translationComponent(pointOfOrigin, ComponentHelper.ERROR).withStyle(ChatFormatting.DARK_PURPLE));
		tooltipComponents.add(ClientSymbols.translationComponent(symbols, ComponentHelper.ERROR).withStyle(ChatFormatting.LIGHT_PURPLE));
		
		super.appendHoverText(stack, context, tooltipComponents, tooltipFlag);
    }
	
	protected void openStargateGravingMenu(Level level, BlockPos pos, BlockState state, @Nullable Player player)
	{
		if(getStargate(level, pos, state) instanceof ClassicStargateEntity classicStargate)
		{
			MenuProvider containerProvider = new MenuProvider()
			{
				@Override
				public @NotNull Component getDisplayName()
				{
					return Component.empty();
				}
				
				@Override
				public AbstractContainerMenu createMenu(int windowId, @NotNull Inventory playerInventory, @NotNull Player playerEntity)
				{
					return new StargateEngravingMenu.Classic(windowId, playerInventory, classicStargate, ContainerLevelAccess.create(level, pos));
				}
			};
			NetworkUtils.openMenu((ServerPlayer) player, containerProvider, classicStargate.getBlockPos());
		}
	}
	
	@Override
	public InteractionResult onGraverUsed(Level level, BlockPos pos, @Nullable Player player, InteractionHand hand, ItemStack graverStack)
	{
		if(!level.isClientSide())
			openStargateGravingMenu(level, pos, level.getBlockState(pos), player);
		
		return InteractionResult.PASS;
	}
	
	@Override
	public void setPointOfOrigin(Level level, BlockPos pos, BlockState state, ResourceKey<PointOfOrigin> pointOfOrigin)
	{
		AbstractStargateEntity<?> stargate = getStargate(level, pos, state);
		if(stargate != null)
		{
			stargate.symbolInfo().setPointOfOrigin(pointOfOrigin);
			stargate.setChanged();
			stargate.updateClient();
		}
	}
	
	@Override
	public @Nullable ResourceKey<PointOfOrigin> getPointOfOrigin(Level level, BlockPos pos, BlockState state)
	{
		AbstractStargateEntity<?> stargate = getStargate(level, pos, state);
		
		if(stargate != null)
			return stargate.symbolInfo().pointOfOrigin();
		
		return null;
	}
	
	@Override
	public void setSymbols(Level level, BlockPos pos, BlockState state, ResourceKey<Symbols> symbols)
	{
		AbstractStargateEntity<?> stargate = getStargate(level, pos, state);
		if(stargate != null)
		{
			stargate.symbolInfo().setSymbols(symbols);
			stargate.setChanged();
			stargate.updateClient();
		}
	}
	
	@Override
	public @Nullable ResourceKey<Symbols> getSymbols(Level level, BlockPos pos, BlockState state)
	{
		AbstractStargateEntity<?> stargate = getStargate(level, pos, state);
		
		if(stargate != null)
			return stargate.symbolInfo().symbols();
		
		return null;
	}
}
