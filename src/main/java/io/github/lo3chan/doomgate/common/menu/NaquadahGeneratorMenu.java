package io.github.lo3chan.doomgate.common.menu;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ContainerLevelAccess;
import net.neoforged.neoforge.items.IItemHandler;
import net.neoforged.neoforge.items.SlotItemHandler;
import io.github.lo3chan.doomgate.common.block_entities.tech.NaquadahGeneratorEntity;
import io.github.lo3chan.doomgate.common.init.BlockInit;
import io.github.lo3chan.doomgate.common.init.MenuInit;

public class NaquadahGeneratorMenu extends EnergyBlockMenu<NaquadahGeneratorEntity>
{
	public NaquadahGeneratorMenu(int containerId, Inventory inventory, FriendlyByteBuf extraData)
	{
		this(containerId, inventory, (NaquadahGeneratorEntity) inventory.player.level().getBlockEntity(extraData.readBlockPos()));
	}
	
	public NaquadahGeneratorMenu(int containerId, Inventory inventory, NaquadahGeneratorEntity blockEntity)
	{
		super(MenuInit.NAQUADAH_GENERATOR.get(), containerId, inventory, blockEntity);
		checkContainerSize(inventory, 1);
	
		addPlayerInventory(inventory, 8, 86);
		addPlayerHotbar(inventory, 8, 144);
		
		IItemHandler handler = this.blockEntity.getItemHandler();
		if(handler != null)
			this.addBlockEntitySlot(new SlotItemHandler(handler, 0, 62, 35));
	}
	
	public int getReactionProgress()
	{
		return this.blockEntity.getReactionProgress();
	}
	
	public long getReactionTime()
	{
		return this.blockEntity.getReactionTime();
	}
	
	@Override
	public boolean stillValid(Player player)
	{
		return stillValid(ContainerLevelAccess.create(level, blockEntity.getBlockPos()),
				player, BlockInit.NAQUADAH_REACTOR.get()) ||
				stillValid(ContainerLevelAccess.create(level, blockEntity.getBlockPos()),
				player, BlockInit.NAQUADAH_GENERATOR_MARK_I.get()) ||
				stillValid(ContainerLevelAccess.create(level, blockEntity.getBlockPos()),
				player, BlockInit.NAQUADAH_GENERATOR_MARK_II.get());
	}
}
