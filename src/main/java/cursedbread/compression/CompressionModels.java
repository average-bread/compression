package cursedbread.compression;

import cursedbread.compression.block.CompressionBlocks;
import net.minecraft.client.render.EntityRenderDispatcher;
import net.minecraft.client.render.TileEntityRenderDispatcher;
import net.minecraft.client.render.block.color.BlockColorDispatcher;
import net.minecraft.client.render.block.model.BlockModelDispatcher;
import net.minecraft.client.render.block.model.BlockModelStandard;
import net.minecraft.client.render.item.model.ItemModelDispatcher;
import net.minecraft.core.block.Block;
import net.minecraft.core.util.helper.Side;
import turniplabs.halplibe.helper.ModelHelper;
import turniplabs.halplibe.util.ModelEntrypoint;

public class CompressionModels implements ModelEntrypoint {

	@Override
	public void initBlockModels(BlockModelDispatcher dispatcher) {
		//cobbled stone
		{
			ModelHelper.setBlockModel(
				CompressionBlocks.COBBLED_STONE_1,
				() -> new BlockModelStandard<>(CompressionBlocks.COBBLED_STONE_1)
					.setTex(0, "compression:block/cobbled_stone/1", Side.sides)
			);
		ModelHelper.setBlockModel(
			CompressionBlocks.COBBLED_STONE_2,
			() -> new BlockModelStandard<>(CompressionBlocks.COBBLED_STONE_2)
				.setTex(0, "compression:block/cobbled_stone/2", Side.sides)
		);
		ModelHelper.setBlockModel(
			CompressionBlocks.COBBLED_STONE_3,
			() -> new BlockModelStandard<>(CompressionBlocks.COBBLED_STONE_3)
				.setTex(0, "compression:block/cobbled_stone/3", Side.sides)
		);
		ModelHelper.setBlockModel(
			CompressionBlocks.COBBLED_STONE_4,
			() -> new BlockModelStandard<>(CompressionBlocks.COBBLED_STONE_4)
				.setTex(0, "compression:block/cobbled_stone/4", Side.sides)
		);
		ModelHelper.setBlockModel(
			CompressionBlocks.COBBLED_STONE_5,
			() -> new BlockModelStandard<>(CompressionBlocks.COBBLED_STONE_5)
				.setTex(0, "compression:block/cobbled_stone/5", Side.sides)
		);
		ModelHelper.setBlockModel(
			CompressionBlocks.COBBLED_STONE_6,
			() -> new BlockModelStandard<>(CompressionBlocks.COBBLED_STONE_6)
				.setTex(0, "compression:block/cobbled_stone/6", Side.sides)
		);
		ModelHelper.setBlockModel(
			CompressionBlocks.COBBLED_STONE_7,
			() -> new BlockModelStandard<>(CompressionBlocks.COBBLED_STONE_7)
				.setTex(0, "compression:block/cobbled_stone/7", Side.sides)
		);
		ModelHelper.setBlockModel(
			CompressionBlocks.COBBLED_STONE_8,
			() -> new BlockModelStandard<>(CompressionBlocks.COBBLED_STONE_8)
				.setTex(0, "compression:block/cobbled_stone/8", Side.sides)
		);
		}

		//cobbled basalt
		{
			ModelHelper.setBlockModel(
				CompressionBlocks.COBBLED_BASALT_1,
				() -> new BlockModelStandard<>(CompressionBlocks.COBBLED_BASALT_1)
					.setTex(0, "compression:block/cobbled_basalt/1", Side.sides)
			);
			ModelHelper.setBlockModel(
				CompressionBlocks.COBBLED_BASALT_2,
				() -> new BlockModelStandard<>(CompressionBlocks.COBBLED_BASALT_2)
					.setTex(0, "compression:block/cobbled_basalt/2", Side.sides)
			);
			ModelHelper.setBlockModel(
				CompressionBlocks.COBBLED_BASALT_3,
				() -> new BlockModelStandard<>(CompressionBlocks.COBBLED_BASALT_3)
					.setTex(0, "compression:block/cobbled_basalt/3", Side.sides)
			);
			ModelHelper.setBlockModel(
				CompressionBlocks.COBBLED_BASALT_4,
				() -> new BlockModelStandard<>(CompressionBlocks.COBBLED_BASALT_4)
					.setTex(0, "compression:block/cobbled_basalt/4", Side.sides)
			);
			ModelHelper.setBlockModel(
				CompressionBlocks.COBBLED_BASALT_5,
				() -> new BlockModelStandard<>(CompressionBlocks.COBBLED_BASALT_5)
					.setTex(0, "compression:block/cobbled_basalt/5", Side.sides)
			);
			ModelHelper.setBlockModel(
				CompressionBlocks.COBBLED_BASALT_6,
				() -> new BlockModelStandard<>(CompressionBlocks.COBBLED_BASALT_6)
					.setTex(0, "compression:block/cobbled_basalt/6", Side.sides)
			);
			ModelHelper.setBlockModel(
				CompressionBlocks.COBBLED_BASALT_7,
				() -> new BlockModelStandard<>(CompressionBlocks.COBBLED_BASALT_7)
					.setTex(0, "compression:block/cobbled_basalt/7", Side.sides)
			);
			ModelHelper.setBlockModel(
				CompressionBlocks.COBBLED_BASALT_8,
				() -> new BlockModelStandard<>(CompressionBlocks.COBBLED_BASALT_8)
					.setTex(0, "compression:block/cobbled_basalt/8", Side.sides)
			);
		}

		//cobbled limestone
		{
			ModelHelper.setBlockModel(
				CompressionBlocks.COBBLED_LIMESTONE_1,
				() -> new BlockModelStandard<>(CompressionBlocks.COBBLED_LIMESTONE_1)
					.setTex(0, "compression:block/cobbled_limestone/1", Side.sides)
			);
			ModelHelper.setBlockModel(
				CompressionBlocks.COBBLED_LIMESTONE_2,
				() -> new BlockModelStandard<>(CompressionBlocks.COBBLED_LIMESTONE_2)
					.setTex(0, "compression:block/cobbled_limestone/2", Side.sides)
			);
			ModelHelper.setBlockModel(
				CompressionBlocks.COBBLED_LIMESTONE_3,
				() -> new BlockModelStandard<>(CompressionBlocks.COBBLED_LIMESTONE_3)
					.setTex(0, "compression:block/cobbled_limestone/3", Side.sides)
			);
			ModelHelper.setBlockModel(
				CompressionBlocks.COBBLED_LIMESTONE_4,
				() -> new BlockModelStandard<>(CompressionBlocks.COBBLED_LIMESTONE_4)
					.setTex(0, "compression:block/cobbled_limestone/4", Side.sides)
			);
			ModelHelper.setBlockModel(
				CompressionBlocks.COBBLED_LIMESTONE_5,
				() -> new BlockModelStandard<>(CompressionBlocks.COBBLED_LIMESTONE_5)
					.setTex(0, "compression:block/cobbled_limestone/5", Side.sides)
			);
			ModelHelper.setBlockModel(
				CompressionBlocks.COBBLED_LIMESTONE_6,
				() -> new BlockModelStandard<>(CompressionBlocks.COBBLED_LIMESTONE_6)
					.setTex(0, "compression:block/cobbled_limestone/6", Side.sides)
			);
			ModelHelper.setBlockModel(
				CompressionBlocks.COBBLED_LIMESTONE_7,
				() -> new BlockModelStandard<>(CompressionBlocks.COBBLED_LIMESTONE_7)
					.setTex(0, "compression:block/cobbled_limestone/7", Side.sides)
			);
			ModelHelper.setBlockModel(
				CompressionBlocks.COBBLED_LIMESTONE_8,
				() -> new BlockModelStandard<>(CompressionBlocks.COBBLED_LIMESTONE_8)
					.setTex(0, "compression:block/cobbled_limestone/8", Side.sides)
			);
		}

		//cobbled granite
		{
			ModelHelper.setBlockModel(
				CompressionBlocks.COBBLED_GRANITE_1,
				() -> new BlockModelStandard<>(CompressionBlocks.COBBLED_GRANITE_1)
					.setTex(0, "compression:block/cobbled_granite/1", Side.sides)
			);
			ModelHelper.setBlockModel(
				CompressionBlocks.COBBLED_GRANITE_2,
				() -> new BlockModelStandard<>(CompressionBlocks.COBBLED_GRANITE_2)
					.setTex(0, "compression:block/cobbled_granite/2", Side.sides)
			);
			ModelHelper.setBlockModel(
				CompressionBlocks.COBBLED_GRANITE_3,
				() -> new BlockModelStandard<>(CompressionBlocks.COBBLED_GRANITE_3)
					.setTex(0, "compression:block/cobbled_granite/3", Side.sides)
			);
			ModelHelper.setBlockModel(
				CompressionBlocks.COBBLED_GRANITE_4,
				() -> new BlockModelStandard<>(CompressionBlocks.COBBLED_GRANITE_4)
					.setTex(0, "compression:block/cobbled_granite/4", Side.sides)
			);
			ModelHelper.setBlockModel(
				CompressionBlocks.COBBLED_GRANITE_5,
				() -> new BlockModelStandard<>(CompressionBlocks.COBBLED_GRANITE_5)
					.setTex(0, "compression:block/cobbled_granite/5", Side.sides)
			);
			ModelHelper.setBlockModel(
				CompressionBlocks.COBBLED_GRANITE_6,
				() -> new BlockModelStandard<>(CompressionBlocks.COBBLED_GRANITE_6)
					.setTex(0, "compression:block/cobbled_granite/6", Side.sides)
			);
			ModelHelper.setBlockModel(
				CompressionBlocks.COBBLED_GRANITE_7,
				() -> new BlockModelStandard<>(CompressionBlocks.COBBLED_GRANITE_7)
					.setTex(0, "compression:block/cobbled_granite/7", Side.sides)
			);
			ModelHelper.setBlockModel(
				CompressionBlocks.COBBLED_GRANITE_8,
				() -> new BlockModelStandard<>(CompressionBlocks.COBBLED_GRANITE_8)
					.setTex(0, "compression:block/cobbled_granite/8", Side.sides)
			);
		}

		//cobbled permafrost
		{
			ModelHelper.setBlockModel(
				CompressionBlocks.COBBLED_PERMAFROST_1,
				() -> new BlockModelStandard<>(CompressionBlocks.COBBLED_PERMAFROST_1)
					.setTex(0, "compression:block/cobbled_permafrost/1", Side.sides)
			);
			ModelHelper.setBlockModel(
				CompressionBlocks.COBBLED_PERMAFROST_2,
				() -> new BlockModelStandard<>(CompressionBlocks.COBBLED_PERMAFROST_2)
					.setTex(0, "compression:block/cobbled_permafrost/2", Side.sides)
			);
			ModelHelper.setBlockModel(
				CompressionBlocks.COBBLED_PERMAFROST_3,
				() -> new BlockModelStandard<>(CompressionBlocks.COBBLED_PERMAFROST_3)
					.setTex(0, "compression:block/cobbled_permafrost/3", Side.sides)
			);
			ModelHelper.setBlockModel(
				CompressionBlocks.COBBLED_PERMAFROST_4,
				() -> new BlockModelStandard<>(CompressionBlocks.COBBLED_PERMAFROST_4)
					.setTex(0, "compression:block/cobbled_permafrost/4", Side.sides)
			);
			ModelHelper.setBlockModel(
				CompressionBlocks.COBBLED_PERMAFROST_5,
				() -> new BlockModelStandard<>(CompressionBlocks.COBBLED_PERMAFROST_5)
					.setTex(0, "compression:block/cobbled_permafrost/5", Side.sides)
			);
			ModelHelper.setBlockModel(
				CompressionBlocks.COBBLED_PERMAFROST_6,
				() -> new BlockModelStandard<>(CompressionBlocks.COBBLED_PERMAFROST_6)
					.setTex(0, "compression:block/cobbled_permafrost/6", Side.sides)
			);
			ModelHelper.setBlockModel(
				CompressionBlocks.COBBLED_PERMAFROST_7,
				() -> new BlockModelStandard<>(CompressionBlocks.COBBLED_PERMAFROST_7)
					.setTex(0, "compression:block/cobbled_permafrost/7", Side.sides)
			);
			ModelHelper.setBlockModel(
				CompressionBlocks.COBBLED_PERMAFROST_8,
				() -> new BlockModelStandard<>(CompressionBlocks.COBBLED_PERMAFROST_8)
					.setTex(0, "compression:block/cobbled_permafrost/8", Side.sides)
			);
		}

		//cobbled netherrack
		{
			ModelHelper.setBlockModel(
				CompressionBlocks.COBBLED_NETHERRACK_1,
				() -> new BlockModelStandard<>(CompressionBlocks.COBBLED_NETHERRACK_1)
					.setTex(0, "compression:block/cobbled_netherrack/1", Side.sides)
			);
			ModelHelper.setBlockModel(
				CompressionBlocks.COBBLED_NETHERRACK_2,
				() -> new BlockModelStandard<>(CompressionBlocks.COBBLED_NETHERRACK_2)
					.setTex(0, "compression:block/cobbled_netherrack/2", Side.sides)
			);
			ModelHelper.setBlockModel(
				CompressionBlocks.COBBLED_NETHERRACK_3,
				() -> new BlockModelStandard<>(CompressionBlocks.COBBLED_NETHERRACK_3)
					.setTex(0, "compression:block/cobbled_netherrack/3", Side.sides)
			);
			ModelHelper.setBlockModel(
				CompressionBlocks.COBBLED_NETHERRACK_4,
				() -> new BlockModelStandard<>(CompressionBlocks.COBBLED_NETHERRACK_4)
					.setTex(0, "compression:block/cobbled_netherrack/4", Side.sides)
			);
			ModelHelper.setBlockModel(
				CompressionBlocks.COBBLED_NETHERRACK_5,
				() -> new BlockModelStandard<>(CompressionBlocks.COBBLED_NETHERRACK_5)
					.setTex(0, "compression:block/cobbled_netherrack/5", Side.sides)
			);
			ModelHelper.setBlockModel(
				CompressionBlocks.COBBLED_NETHERRACK_6,
				() -> new BlockModelStandard<>(CompressionBlocks.COBBLED_NETHERRACK_6)
					.setTex(0, "compression:block/cobbled_netherrack/6", Side.sides)
			);
			ModelHelper.setBlockModel(
				CompressionBlocks.COBBLED_NETHERRACK_7,
				() -> new BlockModelStandard<>(CompressionBlocks.COBBLED_NETHERRACK_7)
					.setTex(0, "compression:block/cobbled_netherrack/7", Side.sides)
			);
			ModelHelper.setBlockModel(
				CompressionBlocks.COBBLED_NETHERRACK_8,
				() -> new BlockModelStandard<>(CompressionBlocks.COBBLED_NETHERRACK_8)
					.setTex(0, "compression:block/cobbled_netherrack/8", Side.sides)
			);
		}

		//gravel
		{
			ModelHelper.setBlockModel(
				CompressionBlocks.GRAVEL_1,
				() -> new BlockModelStandard<>(CompressionBlocks.GRAVEL_1)
					.setTex(0, "compression:block/gravel/1", Side.sides)
			);
			ModelHelper.setBlockModel(
				CompressionBlocks.GRAVEL_2,
				() -> new BlockModelStandard<>(CompressionBlocks.GRAVEL_2)
					.setTex(0, "compression:block/gravel/2", Side.sides)
			);
			ModelHelper.setBlockModel(
				CompressionBlocks.GRAVEL_3,
				() -> new BlockModelStandard<>(CompressionBlocks.GRAVEL_3)
					.setTex(0, "compression:block/gravel/3", Side.sides)
			);
			ModelHelper.setBlockModel(
				CompressionBlocks.GRAVEL_4,
				() -> new BlockModelStandard<>(CompressionBlocks.GRAVEL_4)
					.setTex(0, "compression:block/gravel/4", Side.sides)
			);
			ModelHelper.setBlockModel(
				CompressionBlocks.GRAVEL_5,
				() -> new BlockModelStandard<>(CompressionBlocks.GRAVEL_5)
					.setTex(0, "compression:block/gravel/5", Side.sides)
			);
			ModelHelper.setBlockModel(
				CompressionBlocks.GRAVEL_6,
				() -> new BlockModelStandard<>(CompressionBlocks.GRAVEL_6)
					.setTex(0, "compression:block/gravel/6", Side.sides)
			);
			ModelHelper.setBlockModel(
				CompressionBlocks.GRAVEL_7,
				() -> new BlockModelStandard<>(CompressionBlocks.GRAVEL_7)
					.setTex(0, "compression:block/gravel/7", Side.sides)
			);
			ModelHelper.setBlockModel(
				CompressionBlocks.GRAVEL_8,
				() -> new BlockModelStandard<>(CompressionBlocks.GRAVEL_8)
					.setTex(0, "compression:block/gravel/8", Side.sides)
			);
		}

		//sand
		{
			ModelHelper.setBlockModel(
				CompressionBlocks.SAND_1,
				() -> new BlockModelStandard<>(CompressionBlocks.SAND_1)
					.setTex(0, "compression:block/sand/1", Side.sides)
			);
			ModelHelper.setBlockModel(
				CompressionBlocks.SAND_2,
				() -> new BlockModelStandard<>(CompressionBlocks.SAND_2)
					.setTex(0, "compression:block/sand/2", Side.sides)
			);
			ModelHelper.setBlockModel(
				CompressionBlocks.SAND_3,
				() -> new BlockModelStandard<>(CompressionBlocks.SAND_3)
					.setTex(0, "compression:block/sand/3", Side.sides)
			);
			ModelHelper.setBlockModel(
				CompressionBlocks.SAND_4,
				() -> new BlockModelStandard<>(CompressionBlocks.SAND_4)
					.setTex(0, "compression:block/sand/4", Side.sides)
			);
			ModelHelper.setBlockModel(
				CompressionBlocks.SAND_5,
				() -> new BlockModelStandard<>(CompressionBlocks.SAND_5)
					.setTex(0, "compression:block/sand/5", Side.sides)
			);
			ModelHelper.setBlockModel(
				CompressionBlocks.SAND_6,
				() -> new BlockModelStandard<>(CompressionBlocks.SAND_6)
					.setTex(0, "compression:block/sand/6", Side.sides)
			);
			ModelHelper.setBlockModel(
				CompressionBlocks.SAND_7,
				() -> new BlockModelStandard<>(CompressionBlocks.SAND_7)
					.setTex(0, "compression:block/sand/7", Side.sides)
			);
			ModelHelper.setBlockModel(
				CompressionBlocks.SAND_8,
				() -> new BlockModelStandard<>(CompressionBlocks.SAND_8)
					.setTex(0, "compression:block/sand/8", Side.sides)
			);
		}

		//dirt
		{
			ModelHelper.setBlockModel(
				CompressionBlocks.DIRT_1,
				() -> new BlockModelStandard<>(CompressionBlocks.DIRT_1)
					.setTex(0, "compression:block/dirt/1", Side.sides)
			);
			ModelHelper.setBlockModel(
				CompressionBlocks.DIRT_2,
				() -> new BlockModelStandard<>(CompressionBlocks.DIRT_2)
					.setTex(0, "compression:block/dirt/2", Side.sides)
			);
			ModelHelper.setBlockModel(
				CompressionBlocks.DIRT_3,
				() -> new BlockModelStandard<>(CompressionBlocks.DIRT_3)
					.setTex(0, "compression:block/dirt/3", Side.sides)
			);
			ModelHelper.setBlockModel(
				CompressionBlocks.DIRT_4,
				() -> new BlockModelStandard<>(CompressionBlocks.DIRT_4)
					.setTex(0, "compression:block/dirt/4", Side.sides)
			);
			ModelHelper.setBlockModel(
				CompressionBlocks.DIRT_5,
				() -> new BlockModelStandard<>(CompressionBlocks.DIRT_5)
					.setTex(0, "compression:block/dirt/5", Side.sides)
			);
			ModelHelper.setBlockModel(
				CompressionBlocks.DIRT_6,
				() -> new BlockModelStandard<>(CompressionBlocks.DIRT_6)
					.setTex(0, "compression:block/dirt/6", Side.sides)
			);
			ModelHelper.setBlockModel(
				CompressionBlocks.DIRT_7,
				() -> new BlockModelStandard<>(CompressionBlocks.DIRT_7)
					.setTex(0, "compression:block/dirt/7", Side.sides)
			);
			ModelHelper.setBlockModel(
				CompressionBlocks.DIRT_8,
				() -> new BlockModelStandard<>(CompressionBlocks.DIRT_8)
					.setTex(0, "compression:block/dirt/8", Side.sides)
			);
		}
	}

	@Override
	public void initItemModels(ItemModelDispatcher dispatcher) {

	}

	@Override
	public void initEntityModels(EntityRenderDispatcher dispatcher) {

	}

	@Override
	public void initTileEntityModels(TileEntityRenderDispatcher dispatcher) {

	}

	@Override
	public void initBlockColors(BlockColorDispatcher dispatcher) {

	}
}
