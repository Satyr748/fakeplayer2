package de.example.fakeplayers;

import com.mojang.brigadier.arguments.IntegerArgumentType;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.command.permission.PermissionCheck;
import net.minecraft.server.command.CommandManager;
import net.minecraft.server.command.ServerCommandSource;
import net.minecraft.text.Text;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class FakePlayersMod implements ModInitializer {
    public static final String MOD_ID = "fakeplayers";
    public static final Logger LOGGER =
            LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        LOGGER.info("FakePlayers addon initialized.");

        CommandRegistrationCallback.EVENT.register(
                (dispatcher, registryAccess, environment) -> {

                    dispatcher.register(
                            CommandManager.literal("fakeplayer")
                                    .requires(
                                            CommandManager.requirePermissionLevel(
                                                    PermissionCheck.OPERATOR
                                            )
                                    )
                                    .executes(context -> {
                                        context.getSource().sendFeedback(
                                                () -> Text.literal(
                                                        "FakePlayers: Nutze /fakeplayer spawn <Anzahl>"
                                                ),
                                                false
                                        );
                                        return 1;
                                    })
                                    .then(
                                            CommandManager.literal("spawn")
                                                    .then(
                                                            CommandManager.argument(
                                                                    "anzahl",
                                                                    IntegerArgumentType.integer(1, 200)
                                                            )
                                                                    .executes(context -> {
                                                                        ServerCommandSource source =
                                                                                context.getSource();

                                                                        int anzahl =
                                                                                IntegerArgumentType.getInteger(
                                                                                        context,
                                                                                        "anzahl"
                                                                                );

                                                                        source.sendFeedback(
                                                                                () -> Text.literal(
                                                                                        "FakePlayers: Befehl erkannt! Anzahl: "
                                                                                                + anzahl
                                                                                                + "."
                                                                                ),
                                                                                false
                                                                        );

                                                                        return 1;
                                                                    })
                                                    )
                                    )
                    );
                }
        );
    }
}
