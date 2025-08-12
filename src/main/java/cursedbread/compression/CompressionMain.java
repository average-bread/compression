package cursedbread.compression;

import cursedbread.compression.block.CompressionBlocks;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import turniplabs.halplibe.util.GameStartEntrypoint;
import turniplabs.halplibe.util.RecipeEntrypoint;
import turniplabs.halplibe.util.TomlConfigHandler;
import turniplabs.halplibe.util.toml.Toml;


public class CompressionMain implements ModInitializer, GameStartEntrypoint, ClientModInitializer {
    public static final String MOD_ID = "compression";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);
    @Override
    public void onInitialize() {
        LOGGER.info("compression.");
    }

	private static final Toml TOML = new Toml("1 is enabled, 0 is disabled");
	public static final TomlConfigHandler CFG;

	static {
		TOML.addCategory("IDs")
			//.addEntry("Starting_item_id", 19000)
			.addEntry("Starting_block_id", 11000);

		CFG = new TomlConfigHandler(MOD_ID, TOML);

		CompressionBlocks.blockId = CFG.getInt("IDs.Starting_block_id");
	}

	@Override
	public void beforeGameStart() {
		new CompressionBlocks().initilizeBlocks();
	}

	@Override
	public void afterGameStart() {

	}

	@Override
	public void onInitializeClient() {
		new CompressionModels();
	}
}
