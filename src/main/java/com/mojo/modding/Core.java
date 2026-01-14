package com.mojo.modding;

import com.hypixel.hytale.logger.HytaleLogger;
import com.mojo.modding.commands.TestingCommand;
import com.hypixel.hytale.server.core.plugin.JavaPlugin;
import com.hypixel.hytale.server.core.plugin.JavaPluginInit;


import javax.annotation.Nonnull;
import java.util.logging.Level;

public class Core extends JavaPlugin {

    private static final HytaleLogger LOGGER = HytaleLogger.getLogger();

    public Core(@Nonnull JavaPluginInit init) {
        super(init);
    }

    @Override
    protected void setup() {
        super.setup();
//        this.getCodecRegistry(Interaction.CODEC).register("", TorchInteraction.class, TorchInteraction.CODEC);

        // Register Commands
        this.getCommandRegistry().registerCommand(new TestingCommand());
    }

    @Override
    protected void shutdown() {
        super.shutdown();
        getLogger().at(Level.FINE).log("Modding plugin is shutting down.");
    }

    /**
     * Logs an info message.
     */
    public static void logInfo(String message) {
        LOGGER.atInfo().log(message);
    }

    /**
     * Logs a message at the specified level.
     */
    public static void logInfo(String message, Level level) {
        LOGGER.at(level).log(message);
    }

    @Nonnull
    public HytaleLogger getLogger() { return LOGGER; }


}
