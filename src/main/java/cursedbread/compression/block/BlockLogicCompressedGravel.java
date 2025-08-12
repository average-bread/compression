package cursedbread.compression.block;

import net.minecraft.core.block.Block;
import net.minecraft.core.block.BlockLogicGravel;
import net.minecraft.core.block.Blocks;
import net.minecraft.core.block.entity.TileEntity;
import net.minecraft.core.enums.EnumDropCause;
import net.minecraft.core.item.ItemStack;
import net.minecraft.core.item.Items;
import net.minecraft.core.world.World;

import java.util.Objects;

public class BlockLogicCompressedGravel extends BlockLogicGravel {
	Block<?> crush_result;
	public BlockLogicCompressedGravel(Block<?> block, Block<?> crush_result) {
		super(block);
		this.crush_result = crush_result;
	}

	public ItemStack[] getBreakResult(World world, EnumDropCause dropCause, int meta, TileEntity tileEntity) {
		if (Objects.requireNonNull(dropCause) == EnumDropCause.PISTON_CRUSH) {
			return new ItemStack[]{new ItemStack(this.crush_result)};
		}
		return new ItemStack[]{new ItemStack(this)};
	}
}
