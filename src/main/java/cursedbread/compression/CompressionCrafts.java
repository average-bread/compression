package cursedbread.compression;

import cursedbread.compression.block.CompressionBlocks;
import net.minecraft.core.block.Block;
import net.minecraft.core.block.Blocks;
import net.minecraft.core.item.ItemStack;
import turniplabs.halplibe.helper.RecipeBuilder;
import turniplabs.halplibe.util.RecipeEntrypoint;

public class CompressionCrafts implements RecipeEntrypoint {
	@Override
	public void initNamespaces() {
		RecipeBuilder.initNameSpace(CompressionMain.MOD_ID);
		RecipeBuilder.getRecipeNamespace(CompressionMain.MOD_ID);
	}

	Block[] ingr = {
		Blocks.COBBLE_STONE,
		CompressionBlocks.COBBLED_STONE_1,
		CompressionBlocks.COBBLED_STONE_2,
		CompressionBlocks.COBBLED_STONE_3,
		CompressionBlocks.COBBLED_STONE_4,
		CompressionBlocks.COBBLED_STONE_5,
		CompressionBlocks.COBBLED_STONE_6,
		CompressionBlocks.COBBLED_STONE_7,

		Blocks.COBBLE_BASALT,
		CompressionBlocks.COBBLED_BASALT_1,
		CompressionBlocks.COBBLED_BASALT_2,
		CompressionBlocks.COBBLED_BASALT_3,
		CompressionBlocks.COBBLED_BASALT_4,
		CompressionBlocks.COBBLED_BASALT_5,
		CompressionBlocks.COBBLED_BASALT_6,
		CompressionBlocks.COBBLED_BASALT_7,

		Blocks.COBBLE_LIMESTONE,
		CompressionBlocks.COBBLED_LIMESTONE_1,
		CompressionBlocks.COBBLED_LIMESTONE_2,
		CompressionBlocks.COBBLED_LIMESTONE_3,
		CompressionBlocks.COBBLED_LIMESTONE_4,
		CompressionBlocks.COBBLED_LIMESTONE_5,
		CompressionBlocks.COBBLED_LIMESTONE_6,
		CompressionBlocks.COBBLED_LIMESTONE_7,

		Blocks.COBBLE_GRANITE,
		CompressionBlocks.COBBLED_GRANITE_1,
		CompressionBlocks.COBBLED_GRANITE_2,
		CompressionBlocks.COBBLED_GRANITE_3,
		CompressionBlocks.COBBLED_GRANITE_4,
		CompressionBlocks.COBBLED_GRANITE_5,
		CompressionBlocks.COBBLED_GRANITE_6,
		CompressionBlocks.COBBLED_GRANITE_7,

		Blocks.COBBLE_PERMAFROST,
		CompressionBlocks.COBBLED_PERMAFROST_1,
		CompressionBlocks.COBBLED_PERMAFROST_2,
		CompressionBlocks.COBBLED_PERMAFROST_3,
		CompressionBlocks.COBBLED_PERMAFROST_4,
		CompressionBlocks.COBBLED_PERMAFROST_5,
		CompressionBlocks.COBBLED_PERMAFROST_6,
		CompressionBlocks.COBBLED_PERMAFROST_7,

		Blocks.COBBLE_NETHERRACK,
		CompressionBlocks.COBBLED_NETHERRACK_1,
		CompressionBlocks.COBBLED_NETHERRACK_2,
		CompressionBlocks.COBBLED_NETHERRACK_3,
		CompressionBlocks.COBBLED_NETHERRACK_4,
		CompressionBlocks.COBBLED_NETHERRACK_5,
		CompressionBlocks.COBBLED_NETHERRACK_6,
		CompressionBlocks.COBBLED_NETHERRACK_7,

		Blocks.GRAVEL,
		CompressionBlocks.GRAVEL_1,
		CompressionBlocks.GRAVEL_2,
		CompressionBlocks.GRAVEL_3,
		CompressionBlocks.GRAVEL_4,
		CompressionBlocks.GRAVEL_5,
		CompressionBlocks.GRAVEL_6,
		CompressionBlocks.GRAVEL_7,

		Blocks.SAND,
		CompressionBlocks.SAND_1,
		CompressionBlocks.SAND_2,
		CompressionBlocks.SAND_3,
		CompressionBlocks.SAND_4,
		CompressionBlocks.SAND_5,
		CompressionBlocks.SAND_6,
		CompressionBlocks.SAND_7,

		Blocks.DIRT,
		CompressionBlocks.DIRT_1,
		CompressionBlocks.DIRT_2,
		CompressionBlocks.DIRT_3,
		CompressionBlocks.DIRT_4,
		CompressionBlocks.DIRT_5,
		CompressionBlocks.DIRT_6,
		CompressionBlocks.DIRT_7,
	};

	Block[] res = {
		CompressionBlocks.COBBLED_STONE_1,
		CompressionBlocks.COBBLED_STONE_2,
		CompressionBlocks.COBBLED_STONE_3,
		CompressionBlocks.COBBLED_STONE_4,
		CompressionBlocks.COBBLED_STONE_5,
		CompressionBlocks.COBBLED_STONE_6,
		CompressionBlocks.COBBLED_STONE_7,
		CompressionBlocks.COBBLED_STONE_8,

		CompressionBlocks.COBBLED_BASALT_1,
		CompressionBlocks.COBBLED_BASALT_2,
		CompressionBlocks.COBBLED_BASALT_3,
		CompressionBlocks.COBBLED_BASALT_4,
		CompressionBlocks.COBBLED_BASALT_5,
		CompressionBlocks.COBBLED_BASALT_6,
		CompressionBlocks.COBBLED_BASALT_7,
		CompressionBlocks.COBBLED_BASALT_8,

		CompressionBlocks.COBBLED_LIMESTONE_1,
		CompressionBlocks.COBBLED_LIMESTONE_2,
		CompressionBlocks.COBBLED_LIMESTONE_3,
		CompressionBlocks.COBBLED_LIMESTONE_4,
		CompressionBlocks.COBBLED_LIMESTONE_5,
		CompressionBlocks.COBBLED_LIMESTONE_6,
		CompressionBlocks.COBBLED_LIMESTONE_7,
		CompressionBlocks.COBBLED_LIMESTONE_8,

		CompressionBlocks.COBBLED_GRANITE_1,
		CompressionBlocks.COBBLED_GRANITE_2,
		CompressionBlocks.COBBLED_GRANITE_3,
		CompressionBlocks.COBBLED_GRANITE_4,
		CompressionBlocks.COBBLED_GRANITE_5,
		CompressionBlocks.COBBLED_GRANITE_6,
		CompressionBlocks.COBBLED_GRANITE_7,
		CompressionBlocks.COBBLED_GRANITE_8,

		CompressionBlocks.COBBLED_PERMAFROST_1,
		CompressionBlocks.COBBLED_PERMAFROST_2,
		CompressionBlocks.COBBLED_PERMAFROST_3,
		CompressionBlocks.COBBLED_PERMAFROST_4,
		CompressionBlocks.COBBLED_PERMAFROST_5,
		CompressionBlocks.COBBLED_PERMAFROST_6,
		CompressionBlocks.COBBLED_PERMAFROST_7,
		CompressionBlocks.COBBLED_PERMAFROST_8,

		CompressionBlocks.COBBLED_NETHERRACK_1,
		CompressionBlocks.COBBLED_NETHERRACK_2,
		CompressionBlocks.COBBLED_NETHERRACK_3,
		CompressionBlocks.COBBLED_NETHERRACK_4,
		CompressionBlocks.COBBLED_NETHERRACK_5,
		CompressionBlocks.COBBLED_NETHERRACK_6,
		CompressionBlocks.COBBLED_NETHERRACK_7,
		CompressionBlocks.COBBLED_NETHERRACK_8,

		CompressionBlocks.GRAVEL_1,
		CompressionBlocks.GRAVEL_2,
		CompressionBlocks.GRAVEL_3,
		CompressionBlocks.GRAVEL_4,
		CompressionBlocks.GRAVEL_5,
		CompressionBlocks.GRAVEL_6,
		CompressionBlocks.GRAVEL_7,
		CompressionBlocks.GRAVEL_8,

		CompressionBlocks.SAND_1,
		CompressionBlocks.SAND_2,
		CompressionBlocks.SAND_3,
		CompressionBlocks.SAND_4,
		CompressionBlocks.SAND_5,
		CompressionBlocks.SAND_6,
		CompressionBlocks.SAND_7,
		CompressionBlocks.SAND_8,

		CompressionBlocks.DIRT_1,
		CompressionBlocks.DIRT_2,
		CompressionBlocks.DIRT_3,
		CompressionBlocks.DIRT_4,
		CompressionBlocks.DIRT_5,
		CompressionBlocks.DIRT_6,
		CompressionBlocks.DIRT_7,
		CompressionBlocks.DIRT_8,
	};

	@Override
	public void onRecipesReady() {
		for (int i = 0; i < ingr.length; i++){
			RecipeBuilder.Shaped(CompressionMain.MOD_ID)
				.setShape("XXX", "X X", "XXX")
				.addInput('X', ingr[i])
				.create("compressing_cobbled_stone" + (i+1), new ItemStack(res[i]));

			RecipeBuilder.Shapeless(CompressionMain.MOD_ID)
				.addInput(res[i])
				.create("decompressing_cobbled_stone" + (i+1), new ItemStack(ingr[i], 8));
		}

		RecipeBuilder.Shapeless(CompressionMain.MOD_ID)
			.addInput(CompressionBlocks.COBBLED_STONE_8)
			.addInput(CompressionBlocks.COBBLED_BASALT_8)
			.addInput(CompressionBlocks.COBBLED_LIMESTONE_8)
			.addInput(CompressionBlocks.COBBLED_GRANITE_8)
			.addInput(CompressionBlocks.COBBLED_PERMAFROST_8)
			.addInput(CompressionBlocks.COBBLED_NETHERRACK_8)
			.addInput(CompressionBlocks.GRAVEL_8)
			.addInput(CompressionBlocks.SAND_8)
			.addInput(CompressionBlocks.DIRT_8)
			.create("good_luck", new ItemStack(Blocks.BEDROCK));
	}
}
