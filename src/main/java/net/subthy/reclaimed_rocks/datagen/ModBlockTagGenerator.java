package net.subthy.reclaimed_rocks.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.subthy.reclaimed_rocks.block.ModBlocks;
import net.minecraft.core.HolderLookup;
import net.minecraft.tags.BlockTags;

import java.util.concurrent.CompletableFuture;

public class ModBlockTagGenerator extends FabricTagProvider.BlockTagProvider {
    public ModBlockTagGenerator(FabricDataOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(output, lookupProvider);
    }

    @Override
    protected void addTags(HolderLookup.Provider pProvider) {
        getOrCreateTagBuilder(BlockTags.MINEABLE_WITH_PICKAXE)
                .add(ModBlocks.DOLOMITE,
                        ModBlocks.DOLOMITE_BRICKS,
                        ModBlocks.DOLOMITE_SLAB,
                        ModBlocks.DOLOMITE_STAIRS,
                        ModBlocks.DOLOMITE_COBBLESTONE,
                        ModBlocks.DOLOMITE_POLISHED_BLOCK,
                        ModBlocks.DOLOMITE_FANCY_BRICKS,
                        ModBlocks.DOLOMITE_POLISHED_SLAB,
                        ModBlocks.DOLOMITE_PILLAR,
                        ModBlocks.DOLOMITE_POLISHED_STAIRS,
                        ModBlocks.DOLOMITE_COBBLESTONE_STAIRS,
                        ModBlocks.DOLOMITE_COBBLESTONE_SLAB,
                        ModBlocks.DOLOMITE_BRICK_STAIRS,
                        ModBlocks.DOLOMITE_FANCY_BRICK_STAIRS,
                        ModBlocks.DOLOMITE_PAVED_BRICK_STAIRS,
                        ModBlocks.DOLOMITE_BRICK_SLAB,
                        ModBlocks.DOLOMITE_FANCY_BRICK_SLAB,
                        ModBlocks.DOLOMITE_CHISELED_BRICKS,
                        ModBlocks.DOLOMITE_LAYERED_BLOCK,
                        ModBlocks.DOLOMITE_BRICK_WALL,
                        ModBlocks.DOLOMITE_WALL,
                        ModBlocks.DOLOMITE_COBBLESTONE_WALL,
                        ModBlocks.DOLOMITE_FANCY_BRICK_WALL,
                        ModBlocks.DOLOMITE_POLISHED_WALL,
                        ModBlocks.DOLOMITE_PAVED_BRICK_WALL,
                        ModBlocks.DOLOMITE_LAYERED_SLAB,
                        ModBlocks.DOLOMITE_FANCY_BRICK_SLAB,
                        ModBlocks.DOLOMITE_PAVED_BRICKS,
                        ModBlocks.DOLOMITE_LAYERED_STAIRS,
                        ModBlocks.DOLOMITE_LAYERED_WALL,
                        ModBlocks.DOLOMITE_PAVED_BRICK_SLAB,

                        ModBlocks.WEATHERED_LIMESTONE,
                        ModBlocks.WEATHERED_LIMESTONE_COBBLESTONE,
                        ModBlocks.WEATHERED_LIMESTONE_BRICKS,
                        ModBlocks.WEATHERED_LIMESTONE_PILLAR,
                        ModBlocks.WEATHERED_LIMESTONE_CHISELED_BRICKS,
                        ModBlocks.WEATHERED_LIMESTONE_LAYERED_BLOCK,
                        ModBlocks.WEATHERED_LIMESTONE_POLISHED_BLOCK,
                        ModBlocks.WEATHERED_LIMESTONE_PAVED_BRICKS,
                        ModBlocks.WEATHERED_LIMESTONE_SLAB,
                        ModBlocks.WEATHERED_LIMESTONE_BRICK_SLAB,
                        ModBlocks.WEATHERED_LIMESTONE_POLISHED_SLAB,
                        ModBlocks.WEATHERED_LIMESTONE_COBBLESTONE_SLAB,
                        ModBlocks.WEATHERED_LIMESTONE_BRICK_STAIRS,
                        ModBlocks.WEATHERED_LIMESTONE_COBBLESTONE_STAIRS,
                        ModBlocks.WEATHERED_LIMESTONE_FANCY_BRICK_STAIRS,
                        ModBlocks.WEATHERED_LIMESTONE_PAVED_BRICK_STAIRS,
                        ModBlocks.WEATHERED_LIMESTONE_STAIRS,
                        ModBlocks.WEATHERED_LIMESTONE_COBBLESTONE_WALL,
                        ModBlocks.WEATHERED_LIMESTONE_BRICK_WALL,
                        ModBlocks.WEATHERED_LIMESTONE_POLISHED_WALL,
                        ModBlocks.WEATHERED_LIMESTONE_FANCY_BRICK_WALL,
                        ModBlocks.WEATHERED_LIMESTONE_PAVED_BRICK_WALL,
                        ModBlocks.WEATHERED_LIMESTONE_WALL,
                        ModBlocks.WEATHERED_LIMESTONE_LAYERED_SLAB,
                        ModBlocks.WEATHERED_LIMESTONE_FANCY_BRICK_SLAB,
                        ModBlocks.WEATHERED_LIMESTONE_FANCY_BRICKS,
                        ModBlocks.WEATHERED_LIMESTONE_LAYERED_STAIRS,
                        ModBlocks.WEATHERED_LIMESTONE_LAYERED_WALL,
                        ModBlocks.WEATHERED_LIMESTONE_PAVED_BRICK_SLAB,
                        ModBlocks.WEATHERED_LIMESTONE_POLISHED_STAIRS,

                        ModBlocks.GABBRO,
                        ModBlocks.GABBRO_COBBLESTONE,
                        ModBlocks.GABBRO_BRICKS,
                        ModBlocks.GABBRO_PILLAR,
                        ModBlocks.GABBRO_CHISELED_BRICKS,
                        ModBlocks.GABBRO_LAYERED_BLOCK,
                        ModBlocks.GABBRO_POLISHED_BLOCK,
                        ModBlocks.GABBRO_PAVED_BRICKS,
                        ModBlocks.GABBRO_SLAB,
                        ModBlocks.GABBRO_BRICK_SLAB,
                        ModBlocks.GABBRO_POLISHED_SLAB,
                        ModBlocks.GABBRO_COBBLESTONE_SLAB,
                        ModBlocks.GABBRO_BRICK_STAIRS,
                        ModBlocks.GABBRO_COBBLESTONE_STAIRS,
                        ModBlocks.GABBRO_FANCY_BRICK_STAIRS,
                        ModBlocks.GABBRO_PAVED_BRICK_STAIRS,
                        ModBlocks.GABBRO_STAIRS,
                        ModBlocks.GABBRO_COBBLESTONE_WALL,
                        ModBlocks.GABBRO_BRICK_WALL,
                        ModBlocks.GABBRO_POLISHED_WALL,
                        ModBlocks.GABBRO_FANCY_BRICK_WALL,
                        ModBlocks.GABBRO_PAVED_BRICK_WALL,
                        ModBlocks.GABBRO_WALL,
                        ModBlocks.GABBRO_LAYERED_SLAB,
                        ModBlocks.GABBRO_FANCY_BRICK_SLAB,
                        ModBlocks.GABBRO_FANCY_BRICKS,
                        ModBlocks.GABBRO_LAYERED_STAIRS,
                        ModBlocks.GABBRO_LAYERED_WALL,
                        ModBlocks.GABBRO_PAVED_BRICK_SLAB,
                        ModBlocks.GABBRO_POLISHED_STAIRS


                        );
        getOrCreateTagBuilder(BlockTags.WALLS)
                .add(ModBlocks.DOLOMITE_BRICK_WALL,
                        ModBlocks.DOLOMITE_COBBLESTONE_WALL,
                        ModBlocks.DOLOMITE_FANCY_BRICK_WALL,
                        ModBlocks.DOLOMITE_POLISHED_WALL,
                        ModBlocks.DOLOMITE_PAVED_BRICK_WALL,
                        ModBlocks.DOLOMITE_WALL,
                        ModBlocks.DOLOMITE_LAYERED_WALL,
                        ModBlocks.WEATHERED_LIMESTONE_COBBLESTONE_WALL,
                        ModBlocks.WEATHERED_LIMESTONE_FANCY_BRICK_WALL,
                        ModBlocks.WEATHERED_LIMESTONE_POLISHED_WALL,
                        ModBlocks.WEATHERED_LIMESTONE_PAVED_BRICK_WALL,
                        ModBlocks.WEATHERED_LIMESTONE_WALL,
                        ModBlocks.WEATHERED_LIMESTONE_BRICK_WALL,
                        ModBlocks.WEATHERED_LIMESTONE_LAYERED_WALL,
                        ModBlocks.GABBRO_COBBLESTONE_WALL,
                        ModBlocks.GABBRO_FANCY_BRICK_WALL,
                        ModBlocks.GABBRO_POLISHED_WALL,
                        ModBlocks.GABBRO_PAVED_BRICK_WALL,
                        ModBlocks.GABBRO_WALL,
                        ModBlocks.GABBRO_BRICK_WALL,
                        ModBlocks.GABBRO_LAYERED_WALL
                );

        getOrCreateTagBuilder(BlockTags.STAIRS)
                .add(ModBlocks.DOLOMITE_STAIRS,
                        ModBlocks.DOLOMITE_PAVED_BRICK_STAIRS,
                        ModBlocks.DOLOMITE_LAYERED_STAIRS,
                        ModBlocks.DOLOMITE_COBBLESTONE_STAIRS,
                        ModBlocks.DOLOMITE_FANCY_BRICK_STAIRS,
                        ModBlocks.DOLOMITE_POLISHED_STAIRS,
                        ModBlocks.WEATHERED_LIMESTONE_STAIRS,
                        ModBlocks.WEATHERED_LIMESTONE_LAYERED_STAIRS,
                        ModBlocks.WEATHERED_LIMESTONE_BRICK_STAIRS,
                        ModBlocks.WEATHERED_LIMESTONE_COBBLESTONE_STAIRS,
                        ModBlocks.WEATHERED_LIMESTONE_FANCY_BRICK_STAIRS,
                        ModBlocks.WEATHERED_LIMESTONE_PAVED_BRICK_STAIRS,
                        ModBlocks.WEATHERED_LIMESTONE_POLISHED_STAIRS,
                        ModBlocks.GABBRO_BRICK_STAIRS,
                        ModBlocks.GABBRO_LAYERED_STAIRS,
                        ModBlocks.GABBRO_COBBLESTONE_STAIRS,
                        ModBlocks.GABBRO_FANCY_BRICK_STAIRS,
                        ModBlocks.GABBRO_PAVED_BRICK_STAIRS,
                        ModBlocks.GABBRO_POLISHED_STAIRS,
                        ModBlocks.GABBRO_STAIRS
        );

        getOrCreateTagBuilder(BlockTags.SLABS)
                .add(ModBlocks.DOLOMITE_SLAB,
                        ModBlocks.DOLOMITE_LAYERED_SLAB,
                        ModBlocks.DOLOMITE_FANCY_BRICK_SLAB,
                        ModBlocks.DOLOMITE_BRICK_SLAB,
                        ModBlocks.DOLOMITE_POLISHED_SLAB,
                        ModBlocks.WEATHERED_LIMESTONE_LAYERED_SLAB,
                        ModBlocks.WEATHERED_LIMESTONE_BRICK_SLAB,
                        ModBlocks.WEATHERED_LIMESTONE_COBBLESTONE_SLAB,
                        ModBlocks.WEATHERED_LIMESTONE_FANCY_BRICK_SLAB,
                        ModBlocks.WEATHERED_LIMESTONE_POLISHED_SLAB,
                        ModBlocks.WEATHERED_LIMESTONE_SLAB,
                        ModBlocks.GABBRO_LAYERED_SLAB,
                        ModBlocks.GABBRO_BRICK_SLAB,
                        ModBlocks.GABBRO_COBBLESTONE_SLAB,
                        ModBlocks.GABBRO_FANCY_BRICK_SLAB,
                        ModBlocks.GABBRO_POLISHED_SLAB,
                        ModBlocks.GABBRO_SLAB
    );
    }

    @Override
    public String getName() {
        return "Block Tags";
    }
}