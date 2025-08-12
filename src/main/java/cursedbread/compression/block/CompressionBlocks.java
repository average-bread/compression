package cursedbread.compression.block;

import cursedbread.compression.CompressionMain;
import net.minecraft.core.block.*;
import net.minecraft.core.block.material.Material;
import net.minecraft.core.block.tag.BlockTags;
import net.minecraft.core.data.tag.Tag;
import net.minecraft.core.sound.BlockSounds;
import turniplabs.halplibe.helper.BlockBuilder;

public class CompressionBlocks {
	public static int blockId;

	public static Block<?> COBBLED_STONE_1;
	public static Block<?> COBBLED_STONE_2;
	public static Block<?> COBBLED_STONE_3;
	public static Block<?> COBBLED_STONE_4;
	public static Block<?> COBBLED_STONE_5;
	public static Block<?> COBBLED_STONE_6;
	public static Block<?> COBBLED_STONE_7;
	public static Block<?> COBBLED_STONE_8;

	public static Block<?> COBBLED_BASALT_1;
	public static Block<?> COBBLED_BASALT_2;
	public static Block<?> COBBLED_BASALT_3;
	public static Block<?> COBBLED_BASALT_4;
	public static Block<?> COBBLED_BASALT_5;
	public static Block<?> COBBLED_BASALT_6;
	public static Block<?> COBBLED_BASALT_7;
	public static Block<?> COBBLED_BASALT_8;

	public static Block<?> COBBLED_LIMESTONE_1;
	public static Block<?> COBBLED_LIMESTONE_2;
	public static Block<?> COBBLED_LIMESTONE_3;
	public static Block<?> COBBLED_LIMESTONE_4;
	public static Block<?> COBBLED_LIMESTONE_5;
	public static Block<?> COBBLED_LIMESTONE_6;
	public static Block<?> COBBLED_LIMESTONE_7;
	public static Block<?> COBBLED_LIMESTONE_8;

	public static Block<?> COBBLED_GRANITE_1;
	public static Block<?> COBBLED_GRANITE_2;
	public static Block<?> COBBLED_GRANITE_3;
	public static Block<?> COBBLED_GRANITE_4;
	public static Block<?> COBBLED_GRANITE_5;
	public static Block<?> COBBLED_GRANITE_6;
	public static Block<?> COBBLED_GRANITE_7;
	public static Block<?> COBBLED_GRANITE_8;

	public static Block<?> COBBLED_PERMAFROST_1;
	public static Block<?> COBBLED_PERMAFROST_2;
	public static Block<?> COBBLED_PERMAFROST_3;
	public static Block<?> COBBLED_PERMAFROST_4;
	public static Block<?> COBBLED_PERMAFROST_5;
	public static Block<?> COBBLED_PERMAFROST_6;
	public static Block<?> COBBLED_PERMAFROST_7;
	public static Block<?> COBBLED_PERMAFROST_8;

	public static Block<?> COBBLED_NETHERRACK_1;
	public static Block<?> COBBLED_NETHERRACK_2;
	public static Block<?> COBBLED_NETHERRACK_3;
	public static Block<?> COBBLED_NETHERRACK_4;
	public static Block<?> COBBLED_NETHERRACK_5;
	public static Block<?> COBBLED_NETHERRACK_6;
	public static Block<?> COBBLED_NETHERRACK_7;
	public static Block<?> COBBLED_NETHERRACK_8;

	public static Block<?> GRAVEL_1;
	public static Block<?> GRAVEL_2;
	public static Block<?> GRAVEL_3;
	public static Block<?> GRAVEL_4;
	public static Block<?> GRAVEL_5;
	public static Block<?> GRAVEL_6;
	public static Block<?> GRAVEL_7;
	public static Block<?> GRAVEL_8;

	public static Block<?> SAND_1;
	public static Block<?> SAND_2;
	public static Block<?> SAND_3;
	public static Block<?> SAND_4;
	public static Block<?> SAND_5;
	public static Block<?> SAND_6;
	public static Block<?> SAND_7;
	public static Block<?> SAND_8;

	public static Block<?> DIRT_1;
	public static Block<?> DIRT_2;
	public static Block<?> DIRT_3;
	public static Block<?> DIRT_4;
	public static Block<?> DIRT_5;
	public static Block<?> DIRT_6;
	public static Block<?> DIRT_7;
	public static Block<?> DIRT_8;

	private void initializeBlockDetails(){

	}

	public void initilizeBlocks() {
		//cobbled stone
		{
			COBBLED_STONE_1 = new BlockBuilder(CompressionMain.MOD_ID)
			.setBlockSound(BlockSounds.STONE)
			.setHardness(2.0F)
			.setResistance(10.0F)
			.addTags(BlockTags.MINEABLE_BY_PICKAXE)
			.build("cobble.stone.1",
				blockId++,
				b -> new BlockLogicCobble(b, Material.stone, () -> GRAVEL_1));
		COBBLED_STONE_2 = new BlockBuilder(CompressionMain.MOD_ID)
			.setBlockSound(BlockSounds.STONE)
			.setHardness(2.0F)
			.setResistance(10.0F)
			.addTags(BlockTags.MINEABLE_BY_PICKAXE)
			.build("cobble.stone.2",
				blockId++,
				b -> new BlockLogicCobble(b, Material.stone, () -> GRAVEL_2));
		COBBLED_STONE_3 = new BlockBuilder(CompressionMain.MOD_ID)
			.setBlockSound(BlockSounds.STONE)
			.setHardness(2.0F)
			.setResistance(10.0F)
			.addTags(BlockTags.MINEABLE_BY_PICKAXE)
			.build("cobble.stone.3",
				blockId++,
				b -> new BlockLogicCobble(b, Material.stone, () -> GRAVEL_3));
		COBBLED_STONE_4 = new BlockBuilder(CompressionMain.MOD_ID)
			.setBlockSound(BlockSounds.STONE)
			.setHardness(2.0F)
			.setResistance(10.0F)
			.addTags(BlockTags.MINEABLE_BY_PICKAXE)
			.build("cobble.stone.4",
				blockId++,
				b -> new BlockLogicCobble(b, Material.stone, () -> GRAVEL_4));
		COBBLED_STONE_5 = new BlockBuilder(CompressionMain.MOD_ID)
			.setBlockSound(BlockSounds.STONE)
			.setHardness(2.0F)
			.setResistance(10.0F)
			.addTags(BlockTags.MINEABLE_BY_PICKAXE)
			.build("cobble.stone.5",
				blockId++,
				b -> new BlockLogicCobble(b, Material.stone, () -> GRAVEL_5));
		COBBLED_STONE_6 = new BlockBuilder(CompressionMain.MOD_ID)
			.setBlockSound(BlockSounds.STONE)
			.setHardness(2.0F)
			.setResistance(10.0F)
			.addTags(BlockTags.MINEABLE_BY_PICKAXE)
			.build("cobble.stone.6",
				blockId++,
				b -> new BlockLogicCobble(b, Material.stone, () -> GRAVEL_6));
		COBBLED_STONE_7 = new BlockBuilder(CompressionMain.MOD_ID)
			.setBlockSound(BlockSounds.STONE)
			.setHardness(2.0F)
			.setResistance(10.0F)
			.addTags(BlockTags.MINEABLE_BY_PICKAXE)
			.build("cobble.stone.7",
				blockId++,
				b -> new BlockLogicCobble(b, Material.stone, () -> GRAVEL_7));
		COBBLED_STONE_8 = new BlockBuilder(CompressionMain.MOD_ID)
			.setBlockSound(BlockSounds.STONE)
			.setHardness(2.0F)
			.setResistance(10.0F)
			.addTags(BlockTags.MINEABLE_BY_PICKAXE)
			.build("cobble.stone.8",
				blockId++,
				b -> new BlockLogicCobble(b, Material.stone, () -> GRAVEL_8));
		}

		//cobbled basalt
		{
			COBBLED_BASALT_1 = new BlockBuilder(CompressionMain.MOD_ID)
			.setBlockSound(BlockSounds.STONE)
			.setHardness(2.0F)
			.setResistance(10.0F)
			.addTags(BlockTags.MINEABLE_BY_PICKAXE)
			.build("cobble.basalt.1",
				blockId++,
				b -> new BlockLogicCobble(b, Material.basalt, () -> GRAVEL_1));
		COBBLED_BASALT_2 = new BlockBuilder(CompressionMain.MOD_ID)
			.setBlockSound(BlockSounds.STONE)
			.setHardness(2.0F)
			.setResistance(10.0F)
			.addTags(BlockTags.MINEABLE_BY_PICKAXE)
			.build("cobble.basalt.2",
				blockId++,
				b -> new BlockLogicCobble(b, Material.basalt, () -> GRAVEL_2));
		COBBLED_BASALT_3 = new BlockBuilder(CompressionMain.MOD_ID)
			.setBlockSound(BlockSounds.STONE)
			.setHardness(2.0F)
			.setResistance(10.0F)
			.addTags(BlockTags.MINEABLE_BY_PICKAXE)
			.build("cobble.basalt.3",
				blockId++,
				b -> new BlockLogicCobble(b, Material.basalt, () -> GRAVEL_3));
		COBBLED_BASALT_4 = new BlockBuilder(CompressionMain.MOD_ID)
			.setBlockSound(BlockSounds.STONE)
			.setHardness(2.0F)
			.setResistance(10.0F)
			.addTags(BlockTags.MINEABLE_BY_PICKAXE)
			.build("cobble.basalt.4",
				blockId++,
				b -> new BlockLogicCobble(b, Material.basalt, () -> GRAVEL_4));
		COBBLED_BASALT_5 = new BlockBuilder(CompressionMain.MOD_ID)
			.setBlockSound(BlockSounds.STONE)
			.setHardness(2.0F)
			.setResistance(10.0F)
			.addTags(BlockTags.MINEABLE_BY_PICKAXE)
			.build("cobble.basalt.5",
				blockId++,
				b -> new BlockLogicCobble(b, Material.basalt, () -> GRAVEL_5));
		COBBLED_BASALT_6 = new BlockBuilder(CompressionMain.MOD_ID)
			.setBlockSound(BlockSounds.STONE)
			.setHardness(2.0F)
			.setResistance(10.0F)
			.addTags(BlockTags.MINEABLE_BY_PICKAXE)
			.build("cobble.basalt.6",
				blockId++,
				b -> new BlockLogicCobble(b, Material.basalt, () -> GRAVEL_6));
		COBBLED_BASALT_7 = new BlockBuilder(CompressionMain.MOD_ID)
			.setBlockSound(BlockSounds.STONE)
			.setHardness(2.0F)
			.setResistance(10.0F)
			.addTags(BlockTags.MINEABLE_BY_PICKAXE)
			.build("cobble.basalt.7",
				blockId++,
				b -> new BlockLogicCobble(b, Material.basalt, () -> GRAVEL_7));
		COBBLED_BASALT_8 = new BlockBuilder(CompressionMain.MOD_ID)
			.setBlockSound(BlockSounds.STONE)
			.setHardness(2.0F)
			.setResistance(10.0F)
			.addTags(BlockTags.MINEABLE_BY_PICKAXE)
			.build("cobble.basalt.8",
				blockId++,
				b -> new BlockLogicCobble(b, Material.basalt, () -> GRAVEL_8));
		}

		//cobbled limestone
		{
			COBBLED_LIMESTONE_1 = new BlockBuilder(CompressionMain.MOD_ID)
			.setBlockSound(BlockSounds.STONE)
			.setHardness(2.0F)
			.setResistance(10.0F)
			.addTags(BlockTags.MINEABLE_BY_PICKAXE)
			.build("cobble.limestone.1",
				blockId++,
				b -> new BlockLogicCobble(b, Material.limestone, () -> GRAVEL_1));
		COBBLED_LIMESTONE_2 = new BlockBuilder(CompressionMain.MOD_ID)
			.setBlockSound(BlockSounds.STONE)
			.setHardness(2.0F)
			.setResistance(10.0F)
			.addTags(BlockTags.MINEABLE_BY_PICKAXE)
			.build("cobble.limestone.2",
				blockId++,
				b -> new BlockLogicCobble(b, Material.limestone, () -> GRAVEL_2));
		COBBLED_LIMESTONE_3 = new BlockBuilder(CompressionMain.MOD_ID)
			.setBlockSound(BlockSounds.STONE)
			.setHardness(2.0F)
			.setResistance(10.0F)
			.addTags(BlockTags.MINEABLE_BY_PICKAXE)
			.build("cobble.limestone.3",
				blockId++,
				b -> new BlockLogicCobble(b, Material.limestone, () -> GRAVEL_3));
		COBBLED_LIMESTONE_4 = new BlockBuilder(CompressionMain.MOD_ID)
			.setBlockSound(BlockSounds.STONE)
			.setHardness(2.0F)
			.setResistance(10.0F)
			.addTags(BlockTags.MINEABLE_BY_PICKAXE)
			.build("cobble.limestone.4",
				blockId++,
				b -> new BlockLogicCobble(b, Material.limestone, () -> GRAVEL_4));
		COBBLED_LIMESTONE_5 = new BlockBuilder(CompressionMain.MOD_ID)
			.setBlockSound(BlockSounds.STONE)
			.setHardness(2.0F)
			.setResistance(10.0F)
			.addTags(BlockTags.MINEABLE_BY_PICKAXE)
			.build("cobble.limestone.5",
				blockId++,
				b -> new BlockLogicCobble(b, Material.limestone, () -> GRAVEL_5));
		COBBLED_LIMESTONE_6 = new BlockBuilder(CompressionMain.MOD_ID)
			.setBlockSound(BlockSounds.STONE)
			.setHardness(2.0F)
			.setResistance(10.0F)
			.addTags(BlockTags.MINEABLE_BY_PICKAXE)
			.build("cobble.limestone.6",
				blockId++,
				b -> new BlockLogicCobble(b, Material.limestone, () -> GRAVEL_6));
		COBBLED_LIMESTONE_7 = new BlockBuilder(CompressionMain.MOD_ID)
			.setBlockSound(BlockSounds.STONE)
			.setHardness(2.0F)
			.setResistance(10.0F)
			.addTags(BlockTags.MINEABLE_BY_PICKAXE)
			.build("cobble.limestone.7",
				blockId++,
				b -> new BlockLogicCobble(b, Material.limestone, () -> GRAVEL_7));
		COBBLED_LIMESTONE_8 = new BlockBuilder(CompressionMain.MOD_ID)
			.setBlockSound(BlockSounds.STONE)
			.setHardness(2.0F)
			.setResistance(10.0F)
			.addTags(BlockTags.MINEABLE_BY_PICKAXE)
			.build("cobble.limestone.8",
				blockId++,
				b -> new BlockLogicCobble(b, Material.limestone, () -> GRAVEL_8));
		}

		//cobbled granite
		{
			COBBLED_GRANITE_1 = new BlockBuilder(CompressionMain.MOD_ID)
			.setBlockSound(BlockSounds.STONE)
			.setHardness(2.0F)
			.setResistance(10.0F)
			.addTags(BlockTags.MINEABLE_BY_PICKAXE)
			.build("cobble.granite.1",
				blockId++,
				b -> new BlockLogicCobble(b, Material.granite, () -> GRAVEL_1));
		COBBLED_GRANITE_2 = new BlockBuilder(CompressionMain.MOD_ID)
			.setBlockSound(BlockSounds.STONE)
			.setHardness(2.0F)
			.setResistance(10.0F)
			.addTags(BlockTags.MINEABLE_BY_PICKAXE)
			.build("cobble.granite.2",
				blockId++,
				b -> new BlockLogicCobble(b, Material.granite, () -> GRAVEL_2));
		COBBLED_GRANITE_3 = new BlockBuilder(CompressionMain.MOD_ID)
			.setBlockSound(BlockSounds.STONE)
			.setHardness(2.0F)
			.setResistance(10.0F)
			.addTags(BlockTags.MINEABLE_BY_PICKAXE)
			.build("cobble.granite.3",
				blockId++,
				b -> new BlockLogicCobble(b, Material.granite, () -> GRAVEL_3));
		COBBLED_GRANITE_4 = new BlockBuilder(CompressionMain.MOD_ID)
			.setBlockSound(BlockSounds.STONE)
			.setHardness(2.0F)
			.setResistance(10.0F)
			.addTags(BlockTags.MINEABLE_BY_PICKAXE)
			.build("cobble.granite.4",
				blockId++,
				b -> new BlockLogicCobble(b, Material.granite, () -> GRAVEL_4));
		COBBLED_GRANITE_5 = new BlockBuilder(CompressionMain.MOD_ID)
			.setBlockSound(BlockSounds.STONE)
			.setHardness(2.0F)
			.setResistance(10.0F)
			.addTags(BlockTags.MINEABLE_BY_PICKAXE)
			.build("cobble.granite.5",
				blockId++,
				b -> new BlockLogicCobble(b, Material.granite, () -> GRAVEL_5));
		COBBLED_GRANITE_6 = new BlockBuilder(CompressionMain.MOD_ID)
			.setBlockSound(BlockSounds.STONE)
			.setHardness(2.0F)
			.setResistance(10.0F)
			.addTags(BlockTags.MINEABLE_BY_PICKAXE)
			.build("cobble.granite.6",
				blockId++,
				b -> new BlockLogicCobble(b, Material.granite, () -> GRAVEL_6));
		COBBLED_GRANITE_7 = new BlockBuilder(CompressionMain.MOD_ID)
			.setBlockSound(BlockSounds.STONE)
			.setHardness(2.0F)
			.setResistance(10.0F)
			.addTags(BlockTags.MINEABLE_BY_PICKAXE)
			.build("cobble.granite.7",
				blockId++,
				b -> new BlockLogicCobble(b, Material.granite, () -> GRAVEL_7));
		COBBLED_GRANITE_8 = new BlockBuilder(CompressionMain.MOD_ID)
			.setBlockSound(BlockSounds.STONE)
			.setHardness(2.0F)
			.setResistance(10.0F)
			.addTags(BlockTags.MINEABLE_BY_PICKAXE)
			.build("cobble.granite.8",
				blockId++,
				b -> new BlockLogicCobble(b, Material.granite, () -> GRAVEL_8));
		}

		//cobbled permafrost
		{
			COBBLED_PERMAFROST_1 = new BlockBuilder(CompressionMain.MOD_ID)
			.setBlockSound(BlockSounds.PERMAFROST)
			.setHardness(2.0F)
			.setResistance(10.0F)
			.addTags(BlockTags.MINEABLE_BY_PICKAXE)
			.build("cobble.permafrost.1",
				blockId++,
				b -> new BlockLogicCobble(b, Material.permafrost, () -> GRAVEL_1));
		COBBLED_PERMAFROST_2 = new BlockBuilder(CompressionMain.MOD_ID)
			.setBlockSound(BlockSounds.PERMAFROST)
			.setHardness(2.0F)
			.setResistance(10.0F)
			.addTags(BlockTags.MINEABLE_BY_PICKAXE)
			.build("cobble.permafrost.2",
				blockId++,
				b -> new BlockLogicCobble(b, Material.permafrost, () -> GRAVEL_2));
		COBBLED_PERMAFROST_3 = new BlockBuilder(CompressionMain.MOD_ID)
			.setBlockSound(BlockSounds.PERMAFROST)
			.setHardness(2.0F)
			.setResistance(10.0F)
			.addTags(BlockTags.MINEABLE_BY_PICKAXE)
			.build("cobble.permafrost.3",
				blockId++,
				b -> new BlockLogicCobble(b, Material.permafrost, () -> GRAVEL_3));
		COBBLED_PERMAFROST_4 = new BlockBuilder(CompressionMain.MOD_ID)
			.setBlockSound(BlockSounds.PERMAFROST)
			.setHardness(2.0F)
			.setResistance(10.0F)
			.addTags(BlockTags.MINEABLE_BY_PICKAXE)
			.build("cobble.permafrost.4",
				blockId++,
				b -> new BlockLogicCobble(b, Material.permafrost, () -> GRAVEL_4));
		COBBLED_PERMAFROST_5 = new BlockBuilder(CompressionMain.MOD_ID)
			.setBlockSound(BlockSounds.PERMAFROST)
			.setHardness(2.0F)
			.setResistance(10.0F)
			.addTags(BlockTags.MINEABLE_BY_PICKAXE)
			.build("cobble.permafrost.5",
				blockId++,
				b -> new BlockLogicCobble(b, Material.permafrost, () -> GRAVEL_5));
		COBBLED_PERMAFROST_6 = new BlockBuilder(CompressionMain.MOD_ID)
			.setBlockSound(BlockSounds.PERMAFROST)
			.setHardness(2.0F)
			.setResistance(10.0F)
			.addTags(BlockTags.MINEABLE_BY_PICKAXE)
			.build("cobble.permafrost.6",
				blockId++,
				b -> new BlockLogicCobble(b, Material.permafrost, () -> GRAVEL_6));
		COBBLED_PERMAFROST_7 = new BlockBuilder(CompressionMain.MOD_ID)
			.setBlockSound(BlockSounds.PERMAFROST)
			.setHardness(2.0F)
			.setResistance(10.0F)
			.addTags(BlockTags.MINEABLE_BY_PICKAXE)
			.build("cobble.permafrost.7",
				blockId++,
				b -> new BlockLogicCobble(b, Material.permafrost, () -> GRAVEL_7));
		COBBLED_PERMAFROST_8 = new BlockBuilder(CompressionMain.MOD_ID)
			.setBlockSound(BlockSounds.PERMAFROST)
			.setHardness(2.0F)
			.setResistance(10.0F)
			.addTags(BlockTags.MINEABLE_BY_PICKAXE)
			.build("cobble.permafrost.8",
				blockId++,
				b -> new BlockLogicCobble(b, Material.permafrost, () -> GRAVEL_8));
		}

		//cobbled netherrack
		{
			COBBLED_NETHERRACK_1 = new BlockBuilder(CompressionMain.MOD_ID)
			.setBlockSound(BlockSounds.STONE)
			.setHardness(0.4F)
			.setResistance(10.0F)
			.addTags(BlockTags.MINEABLE_BY_PICKAXE, BlockTags.INFINITE_BURN, BlockTags.CAVES_CUT_THROUGH, BlockTags.NETHER_MOBS_SPAWN)
			.build("cobble.netherrack.1",
				blockId++,
				b -> new BlockLogicCobble(b, Material.netherrack, null));
		COBBLED_NETHERRACK_2 = new BlockBuilder(CompressionMain.MOD_ID)
			.setBlockSound(BlockSounds.STONE)
			.setHardness(0.4F)
			.setResistance(10.0F)
			.addTags(BlockTags.MINEABLE_BY_PICKAXE, BlockTags.INFINITE_BURN, BlockTags.CAVES_CUT_THROUGH, BlockTags.NETHER_MOBS_SPAWN)
			.build("cobble.netherrack.2",
				blockId++,
				b -> new BlockLogicCobble(b, Material.netherrack, null));
		COBBLED_NETHERRACK_3 = new BlockBuilder(CompressionMain.MOD_ID)
			.setBlockSound(BlockSounds.STONE)
			.setHardness(0.4F)
			.setResistance(10.0F)
			.addTags(BlockTags.MINEABLE_BY_PICKAXE, BlockTags.INFINITE_BURN, BlockTags.CAVES_CUT_THROUGH, BlockTags.NETHER_MOBS_SPAWN)
			.build("cobble.netherrack.3",
				blockId++,
				b -> new BlockLogicCobble(b, Material.netherrack, null));
		COBBLED_NETHERRACK_4 = new BlockBuilder(CompressionMain.MOD_ID)
			.setBlockSound(BlockSounds.STONE)
			.setHardness(0.4F)
			.setResistance(10.0F)
			.addTags(BlockTags.MINEABLE_BY_PICKAXE, BlockTags.INFINITE_BURN, BlockTags.CAVES_CUT_THROUGH, BlockTags.NETHER_MOBS_SPAWN)
			.build("cobble.netherrack.4",
				blockId++,
				b -> new BlockLogicCobble(b, Material.netherrack, null));
		COBBLED_NETHERRACK_5 = new BlockBuilder(CompressionMain.MOD_ID)
			.setBlockSound(BlockSounds.STONE)
			.setHardness(0.4F)
			.setResistance(10.0F)
			.addTags(BlockTags.MINEABLE_BY_PICKAXE, BlockTags.INFINITE_BURN, BlockTags.CAVES_CUT_THROUGH, BlockTags.NETHER_MOBS_SPAWN)
			.build("cobble.netherrack.5",
				blockId++,
				b -> new BlockLogicCobble(b, Material.netherrack, null));
		COBBLED_NETHERRACK_6 = new BlockBuilder(CompressionMain.MOD_ID)
			.setBlockSound(BlockSounds.STONE)
			.setHardness(0.4F)
			.setResistance(10.0F)
			.addTags(BlockTags.MINEABLE_BY_PICKAXE, BlockTags.INFINITE_BURN, BlockTags.CAVES_CUT_THROUGH, BlockTags.NETHER_MOBS_SPAWN)
			.build("cobble.netherrack.6",
				blockId++,
				b -> new BlockLogicCobble(b, Material.netherrack, null));
		COBBLED_NETHERRACK_7 = new BlockBuilder(CompressionMain.MOD_ID)
			.setBlockSound(BlockSounds.STONE)
			.setHardness(0.4F)
			.setResistance(10.0F)
			.addTags(BlockTags.MINEABLE_BY_PICKAXE, BlockTags.INFINITE_BURN, BlockTags.CAVES_CUT_THROUGH, BlockTags.NETHER_MOBS_SPAWN)
			.build("cobble.netherrack.7",
				blockId++,
				b -> new BlockLogicCobble(b, Material.netherrack, null));
		COBBLED_NETHERRACK_8 = new BlockBuilder(CompressionMain.MOD_ID)
			.setBlockSound(BlockSounds.STONE)
			.setHardness(0.4F)
			.setResistance(10.0F)
			.addTags(BlockTags.MINEABLE_BY_PICKAXE, BlockTags.INFINITE_BURN, BlockTags.CAVES_CUT_THROUGH, BlockTags.NETHER_MOBS_SPAWN)
			.build("cobble.netherrack.8",
				blockId++,
				b -> new BlockLogicCobble(b, Material.netherrack, null));
		}

		//gravel
		{
			GRAVEL_1 = new BlockBuilder(CompressionMain.MOD_ID)
				.setBlockSound(BlockSounds.GRAVEL)
				.setHardness(0.6F)
				.addTags(BlockTags.MINEABLE_BY_SHOVEL)
				.build("gravel.1",
					blockId++,
					b -> new BlockLogicCompressedGravel(b, SAND_1));
			GRAVEL_2 = new BlockBuilder(CompressionMain.MOD_ID)
				.setBlockSound(BlockSounds.GRAVEL)
				.setHardness(0.6F)
				.addTags(BlockTags.MINEABLE_BY_SHOVEL)
				.build("gravel.2",
					blockId++,
					b -> new BlockLogicCompressedGravel(b, SAND_2));
			GRAVEL_3 = new BlockBuilder(CompressionMain.MOD_ID)
				.setBlockSound(BlockSounds.GRAVEL)
				.setHardness(0.6F)
				.addTags(BlockTags.MINEABLE_BY_SHOVEL)
				.build("gravel.3",
					blockId++,
					b -> new BlockLogicCompressedGravel(b, SAND_3));
			GRAVEL_4 = new BlockBuilder(CompressionMain.MOD_ID)
				.setBlockSound(BlockSounds.GRAVEL)
				.setHardness(0.6F)
				.addTags(BlockTags.MINEABLE_BY_SHOVEL)
				.build("gravel.4",
					blockId++,
					b -> new BlockLogicCompressedGravel(b, SAND_4));
			GRAVEL_5 = new BlockBuilder(CompressionMain.MOD_ID)
				.setBlockSound(BlockSounds.GRAVEL)
				.setHardness(0.6F)
				.addTags(BlockTags.MINEABLE_BY_SHOVEL)
				.build("gravel.5",
					blockId++,
					b -> new BlockLogicCompressedGravel(b, SAND_5));
			GRAVEL_6 = new BlockBuilder(CompressionMain.MOD_ID)
				.setBlockSound(BlockSounds.GRAVEL)
				.setHardness(0.6F)
				.addTags(BlockTags.MINEABLE_BY_SHOVEL)
				.build("gravel.6",
					blockId++,
					b -> new BlockLogicCompressedGravel(b, SAND_6));
			GRAVEL_7 = new BlockBuilder(CompressionMain.MOD_ID)
				.setBlockSound(BlockSounds.GRAVEL)
				.setHardness(0.6F)
				.addTags(BlockTags.MINEABLE_BY_SHOVEL)
				.build("gravel.7",
					blockId++,
					b -> new BlockLogicCompressedGravel(b, SAND_7));
			GRAVEL_8 = new BlockBuilder(CompressionMain.MOD_ID)
				.setBlockSound(BlockSounds.GRAVEL)
				.setHardness(0.6F)
				.addTags(BlockTags.MINEABLE_BY_SHOVEL)
				.build("gravel.8",
					blockId++,
					b -> new BlockLogicCompressedGravel(b, SAND_8));
		}

		//sand
		{
			SAND_1 = new BlockBuilder(CompressionMain.MOD_ID)
				.setBlockSound(BlockSounds.SAND)
				.setHardness(0.5F)
				.addTags(BlockTags.MINEABLE_BY_SHOVEL, BlockTags.GROWS_SUGAR_CANE, BlockTags.GROWS_CACTI, BlockTags.CAVES_CUT_THROUGH, BlockTags.FIREFLIES_CAN_SPAWN)
				.build("sand.1",
					blockId++,
					b -> new BlockLogicSand(b));
			SAND_2 = new BlockBuilder(CompressionMain.MOD_ID)
				.setBlockSound(BlockSounds.SAND)
				.setHardness(0.5F)
				.addTags(BlockTags.MINEABLE_BY_SHOVEL, BlockTags.GROWS_SUGAR_CANE, BlockTags.GROWS_CACTI, BlockTags.CAVES_CUT_THROUGH, BlockTags.FIREFLIES_CAN_SPAWN)
				.build("sand.2",
					blockId++,
					b -> new BlockLogicSand(b));
			SAND_3 = new BlockBuilder(CompressionMain.MOD_ID)
				.setBlockSound(BlockSounds.SAND)
				.setHardness(0.5F)
				.addTags(BlockTags.MINEABLE_BY_SHOVEL, BlockTags.GROWS_SUGAR_CANE, BlockTags.GROWS_CACTI, BlockTags.CAVES_CUT_THROUGH, BlockTags.FIREFLIES_CAN_SPAWN)
				.build("sand.3",
					blockId++,
					b -> new BlockLogicSand(b));
			SAND_4 = new BlockBuilder(CompressionMain.MOD_ID)
				.setBlockSound(BlockSounds.SAND)
				.setHardness(0.5F)
				.addTags(BlockTags.MINEABLE_BY_SHOVEL, BlockTags.GROWS_SUGAR_CANE, BlockTags.GROWS_CACTI, BlockTags.CAVES_CUT_THROUGH, BlockTags.FIREFLIES_CAN_SPAWN)
				.build("sand.4",
					blockId++,
					b -> new BlockLogicSand(b));
			SAND_5 = new BlockBuilder(CompressionMain.MOD_ID)
				.setBlockSound(BlockSounds.SAND)
				.setHardness(0.5F)
				.addTags(BlockTags.MINEABLE_BY_SHOVEL, BlockTags.GROWS_SUGAR_CANE, BlockTags.GROWS_CACTI, BlockTags.CAVES_CUT_THROUGH, BlockTags.FIREFLIES_CAN_SPAWN)
				.build("sand.5",
					blockId++,
					b -> new BlockLogicSand(b));
			SAND_6 = new BlockBuilder(CompressionMain.MOD_ID)
				.setBlockSound(BlockSounds.SAND)
				.setHardness(0.5F)
				.addTags(BlockTags.MINEABLE_BY_SHOVEL, BlockTags.GROWS_SUGAR_CANE, BlockTags.GROWS_CACTI, BlockTags.CAVES_CUT_THROUGH, BlockTags.FIREFLIES_CAN_SPAWN)
				.build("sand.6",
					blockId++,
					b -> new BlockLogicSand(b));
			SAND_7 = new BlockBuilder(CompressionMain.MOD_ID)
				.setBlockSound(BlockSounds.SAND)
				.setHardness(0.5F)
				.addTags(BlockTags.MINEABLE_BY_SHOVEL, BlockTags.GROWS_SUGAR_CANE, BlockTags.GROWS_CACTI, BlockTags.CAVES_CUT_THROUGH, BlockTags.FIREFLIES_CAN_SPAWN)
				.build("sand.7",
					blockId++,
					b -> new BlockLogicSand(b));
			SAND_8 = new BlockBuilder(CompressionMain.MOD_ID)
				.setBlockSound(BlockSounds.SAND)
				.setHardness(0.5F)
				.addTags(BlockTags.MINEABLE_BY_SHOVEL, BlockTags.GROWS_SUGAR_CANE, BlockTags.GROWS_CACTI, BlockTags.CAVES_CUT_THROUGH, BlockTags.FIREFLIES_CAN_SPAWN)
				.build("sand.8",
					blockId++,
					b -> new BlockLogicSand(b));
		}

		//dirt
		{
			DIRT_1 = new BlockBuilder(CompressionMain.MOD_ID)
				.setBlockSound(BlockSounds.GRAVEL)
				.setHardness(0.5F)
				.addTags(BlockTags.MINEABLE_BY_SHOVEL, BlockTags.GROWS_FLOWERS, BlockTags.GROWS_SUGAR_CANE, BlockTags.GROWS_TREES, BlockTags.CAVES_CUT_THROUGH)
				.build("dirt.1",
					blockId++,
					b -> new BlockLogic(b, Material.dirt));
			DIRT_2 = new BlockBuilder(CompressionMain.MOD_ID)
				.setBlockSound(BlockSounds.GRAVEL)
				.setHardness(0.5F)
				.addTags(BlockTags.MINEABLE_BY_SHOVEL, BlockTags.GROWS_FLOWERS, BlockTags.GROWS_SUGAR_CANE, BlockTags.GROWS_TREES, BlockTags.CAVES_CUT_THROUGH)
				.build("dirt.2",
					blockId++,
					b -> new BlockLogic(b, Material.dirt));
			DIRT_3 = new BlockBuilder(CompressionMain.MOD_ID)
				.setBlockSound(BlockSounds.GRAVEL)
				.setHardness(0.5F)
				.addTags(BlockTags.MINEABLE_BY_SHOVEL, BlockTags.GROWS_FLOWERS, BlockTags.GROWS_SUGAR_CANE, BlockTags.GROWS_TREES, BlockTags.CAVES_CUT_THROUGH)
				.build("dirt.3",
					blockId++,
					b -> new BlockLogic(b, Material.dirt));
			DIRT_4 = new BlockBuilder(CompressionMain.MOD_ID)
				.setBlockSound(BlockSounds.GRAVEL)
				.setHardness(0.5F)
				.addTags(BlockTags.MINEABLE_BY_SHOVEL, BlockTags.GROWS_FLOWERS, BlockTags.GROWS_SUGAR_CANE, BlockTags.GROWS_TREES, BlockTags.CAVES_CUT_THROUGH)
				.build("dirt.4",
					blockId++,
					b -> new BlockLogic(b, Material.dirt));
			DIRT_5 = new BlockBuilder(CompressionMain.MOD_ID)
				.setBlockSound(BlockSounds.GRAVEL)
				.setHardness(0.5F)
				.addTags(BlockTags.MINEABLE_BY_SHOVEL, BlockTags.GROWS_FLOWERS, BlockTags.GROWS_SUGAR_CANE, BlockTags.GROWS_TREES, BlockTags.CAVES_CUT_THROUGH)
				.build("dirt.5",
					blockId++,
					b -> new BlockLogic(b, Material.dirt));
			DIRT_6 = new BlockBuilder(CompressionMain.MOD_ID)
				.setBlockSound(BlockSounds.GRAVEL)
				.setHardness(0.5F)
				.addTags(BlockTags.MINEABLE_BY_SHOVEL, BlockTags.GROWS_FLOWERS, BlockTags.GROWS_SUGAR_CANE, BlockTags.GROWS_TREES, BlockTags.CAVES_CUT_THROUGH)
				.build("dirt.6",
					blockId++,
					b -> new BlockLogic(b, Material.dirt));
			DIRT_7 = new BlockBuilder(CompressionMain.MOD_ID)
				.setBlockSound(BlockSounds.GRAVEL)
				.setHardness(0.5F)
				.addTags(BlockTags.MINEABLE_BY_SHOVEL, BlockTags.GROWS_FLOWERS, BlockTags.GROWS_SUGAR_CANE, BlockTags.GROWS_TREES, BlockTags.CAVES_CUT_THROUGH)
				.build("dirt.7",
					blockId++,
					b -> new BlockLogic(b, Material.dirt));
			DIRT_8 = new BlockBuilder(CompressionMain.MOD_ID)
				.setBlockSound(BlockSounds.GRAVEL)
				.setHardness(0.5F)
				.addTags(BlockTags.MINEABLE_BY_SHOVEL, BlockTags.GROWS_FLOWERS, BlockTags.GROWS_SUGAR_CANE, BlockTags.GROWS_TREES, BlockTags.CAVES_CUT_THROUGH)
				.build("dirt.8",
					blockId++,
					b -> new BlockLogic(b, Material.dirt));
		}

		initializeBlockDetails();
	}
}
