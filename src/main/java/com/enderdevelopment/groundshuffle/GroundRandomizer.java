package com.enderdevelopment.groundshuffle;

import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.Heightmap;

public final class GroundRandomizer {
    private static final int TICKS_BETWEEN_SHUFFLES = 10;
    private static final int BLOCKS_PER_PLAYER = 2;
    private static final int SEARCH_RADIUS = 24;
    private static final Block[] GROUND_BLOCKS = {
            Blocks.STONE, Blocks.GRANITE, Blocks.DIORITE, Blocks.ANDESITE,
            Blocks.DEEPSLATE, Blocks.TUFF, Blocks.CALCITE, Blocks.DRIPSTONE_BLOCK,
            Blocks.GRASS_BLOCK, Blocks.DIRT, Blocks.COARSE_DIRT, Blocks.PODZOL,
            Blocks.MUD, Blocks.SAND, Blocks.RED_SAND, Blocks.GRAVEL,
            Blocks.CLAY, Blocks.SNOW_BLOCK, Blocks.ICE, Blocks.PACKED_ICE,
            Blocks.OAK_PLANKS, Blocks.SPRUCE_PLANKS, Blocks.BIRCH_PLANKS,
            Blocks.JUNGLE_PLANKS, Blocks.ACACIA_PLANKS, Blocks.DARK_OAK_PLANKS,
            Blocks.MANGROVE_PLANKS, Blocks.CHERRY_PLANKS, Blocks.BAMBOO_PLANKS,
            Blocks.OAK_LOG, Blocks.SPRUCE_LOG, Blocks.BIRCH_LOG, Blocks.JUNGLE_LOG,
            Blocks.ACACIA_LOG, Blocks.DARK_OAK_LOG, Blocks.MANGROVE_LOG,
            Blocks.CHERRY_LOG, Blocks.BAMBOO_BLOCK, Blocks.BRICKS,
            Blocks.SANDSTONE, Blocks.RED_SANDSTONE, Blocks.QUARTZ_BLOCK,
            Blocks.IRON_BLOCK,
            Blocks.GOLD_BLOCK, Blocks.DIAMOND_BLOCK, Blocks.EMERALD_BLOCK,
            Blocks.AMETHYST_BLOCK, Blocks.HAY_BLOCK, Blocks.BONE_BLOCK,
            Blocks.MOSS_BLOCK, Blocks.MOSSY_COBBLESTONE, Blocks.COBBLESTONE,
            Blocks.STONE_BRICKS, Blocks.MOSSY_STONE_BRICKS, Blocks.NETHERRACK,
            Blocks.SOUL_SAND, Blocks.SOUL_SOIL, Blocks.BLACKSTONE,
            Blocks.BASALT, Blocks.END_STONE, Blocks.PRISMARINE, Blocks.OBSIDIAN
    };

    private GroundRandomizer() {
    }

    public static void initialize() {
        ServerTickEvents.END_LEVEL_TICK.register(GroundRandomizer::onLevelTick);
    }

    private static void onLevelTick(ServerLevel level) {
        if (level.getGameTime() % TICKS_BETWEEN_SHUFFLES != 0) {
            return;
        }

        for (ServerPlayer player : level.players()) {
            shuffleNearPlayer(level, player);
        }
    }

    private static void shuffleNearPlayer(ServerLevel level, ServerPlayer player) {
        RandomSource random = RandomSource.create();
        for (int attempt = 0; attempt < BLOCKS_PER_PLAYER; attempt++) {
            int x = player.blockPosition().getX() + random.nextInt(SEARCH_RADIUS * 2 + 1) - SEARCH_RADIUS;
            int z = player.blockPosition().getZ() + random.nextInt(SEARCH_RADIUS * 2 + 1) - SEARCH_RADIUS;
            int surfaceY = level.getHeight(Heightmap.Types.WORLD_SURFACE, x, z) - 1;
            BlockPos position = new BlockPos(x, surfaceY, z);

            if (!level.isInWorldBounds(position) || !level.getBlockState(position).isSolid()) {
                continue;
            }

            Block block = GROUND_BLOCKS[random.nextInt(GROUND_BLOCKS.length)];
            level.setBlock(position, block.defaultBlockState(), 3);
        }
    }
}
