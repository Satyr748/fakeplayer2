package de.example.fakeplayers;

import com.mojang.authlib.GameProfile;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.fabricmc.fabric.api.entity.FakePlayer;
import net.minecraft.server.command.CommandManager;
import net.minecraft.server.command.ServerCommandSource;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.text.Text;
import net.minecraft.util.math.BlockPos;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public final class FakePlayersMod implements ModInitializer {
    public static final String MOD_ID = "fakeplayers";
    public static final Logger LOGGER =
            LoggerFactory.getLogger(MOD_ID);

    private static final int MAX_FAKE_PLAYERS = 200;

    private static final List<FakePlayer> FAKE_PLAYERS =
            new ArrayList<>();

    private static final String[] NAME_PARTS = {
            "Pixel", "Block", "Craft", "Nova",
            "Alex", "Mira", "Luna", "Steve",
            "Cloud", "Fox", "River", "Stone"
    };

    @Override
    public void onInitialize() {
        LOGGER.info("FakePlayers initialized.");

        CommandRegistrationCallback.EVENT.register(
                (dispatcher, registryAccess, environment) -> {

                    dispatcher.register(
                            CommandManager.literal("fakeplayer")
                                    .requires(
                                            CommandManager.requirePermissionLevel(
                                                    CommandManager.GAMEMASTERS_CHECK
                                            )
                                    )
                                    .then(
                                            CommandManager.literal("spawn")
                                                    .then(
                                                            CommandManager.argument(
                                                                    "anzahl",
                                                                    IntegerArgumentType.integer(
                                                                            1,
                                                                            MAX_FAKE_PLAYERS
                                                                    )
                                                            )
                                                                    .executes(context -> {
                                                                        ServerCommandSource source =
                                                                                context.getSource();

                                                                        int amount =
                                                                                IntegerArgumentType.getInteger(
                                                                                        context,
                                                                                        "anzahl"
                                                                                );

                                                                        ServerWorld world =
                                                                                source.getWorld();

                                                                        BlockPos origin =
                                                                                BlockPos.ofFloored(
                                                                                        source.getPosition()
                                                                                );

                                                                        int spawned = 0;

                                                                        for (int i = 0; i < amount; i++) {
                                                                            if (FAKE_PLAYERS.size()
                                                                                    >= MAX_FAKE_PLAYERS) {
                                                                                break;
                                                                            }

                                                                            UUID uuid =
                                                                                    UUID.randomUUID();

                                                                            String name =
                                                                                    NAME_PARTS[
                                                                                            (int) (Math.random()
                                                                                                    * NAME_PARTS.length)
                                                                                    ]
                                                                                            + uuid.toString()
                                                                                            .substring(0, 4);

                                                                            GameProfile profile =
                                                                                    new GameProfile(
                                                                                            uuid,
                                                                                            name
                                                                                    );

                                                                            FakePlayer fake =
                                                                                    FakePlayer.get(
                                                                                            world,
                                                                                            profile
                                                                                    );

                                                                            int corner = i % 4;
                                                                            int layer = i / 4;

                                                                            int row = layer / 5;
                                                                            int column = layer % 5;

                                                                            int xDirection =
                                                                                    (corner == 0 || corner == 2)
                                                                                            ? -1 : 1;

                                                                            int zDirection =
                                                                                    (corner == 0 || corner == 1)
                                                                                            ? -1 : 1;

                                                                            double x =
                                                                                    origin.getX()
                                                                                            + xDirection
                                                                                            * (3.0 + column * 1.5);

                                                                            double z =
                                                                                    origin.getZ()
                                                                                            + zDirection
                                                                                            * (3.0 + row * 1.5);

                                                                            fake.refreshPositionAndAngles(
                                                                                    x,
                                                                                    origin.getY(),
                                                                                    z,
                                                                                    0.0F,
                                                                                    0.0F
                                                                            );

                                                                            if (world.spawnEntity(fake)) {
                                                                                FAKE_PLAYERS.add(fake);
                                                                                spawned++;
                                                                            }
                                                                        }

                                                                        int finalSpawned = spawned;

                                                                        source.sendFeedback(
                                                                                () -> Text.literal(
                                                                                        "FakePlayers: "
                                                                                                + finalSpawned
                                                                                                + " Fake-Player erstellt. Insgesamt: "
                                                                                                + FAKE_PLAYERS.size()
                                                                                                + "/"
                                                                                                + MAX_FAKE_PLAYERS
                                                                                ),
                                                                                true
                                                                        );

                                                                        return spawned;
                                                                    })
                                                    )
                                    )
                    );
                }
        );
    }
}
