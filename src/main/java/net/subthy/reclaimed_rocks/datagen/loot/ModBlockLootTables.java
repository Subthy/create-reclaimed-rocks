package net.subthy.reclaimed_rocks.datagen.loot;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootTableProvider;
import net.minecraft.core.HolderLookup;
import net.subthy.reclaimed_rocks.block.ModBlocks;

import java.util.concurrent.CompletableFuture;

public class ModBlockLootTables extends FabricBlockLootTableProvider {
    public ModBlockLootTables(FabricDataOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries);
    }

    @Override
    public void generate() {

        add(ModBlocks.DOLOMITE, (arg) -> createSingleItemTableWithSilkTouch(arg, ModBlocks.DOLOMITE_COBBLESTONE));
        add(ModBlocks.WEATHERED_LIMESTONE, (arg) -> createSingleItemTableWithSilkTouch(arg, ModBlocks.WEATHERED_LIMESTONE_COBBLESTONE));
        add(ModBlocks.GABBRO, (arg) -> createSingleItemTableWithSilkTouch(arg, ModBlocks.GABBRO_COBBLESTONE));
        //DOLOMITE
        this.dropSelf(ModBlocks.DOLOMITE_BRICKS);
        this.dropSelf(ModBlocks.DOLOMITE_COBBLESTONE);
        this.dropSelf(ModBlocks.DOLOMITE_POLISHED_BLOCK);
        this.dropSelf(ModBlocks.DOLOMITE_PAVED_BRICKS);
        this.dropSelf(ModBlocks.DOLOMITE_FANCY_BRICKS);
        this.dropSelf(ModBlocks.DOLOMITE_PILLAR);
        this.dropSelf(ModBlocks.DOLOMITE_CHISELED_BRICKS);
        this.dropSelf(ModBlocks.DOLOMITE_LAYERED_BLOCK);
        // WEATHERED_LIMESTONE
        this.dropSelf(ModBlocks.WEATHERED_LIMESTONE_BRICKS);
        this.dropSelf(ModBlocks.WEATHERED_LIMESTONE_COBBLESTONE);
        this.dropSelf(ModBlocks.WEATHERED_LIMESTONE_LAYERED_BLOCK);
        this.dropSelf(ModBlocks.WEATHERED_LIMESTONE_POLISHED_BLOCK);
        this.dropSelf(ModBlocks.WEATHERED_LIMESTONE_PAVED_BRICKS);
        this.dropSelf(ModBlocks.WEATHERED_LIMESTONE_FANCY_BRICKS);
        this.dropSelf(ModBlocks.WEATHERED_LIMESTONE_PILLAR);
        this.dropSelf(ModBlocks.WEATHERED_LIMESTONE_CHISELED_BRICKS);
        // GABBRO
        this.dropSelf(ModBlocks.GABBRO_BRICKS);
        this.dropSelf(ModBlocks.GABBRO_COBBLESTONE);
        this.dropSelf(ModBlocks.GABBRO_LAYERED_BLOCK);
        this.dropSelf(ModBlocks.GABBRO_POLISHED_BLOCK);
        this.dropSelf(ModBlocks.GABBRO_PAVED_BRICKS);
        this.dropSelf(ModBlocks.GABBRO_FANCY_BRICKS);
        this.dropSelf(ModBlocks.GABBRO_PILLAR);
        this.dropSelf(ModBlocks.GABBRO_CHISELED_BRICKS);
        // Slab
        //Dolomite
        this.add(ModBlocks.DOLOMITE_SLAB,
                block -> createSlabItemTable(ModBlocks.DOLOMITE_SLAB));
        this.add(ModBlocks.DOLOMITE_PAVED_BRICK_SLAB,
                block -> createSlabItemTable(ModBlocks.DOLOMITE_PAVED_BRICK_SLAB));
        this.add(ModBlocks.DOLOMITE_COBBLESTONE_SLAB,
                block -> createSlabItemTable(ModBlocks.DOLOMITE_COBBLESTONE_SLAB));
        this.add(ModBlocks.DOLOMITE_POLISHED_SLAB,
                block -> createSlabItemTable(ModBlocks.DOLOMITE_POLISHED_SLAB));
        this.add(ModBlocks.DOLOMITE_BRICK_SLAB,
                block -> createSlabItemTable(ModBlocks.DOLOMITE_BRICK_SLAB));
        this.add(ModBlocks.DOLOMITE_FANCY_BRICK_SLAB,
                block -> createSlabItemTable(ModBlocks.DOLOMITE_FANCY_BRICK_SLAB));
        this.add(ModBlocks.DOLOMITE_LAYERED_SLAB,
                block -> createSlabItemTable(ModBlocks.DOLOMITE_LAYERED_SLAB));
        // Limestone
        this.add(ModBlocks.WEATHERED_LIMESTONE_SLAB,
                block -> createSlabItemTable(ModBlocks.WEATHERED_LIMESTONE_SLAB));
        this.add(ModBlocks.WEATHERED_LIMESTONE_PAVED_BRICK_SLAB,
                block -> createSlabItemTable(ModBlocks.WEATHERED_LIMESTONE_PAVED_BRICK_SLAB));
        this.add(ModBlocks.WEATHERED_LIMESTONE_COBBLESTONE_SLAB,
                block -> createSlabItemTable(ModBlocks.WEATHERED_LIMESTONE_COBBLESTONE_SLAB));
        this.add(ModBlocks.WEATHERED_LIMESTONE_POLISHED_SLAB,
                block -> createSlabItemTable(ModBlocks.WEATHERED_LIMESTONE_POLISHED_SLAB));
        this.add(ModBlocks.WEATHERED_LIMESTONE_BRICK_SLAB,
                block -> createSlabItemTable(ModBlocks.WEATHERED_LIMESTONE_BRICK_SLAB));
        this.add(ModBlocks.WEATHERED_LIMESTONE_FANCY_BRICK_SLAB,
                block -> createSlabItemTable(ModBlocks.WEATHERED_LIMESTONE_FANCY_BRICK_SLAB));
        this.add(ModBlocks.WEATHERED_LIMESTONE_LAYERED_SLAB,
                block -> createSlabItemTable(ModBlocks.WEATHERED_LIMESTONE_LAYERED_SLAB));
        // GABBRO
        this.add(ModBlocks.GABBRO_SLAB,
                block -> createSlabItemTable(ModBlocks.GABBRO_SLAB));
        this.add(ModBlocks.GABBRO_PAVED_BRICK_SLAB,
                block -> createSlabItemTable(ModBlocks.GABBRO_PAVED_BRICK_SLAB));
        this.add(ModBlocks.GABBRO_COBBLESTONE_SLAB,
                block -> createSlabItemTable(ModBlocks.GABBRO_COBBLESTONE_SLAB));
        this.add(ModBlocks.GABBRO_POLISHED_SLAB,
                block -> createSlabItemTable(ModBlocks.GABBRO_POLISHED_SLAB));
        this.add(ModBlocks.GABBRO_BRICK_SLAB,
                block -> createSlabItemTable(ModBlocks.GABBRO_BRICK_SLAB));
        this.add(ModBlocks.GABBRO_FANCY_BRICK_SLAB,
                block -> createSlabItemTable(ModBlocks.GABBRO_FANCY_BRICK_SLAB));
        this.add(ModBlocks.GABBRO_LAYERED_SLAB,
                block -> createSlabItemTable(ModBlocks.GABBRO_LAYERED_SLAB));
        //Stair
        // Dolomite
        this.dropSelf(ModBlocks.DOLOMITE_STAIRS);
        this.dropSelf(ModBlocks.DOLOMITE_POLISHED_STAIRS);
        this.dropSelf(ModBlocks.DOLOMITE_COBBLESTONE_STAIRS);
        this.dropSelf(ModBlocks.DOLOMITE_BRICK_STAIRS);
        this.dropSelf(ModBlocks.DOLOMITE_FANCY_BRICK_STAIRS);
        this.dropSelf(ModBlocks.DOLOMITE_PAVED_BRICK_STAIRS);
        this.dropSelf(ModBlocks.DOLOMITE_LAYERED_STAIRS);
        // Limestone
        this.dropSelf(ModBlocks.WEATHERED_LIMESTONE_STAIRS);
        this.dropSelf(ModBlocks.WEATHERED_LIMESTONE_POLISHED_STAIRS);
        this.dropSelf(ModBlocks.WEATHERED_LIMESTONE_COBBLESTONE_STAIRS);
        this.dropSelf(ModBlocks.WEATHERED_LIMESTONE_BRICK_STAIRS);
        this.dropSelf(ModBlocks.WEATHERED_LIMESTONE_FANCY_BRICK_STAIRS);
        this.dropSelf(ModBlocks.WEATHERED_LIMESTONE_PAVED_BRICK_STAIRS);
        this.dropSelf(ModBlocks.WEATHERED_LIMESTONE_LAYERED_STAIRS);
        // GABBRO
        this.dropSelf(ModBlocks.GABBRO_STAIRS);
        this.dropSelf(ModBlocks.GABBRO_POLISHED_STAIRS);
        this.dropSelf(ModBlocks.GABBRO_COBBLESTONE_STAIRS);
        this.dropSelf(ModBlocks.GABBRO_BRICK_STAIRS);
        this.dropSelf(ModBlocks.GABBRO_FANCY_BRICK_STAIRS);
        this.dropSelf(ModBlocks.GABBRO_PAVED_BRICK_STAIRS);
        this.dropSelf(ModBlocks.GABBRO_LAYERED_STAIRS);

        // Wall
        // Dolomite
        this.dropSelf(ModBlocks.DOLOMITE_BRICK_WALL);
        this.dropSelf(ModBlocks.DOLOMITE_WALL);
        this.dropSelf(ModBlocks.DOLOMITE_POLISHED_WALL);
        this.dropSelf(ModBlocks.DOLOMITE_PAVED_BRICK_WALL);
        this.dropSelf(ModBlocks.DOLOMITE_FANCY_BRICK_WALL);
        this.dropSelf(ModBlocks.DOLOMITE_COBBLESTONE_WALL);
        this.dropSelf(ModBlocks.DOLOMITE_LAYERED_WALL);
        // Limestone
        this.dropSelf(ModBlocks.WEATHERED_LIMESTONE_BRICK_WALL);
        this.dropSelf(ModBlocks.WEATHERED_LIMESTONE_WALL);
        this.dropSelf(ModBlocks.WEATHERED_LIMESTONE_POLISHED_WALL);
        this.dropSelf(ModBlocks.WEATHERED_LIMESTONE_PAVED_BRICK_WALL);
        this.dropSelf(ModBlocks.WEATHERED_LIMESTONE_FANCY_BRICK_WALL);
        this.dropSelf(ModBlocks.WEATHERED_LIMESTONE_COBBLESTONE_WALL);
        this.dropSelf(ModBlocks.WEATHERED_LIMESTONE_LAYERED_WALL);
        // GABBRO
        this.dropSelf(ModBlocks.GABBRO_BRICK_WALL);
        this.dropSelf(ModBlocks.GABBRO_WALL);
        this.dropSelf(ModBlocks.GABBRO_POLISHED_WALL);
        this.dropSelf(ModBlocks.GABBRO_PAVED_BRICK_WALL);
        this.dropSelf(ModBlocks.GABBRO_FANCY_BRICK_WALL);
        this.dropSelf(ModBlocks.GABBRO_COBBLESTONE_WALL);
        this.dropSelf(ModBlocks.GABBRO_LAYERED_WALL);

    }
}
