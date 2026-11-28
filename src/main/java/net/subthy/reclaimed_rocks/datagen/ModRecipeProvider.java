package net.subthy.reclaimed_rocks.datagen;

import net.minecraft.advancements.critereon.ItemPredicate;
import net.minecraft.core.HolderLookup;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.data.recipes.*;
import net.minecraft.world.item.crafting.AbstractCookingRecipe;
import net.minecraft.world.item.crafting.SmeltingRecipe;
import net.minecraft.world.item.crafting.BlastingRecipe;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.StonecutterRecipe;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.AirBlock;
import net.minecraft.world.level.block.Block;
import net.subthy.reclaimed_rocks.ReclaimedRocksMod;
import net.subthy.reclaimed_rocks.block.ModBlocks;

import java.util.List;
import java.util.concurrent.CompletableFuture;

public class ModRecipeProvider extends FabricRecipeProvider {
    // Lists
    private static final List<ItemLike> DOLOMITE_SMELTABLES = List.of(ModBlocks.DOLOMITE_COBBLESTONE);
    private static final List<ItemLike> WEATHERED_LIMESTONE_SMELTABLES = List.of(ModBlocks.WEATHERED_LIMESTONE_COBBLESTONE);
    private static final List<ItemLike> GOBBRO_SMELTABLES = List.of(ModBlocks.GABBRO_COBBLESTONE);

    public ModRecipeProvider(FabricDataOutput pOutput, CompletableFuture<HolderLookup.Provider> pRegistries) {
        super(pOutput, pRegistries);
    }

    @Override
    public void buildRecipes(RecipeOutput pWriter) {
        // Shapped Recipess
            // Dolomite Stairs stair
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.DOLOMITE_STAIRS,4)
                .pattern("A  ")
                .pattern("AA ")
                .pattern("AAA")
                .define('A', ModBlocks.DOLOMITE)
                .unlockedBy("has_Dolomite", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(ModBlocks.DOLOMITE).build()))
                .save(pWriter, "reclaimed_rocks:craftingtable_dolomite_stairs");

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.DOLOMITE_LAYERED_STAIRS,4)
                .pattern("A  ")
                .pattern("AA ")
                .pattern("AAA")
                .define('A', ModBlocks.DOLOMITE_LAYERED_BLOCK)
                .unlockedBy("has_Dolomite", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(ModBlocks.DOLOMITE_LAYERED_BLOCK).build()))
                .save(pWriter, "reclaimed_rocks:craftingtable_dolomite_layered_stairs");

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.DOLOMITE_COBBLESTONE_STAIRS,4)
                .pattern("A  ")
                .pattern("AA ")
                .pattern("AAA")
                .define('A', ModBlocks.DOLOMITE_COBBLESTONE)
                .unlockedBy("has_dolomite_cobblestone", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(ModBlocks.DOLOMITE_COBBLESTONE).build()))
                .save(pWriter, "reclaimed_rocks:craftingtable_dolomite_cobblestone_stairs");

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.DOLOMITE_FANCY_BRICK_STAIRS,4)
                .pattern("A  ")
                .pattern("AA ")
                .pattern("AAA")
                .define('A', ModBlocks.DOLOMITE_FANCY_BRICKS)
                .unlockedBy("has_dolomite_fancy_bricks", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(ModBlocks.DOLOMITE_FANCY_BRICKS).build()))
                .save(pWriter, "reclaimed_rocks:craftingtable_dolomite_fancy_brick_stairs");

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.DOLOMITE_PAVED_BRICK_STAIRS,4)
                .pattern("A  ")
                .pattern("AA ")
                .pattern("AAA")
                .define('A', ModBlocks.DOLOMITE_PAVED_BRICKS)
                .unlockedBy("has_dolomite_paved_bricks", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(ModBlocks.DOLOMITE_PAVED_BRICKS).build()))
                .save(pWriter, "reclaimed_rocks:craftingtable_dolomite_paved_brick_stairs");

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.DOLOMITE_BRICK_STAIRS,4)
                .pattern("A  ")
                .pattern("AA ")
                .pattern("AAA")
                .define('A', ModBlocks.DOLOMITE_BRICKS)
                .unlockedBy("has_dolomite_bricks", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(ModBlocks.DOLOMITE_BRICKS).build()))
                .save(pWriter, "reclaimed_rocks:craftingtable_dolomite_brick_stairs");

            //Gabbro stair
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.GABBRO_STAIRS,4)
                .pattern("A  ")
                .pattern("AA ")
                .pattern("AAA")
                .define('A', ModBlocks.GABBRO)
                .unlockedBy("has_gabbro", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(ModBlocks.GABBRO).build()))
                .save(pWriter, "reclaimed_rocks:craftingtable_gabbro_stairs");

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.GABBRO_LAYERED_STAIRS,4)
                .pattern("A  ")
                .pattern("AA ")
                .pattern("AAA")
                .define('A', ModBlocks.GABBRO_LAYERED_BLOCK)
                .unlockedBy("has_gabbro", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(ModBlocks.GABBRO_LAYERED_BLOCK).build()))
                .save(pWriter, "reclaimed_rocks:craftingtable_gabbro_layered_stairs");

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.GABBRO_COBBLESTONE_STAIRS,4)
                .pattern("A  ")
                .pattern("AA ")
                .pattern("AAA")
                .define('A', ModBlocks.GABBRO_COBBLESTONE)
                .unlockedBy("has_gabbro_cobblestone", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(ModBlocks.GABBRO_COBBLESTONE).build()))
                .save(pWriter, "reclaimed_rocks:craftingtable_gabbro_cobblestone_stairs");

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.GABBRO_FANCY_BRICK_STAIRS,4)
                .pattern("A  ")
                .pattern("AA ")
                .pattern("AAA")
                .define('A', ModBlocks.GABBRO_FANCY_BRICKS)
                .unlockedBy("has_gabbro_fancy_bricks", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(ModBlocks.GABBRO_FANCY_BRICKS).build()))
                .save(pWriter, "reclaimed_rocks:craftingtable_gabbro_fancy_brick_stairs");

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.GABBRO_PAVED_BRICK_STAIRS,4)
                .pattern("A  ")
                .pattern("AA ")
                .pattern("AAA")
                .define('A', ModBlocks.GABBRO_PAVED_BRICKS)
                .unlockedBy("has_gabbro_paved_bricks", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(ModBlocks.GABBRO_PAVED_BRICKS).build()))
                .save(pWriter, "reclaimed_rocks:craftingtable_gabbro_paved_brick_stairs");

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.GABBRO_BRICK_STAIRS,4)
                .pattern("A  ")
                .pattern("AA ")
                .pattern("AAA")
                .define('A', ModBlocks.GABBRO_BRICKS)
                .unlockedBy("has_gabbro_bricks", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(ModBlocks.GABBRO_BRICKS).build()))
                .save(pWriter, "reclaimed_rocks:craftingtable_gabbro_brick_stairs");

            // Weathered Limestone stair
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.WEATHERED_LIMESTONE_STAIRS,4)
                .pattern("A  ")
                .pattern("AA ")
                .pattern("AAA")
                .define('A', ModBlocks.WEATHERED_LIMESTONE)
                .unlockedBy("has_weathered_limestone", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(ModBlocks.WEATHERED_LIMESTONE).build()))
                .save(pWriter, "reclaimed_rocks:craftingtable_weathered_limestone_stairs");

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.WEATHERED_LIMESTONE_LAYERED_STAIRS,4)
                .pattern("A  ")
                .pattern("AA ")
                .pattern("AAA")
                .define('A', ModBlocks.WEATHERED_LIMESTONE_LAYERED_BLOCK)
                .unlockedBy("has_weathered_limestone", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(ModBlocks.WEATHERED_LIMESTONE_LAYERED_BLOCK).build()))
                .save(pWriter, "reclaimed_rocks:craftingtable_weathered_limestone_layered_stairs");

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.WEATHERED_LIMESTONE_COBBLESTONE_STAIRS,4)
                .pattern("A  ")
                .pattern("AA ")
                .pattern("AAA")
                .define('A', ModBlocks.WEATHERED_LIMESTONE_COBBLESTONE)
                .unlockedBy("has_weathered_limestone_cobblestone", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(ModBlocks.WEATHERED_LIMESTONE_COBBLESTONE).build()))
                .save(pWriter, "reclaimed_rocks:craftingtable_weathered_limestone_cobblestone_stairs");

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.WEATHERED_LIMESTONE_FANCY_BRICK_STAIRS,4)
                .pattern("A  ")
                .pattern("AA ")
                .pattern("AAA")
                .define('A', ModBlocks.WEATHERED_LIMESTONE_FANCY_BRICKS)
                .unlockedBy("has_weathered_limestone_fancy_bricks", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(ModBlocks.WEATHERED_LIMESTONE_FANCY_BRICKS).build()))
                .save(pWriter, "reclaimed_rocks:craftingtable_weathered_limestone_fancy_brick_stairs");

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.WEATHERED_LIMESTONE_PAVED_BRICK_STAIRS,4)
                .pattern("A  ")
                .pattern("AA ")
                .pattern("AAA")
                .define('A', ModBlocks.WEATHERED_LIMESTONE_PAVED_BRICKS)
                .unlockedBy("has_weathered_limestone_paved_bricks", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(ModBlocks.WEATHERED_LIMESTONE_PAVED_BRICKS).build()))
                .save(pWriter, "reclaimed_rocks:craftingtable_weathered_limestone_paved_brick_stairs");

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.WEATHERED_LIMESTONE_BRICK_STAIRS,4)
                .pattern("A  ")
                .pattern("AA ")
                .pattern("AAA")
                .define('A', ModBlocks.WEATHERED_LIMESTONE_BRICKS)
                .unlockedBy("has_weathered_limestone_bricks", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(ModBlocks.WEATHERED_LIMESTONE_BRICKS).build()))
                .save(pWriter, "reclaimed_rocks:craftingtable_weathered_limestone_brick_stairs");

        // Dolomite Stairs slab
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.DOLOMITE_SLAB,2)
                .pattern("AA")
                .define('A', ModBlocks.DOLOMITE)
                .unlockedBy("has_Dolomite", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(ModBlocks.DOLOMITE).build()))
                .save(pWriter, "reclaimed_rocks:craftingtable_dolomite_slab");

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.DOLOMITE_LAYERED_SLAB,2)
                .pattern("AA")
                .define('A', ModBlocks.DOLOMITE_LAYERED_BLOCK)
                .unlockedBy("has_Dolomite_layered", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(ModBlocks.DOLOMITE_LAYERED_BLOCK).build()))
                .save(pWriter, "reclaimed_rocks:craftingtable_dolomite_layered_slab");

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.DOLOMITE_COBBLESTONE_SLAB,2)
                .pattern("AA")
                .define('A', ModBlocks.DOLOMITE_COBBLESTONE)
                .unlockedBy("has_Dolomite", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(ModBlocks.DOLOMITE_COBBLESTONE).build()))
                .save(pWriter, "reclaimed_rocks:craftingtable_dolomite_cobblestone_slab");

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.DOLOMITE_FANCY_BRICK_SLAB,2)
                .pattern("AA")
                .define('A', ModBlocks.DOLOMITE_FANCY_BRICKS)
                .unlockedBy("has_Dolomite_fancy_bricks", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(ModBlocks.DOLOMITE_FANCY_BRICKS).build()))
                .save(pWriter, "reclaimed_rocks:craftingtable_dolomite_fancy_brick_slab");

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.DOLOMITE_BRICK_SLAB,2)
                .pattern("AA")
                .define('A', ModBlocks.DOLOMITE_BRICKS)
                .unlockedBy("has_Dolomite_bricks", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(ModBlocks.DOLOMITE_BRICKS).build()))
                .save(pWriter, "reclaimed_rocks:craftingtable_dolomite_bricks_slab");

        // GABBRO Stairs slab
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.GABBRO_SLAB,2)
                .pattern("AA")
                .define('A', ModBlocks.GABBRO)
                .unlockedBy("has_gabbro", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(ModBlocks.GABBRO).build()))
                .save(pWriter, "reclaimed_rocks:craftingtable_gabbro_slab");

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.GABBRO_LAYERED_SLAB,2)
                .pattern("AA")
                .define('A', ModBlocks.GABBRO_LAYERED_BLOCK)
                .unlockedBy("has_Gabbro_layered", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(ModBlocks.GABBRO_LAYERED_BLOCK).build()))
                .save(pWriter, "reclaimed_rocks:craftingtable_gabbro_layered_slab");

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.GABBRO_COBBLESTONE_SLAB,2)
                .pattern("AA")
                .define('A', ModBlocks.GABBRO_COBBLESTONE)
                .unlockedBy("has_gabbro", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(ModBlocks.GABBRO_COBBLESTONE).build()))
                .save(pWriter, "reclaimed_rocks:craftingtable_gabbro_cobblestone_slab");

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.GABBRO_FANCY_BRICK_SLAB,2)
                .pattern("AA")
                .define('A', ModBlocks.GABBRO_FANCY_BRICKS)
                .unlockedBy("has_gabbro_fancy_bricks", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(ModBlocks.GABBRO_FANCY_BRICKS).build()))
                .save(pWriter, "reclaimed_rocks:craftingtable_gabbro_fancy_brick_slab");

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.GABBRO_BRICK_SLAB,2)
                .pattern("AA")
                .define('A', ModBlocks.GABBRO_BRICKS)
                .unlockedBy("has_gabbro_bricks", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(ModBlocks.GABBRO_BRICKS).build()))
                .save(pWriter, "reclaimed_rocks:craftingtable_gabbro_bricks_slab");

        // WEATHERED_LIMESTONE Stairs slab
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.WEATHERED_LIMESTONE_SLAB,2)
                .pattern("AA")
                .define('A', ModBlocks.WEATHERED_LIMESTONE)
                .unlockedBy("has_weathered_limestone", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(ModBlocks.WEATHERED_LIMESTONE).build()))
                .save(pWriter, "reclaimed_rocks:craftingtable_weathered_limestone_slab");

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.WEATHERED_LIMESTONE_LAYERED_SLAB,2)
                .pattern("AA")
                .define('A', ModBlocks.WEATHERED_LIMESTONE_LAYERED_BLOCK)
                .unlockedBy("has_weathered_limestone_layered", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(ModBlocks.WEATHERED_LIMESTONE_LAYERED_BLOCK).build()))
                .save(pWriter, "reclaimed_rocks:craftingtable_weathered_limestone_layered_slab");

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.WEATHERED_LIMESTONE_COBBLESTONE_SLAB,2)
                .pattern("AA")
                .define('A', ModBlocks.WEATHERED_LIMESTONE_COBBLESTONE)
                .unlockedBy("has_weathered_limestone", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(ModBlocks.WEATHERED_LIMESTONE_COBBLESTONE).build()))
                .save(pWriter, "reclaimed_rocks:craftingtable_weathered_limestone_cobblestone_slab");

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.WEATHERED_LIMESTONE_FANCY_BRICK_SLAB,2)
                .pattern("AA")
                .define('A', ModBlocks.WEATHERED_LIMESTONE_FANCY_BRICKS)
                .unlockedBy("has_weathered_limestone_fancy_bricks", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(ModBlocks.WEATHERED_LIMESTONE_FANCY_BRICKS).build()))
                .save(pWriter, "reclaimed_rocks:craftingtable_weathered_limestone_fancy_brick_slab");

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.WEATHERED_LIMESTONE_BRICK_SLAB,2)
                .pattern("AA")
                .define('A', ModBlocks.WEATHERED_LIMESTONE_BRICKS)
                .unlockedBy("has_weathered_limestone_bricks", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(ModBlocks.WEATHERED_LIMESTONE_BRICKS).build()))
                .save(pWriter, "reclaimed_rocks:craftingtable_weathered_limestone_bricks_slab");

        // Dolomite Walls

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.DOLOMITE_WALL,6)
                .pattern("AAA")
                .pattern("AAA")
                .define('A', ModBlocks.DOLOMITE)
                .unlockedBy("has_Dolomite", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(ModBlocks.DOLOMITE).build()))
                .save(pWriter, "reclaimed_rocks:craftingtable_dolomite_wall");

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.DOLOMITE_COBBLESTONE_WALL,6)
                .pattern("AAA")
                .pattern("AAA")
                .define('A', ModBlocks.DOLOMITE_COBBLESTONE)
                .unlockedBy("has_Dolomite", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(ModBlocks.DOLOMITE_COBBLESTONE).build()))
                .save(pWriter, "reclaimed_rocks:craftingtable_dolomite_cobblestone_wall");

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.DOLOMITE_LAYERED_WALL,6)
                .pattern("AAA")
                .pattern("AAA")
                .define('A', ModBlocks.DOLOMITE_LAYERED_BLOCK)
                .unlockedBy("has_Dolomite", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(ModBlocks.DOLOMITE_LAYERED_WALL).build()))
                .save(pWriter, "reclaimed_rocks:craftingtable_dolomite_layered_wall");

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.DOLOMITE_FANCY_BRICK_WALL,6)
                .pattern("AAA")
                .pattern("AAA")
                .define('A', ModBlocks.DOLOMITE_FANCY_BRICKS)
                .unlockedBy("has_Dolomite", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(ModBlocks.DOLOMITE_FANCY_BRICKS).build()))
                .save(pWriter, "reclaimed_rocks:craftingtable_dolomite_fancy_brick_wall");

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.DOLOMITE_BRICK_WALL,6)
                .pattern("AAA")
                .pattern("AAA")
                .define('A', ModBlocks.DOLOMITE_BRICKS)
                .unlockedBy("has_Dolomite", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(ModBlocks.DOLOMITE_BRICKS).build()))
                .save(pWriter, "reclaimed_rocks:craftingtable_dolomite_brick_wall");

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.DOLOMITE_PAVED_BRICK_WALL,6)
                .pattern("AAA")
                .pattern("AAA")
                .define('A', ModBlocks.DOLOMITE_PAVED_BRICKS)
                .unlockedBy("has_Dolomite", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(ModBlocks.DOLOMITE_PAVED_BRICKS).build()))
                .save(pWriter, "reclaimed_rocks:craftingtable_dolomite_paved_brick_wall");

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.DOLOMITE_POLISHED_WALL,6)
                .pattern("AAA")
                .pattern("AAA")
                .define('A', ModBlocks.DOLOMITE_POLISHED_BLOCK)
                .unlockedBy("has_Dolomite", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(ModBlocks.DOLOMITE_POLISHED_BLOCK).build()))
                .save(pWriter, "reclaimed_rocks:craftingtable_dolomite_polished_wall");

        // Weathered Limestone Walls

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.WEATHERED_LIMESTONE_WALL,6)
                .pattern("AAA")
                .pattern("AAA")
                .define('A', ModBlocks.WEATHERED_LIMESTONE)
                .unlockedBy("has_Weathered_Limestone", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(ModBlocks.WEATHERED_LIMESTONE).build()))
                .save(pWriter, "reclaimed_rocks:craftingtable_weathered_limestone_wall");

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.WEATHERED_LIMESTONE_COBBLESTONE_WALL,6)
                .pattern("AAA")
                .pattern("AAA")
                .define('A', ModBlocks.WEATHERED_LIMESTONE_COBBLESTONE)
                .unlockedBy("has_Weathered_Limestone", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(ModBlocks.WEATHERED_LIMESTONE_COBBLESTONE).build()))
                .save(pWriter, "reclaimed_rocks:craftingtable_weathered_limestone_cobblestone_wall");

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.WEATHERED_LIMESTONE_LAYERED_WALL,6)
                .pattern("AAA")
                .pattern("AAA")
                .define('A', ModBlocks.WEATHERED_LIMESTONE_LAYERED_BLOCK)
                .unlockedBy("has_Weathered_Limestone", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(ModBlocks.WEATHERED_LIMESTONE_LAYERED_WALL).build()))
                .save(pWriter, "reclaimed_rocks:craftingtable_weathered_limestone_layered_wall");

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.WEATHERED_LIMESTONE_FANCY_BRICK_WALL,6)
                .pattern("AAA")
                .pattern("AAA")
                .define('A', ModBlocks.WEATHERED_LIMESTONE_FANCY_BRICKS)
                .unlockedBy("has_Weathered_Limestone", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(ModBlocks.WEATHERED_LIMESTONE_FANCY_BRICKS).build()))
                .save(pWriter, "reclaimed_rocks:craftingtable_weathered_limestone_fancy_brick_wall");

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.WEATHERED_LIMESTONE_BRICK_WALL,6)
                .pattern("AAA")
                .pattern("AAA")
                .define('A', ModBlocks.WEATHERED_LIMESTONE_BRICKS)
                .unlockedBy("has_Weathered_Limestone", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(ModBlocks.WEATHERED_LIMESTONE_BRICKS).build()))
                .save(pWriter, "reclaimed_rocks:craftingtable_weathered_limestone_brick_wall");

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.WEATHERED_LIMESTONE_PAVED_BRICK_WALL,6)
                .pattern("AAA")
                .pattern("AAA")
                .define('A', ModBlocks.WEATHERED_LIMESTONE_PAVED_BRICKS)
                .unlockedBy("has_Weathered_Limestone", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(ModBlocks.WEATHERED_LIMESTONE_PAVED_BRICKS).build()))
                .save(pWriter, "reclaimed_rocks:craftingtable_weathered_limestone_paved_brick_wall");

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.WEATHERED_LIMESTONE_POLISHED_WALL,6)
                .pattern("AAA")
                .pattern("AAA")
                .define('A', ModBlocks.WEATHERED_LIMESTONE_POLISHED_BLOCK)
                .unlockedBy("has_Weathered_Limestone", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(ModBlocks.WEATHERED_LIMESTONE_POLISHED_BLOCK).build()))
                .save(pWriter, "reclaimed_rocks:craftingtable_weathered_limestone_polished_wall");

        // Gabbro Walls

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.GABBRO_WALL,6)
                .pattern("AAA")
                .pattern("AAA")
                .define('A', ModBlocks.GABBRO)
                .unlockedBy("has_Gabbro", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(ModBlocks.GABBRO).build()))
                .save(pWriter, "reclaimed_rocks:craftingtable_gabbro_wall");

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.GABBRO_COBBLESTONE_WALL,6)
                .pattern("AAA")
                .pattern("AAA")
                .define('A', ModBlocks.GABBRO_COBBLESTONE)
                .unlockedBy("has_Gabbro", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(ModBlocks.GABBRO_COBBLESTONE).build()))
                .save(pWriter, "reclaimed_rocks:craftingtable_gabbro_cobblestone_wall");

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.GABBRO_LAYERED_WALL,6)
                .pattern("AAA")
                .pattern("AAA")
                .define('A', ModBlocks.GABBRO_LAYERED_BLOCK)
                .unlockedBy("has_Gabbro", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(ModBlocks.GABBRO_LAYERED_WALL).build()))
                .save(pWriter, "reclaimed_rocks:craftingtable_gabbro_layered_wall");

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.GABBRO_FANCY_BRICK_WALL,6)
                .pattern("AAA")
                .pattern("AAA")
                .define('A', ModBlocks.GABBRO_FANCY_BRICKS)
                .unlockedBy("has_Gabbro", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(ModBlocks.GABBRO_FANCY_BRICKS).build()))
                .save(pWriter, "reclaimed_rocks:craftingtable_gabbro_fancy_brick_wall");

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.GABBRO_BRICK_WALL,6)
                .pattern("AAA")
                .pattern("AAA")
                .define('A', ModBlocks.GABBRO_BRICKS)
                .unlockedBy("has_Gabbro", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(ModBlocks.GABBRO_BRICKS).build()))
                .save(pWriter, "reclaimed_rocks:craftingtable_gabbro_brick_wall");

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.GABBRO_PAVED_BRICK_WALL,6)
                .pattern("AAA")
                .pattern("AAA")
                .define('A', ModBlocks.GABBRO_PAVED_BRICKS)
                .unlockedBy("has_Gabbro", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(ModBlocks.GABBRO_PAVED_BRICKS).build()))
                .save(pWriter, "reclaimed_rocks:craftingtable_gabbro_paved_brick_wall");

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.GABBRO_POLISHED_WALL,6)
                .pattern("AAA")
                .pattern("AAA")
                .define('A', ModBlocks.GABBRO_POLISHED_BLOCK)
                .unlockedBy("has_Gabbro", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(ModBlocks.GABBRO_POLISHED_BLOCK).build()))
                .save(pWriter, "reclaimed_rocks:craftingtable_gabbro_polished_wall");


        // Smelting Recipes
        oreSmelting(pWriter, DOLOMITE_SMELTABLES, RecipeCategory.MISC, ModBlocks.DOLOMITE, 0.25f, 200, "dolomite");
        oreSmelting(pWriter, WEATHERED_LIMESTONE_SMELTABLES, RecipeCategory.MISC, ModBlocks.WEATHERED_LIMESTONE, 0.25f, 200, "weathered_limestone");
        oreSmelting(pWriter, GOBBRO_SMELTABLES, RecipeCategory.MISC, ModBlocks.GABBRO, 0.25f, 200, "gabbro");

        // Stonecutting Recipes
            // Dolomite
        SingleItemRecipeBuilder.stonecutting(Ingredient.of(ModBlocks.DOLOMITE), RecipeCategory.MISC, ModBlocks.DOLOMITE_LAYERED_BLOCK)
                .unlockedBy("has_dolomite", inventoryTrigger(ItemPredicate.Builder.item().
                        of(ModBlocks.DOLOMITE).build()))
                .save(pWriter);

        SingleItemRecipeBuilder.stonecutting(Ingredient.of(ModBlocks.DOLOMITE), RecipeCategory.MISC, ModBlocks.DOLOMITE_POLISHED_BLOCK)
                .unlockedBy("has_dolomite", inventoryTrigger(ItemPredicate.Builder.item().
                        of(ModBlocks.DOLOMITE).build()))
                .save(pWriter);

        SingleItemRecipeBuilder.stonecutting(Ingredient.of(ModBlocks.DOLOMITE), RecipeCategory.MISC, ModBlocks.DOLOMITE_BRICKS)
                .unlockedBy("has_dolomite", inventoryTrigger(ItemPredicate.Builder.item().
                        of(ModBlocks.DOLOMITE).build()))
                .save(pWriter);

        SingleItemRecipeBuilder.stonecutting(Ingredient.of(ModBlocks.DOLOMITE), RecipeCategory.MISC, ModBlocks.DOLOMITE_PAVED_BRICKS)
                .unlockedBy("has_dolomite", inventoryTrigger(ItemPredicate.Builder.item().
                        of(ModBlocks.DOLOMITE).build()))
                .save(pWriter);

        SingleItemRecipeBuilder.stonecutting(Ingredient.of(ModBlocks.DOLOMITE), RecipeCategory.MISC, ModBlocks.DOLOMITE_PILLAR)
                .unlockedBy("has_dolomite", inventoryTrigger(ItemPredicate.Builder.item().
                        of(ModBlocks.DOLOMITE).build()))
                .save(pWriter);

        SingleItemRecipeBuilder.stonecutting(Ingredient.of(ModBlocks.DOLOMITE), RecipeCategory.MISC, ModBlocks.DOLOMITE_FANCY_BRICKS)
                .unlockedBy("has_dolomite", inventoryTrigger(ItemPredicate.Builder.item().
                        of(ModBlocks.DOLOMITE).build()))
                .save(pWriter);

        SingleItemRecipeBuilder.stonecutting(Ingredient.of(ModBlocks.DOLOMITE), RecipeCategory.MISC, ModBlocks.DOLOMITE_CHISELED_BRICKS)
                .unlockedBy("has_dolomite", inventoryTrigger(ItemPredicate.Builder.item().
                        of(ModBlocks.DOLOMITE).build()))
                .save(pWriter);

        SingleItemRecipeBuilder.stonecutting(Ingredient.of(ModBlocks.DOLOMITE), RecipeCategory.MISC, ModBlocks.DOLOMITE_SLAB)
                .unlockedBy("has_dolomite", inventoryTrigger(ItemPredicate.Builder.item().
                        of(ModBlocks.DOLOMITE).build()))
                .save(pWriter);

        SingleItemRecipeBuilder.stonecutting(Ingredient.of(ModBlocks.DOLOMITE), RecipeCategory.MISC, ModBlocks.DOLOMITE_PAVED_BRICK_SLAB)
                .unlockedBy("has_dolomite", inventoryTrigger(ItemPredicate.Builder.item().
                        of(ModBlocks.DOLOMITE).build()))
                .save(pWriter);

        SingleItemRecipeBuilder.stonecutting(Ingredient.of(ModBlocks.DOLOMITE), RecipeCategory.MISC, ModBlocks.DOLOMITE_POLISHED_SLAB)
                .unlockedBy("has_dolomite", inventoryTrigger(ItemPredicate.Builder.item().
                        of(ModBlocks.DOLOMITE).build()))
                .save(pWriter);

        SingleItemRecipeBuilder.stonecutting(Ingredient.of(ModBlocks.DOLOMITE), RecipeCategory.MISC, ModBlocks.DOLOMITE_BRICK_SLAB)
                .unlockedBy("has_dolomite", inventoryTrigger(ItemPredicate.Builder.item().
                        of(ModBlocks.DOLOMITE).build()))
                .save(pWriter);

        SingleItemRecipeBuilder.stonecutting(Ingredient.of(ModBlocks.DOLOMITE), RecipeCategory.MISC, ModBlocks.DOLOMITE_FANCY_BRICK_SLAB)
                .unlockedBy("has_dolomite", inventoryTrigger(ItemPredicate.Builder.item().
                        of(ModBlocks.DOLOMITE).build()))
                .save(pWriter);

        SingleItemRecipeBuilder.stonecutting(Ingredient.of(ModBlocks.DOLOMITE), RecipeCategory.MISC, ModBlocks.DOLOMITE_LAYERED_SLAB)
                .unlockedBy("has_dolomite", inventoryTrigger(ItemPredicate.Builder.item().
                        of(ModBlocks.DOLOMITE).build()))
                .save(pWriter);

        SingleItemRecipeBuilder.stonecutting(Ingredient.of(ModBlocks.DOLOMITE_COBBLESTONE), RecipeCategory.MISC, ModBlocks.DOLOMITE_COBBLESTONE_SLAB)
                .unlockedBy("has_dolomite", inventoryTrigger(ItemPredicate.Builder.item().
                        of(ModBlocks.DOLOMITE).build()))
                .save(pWriter);

        SingleItemRecipeBuilder.stonecutting(Ingredient.of(ModBlocks.DOLOMITE), RecipeCategory.MISC, ModBlocks.DOLOMITE_STAIRS)
                .unlockedBy("has_dolomite", inventoryTrigger(ItemPredicate.Builder.item().
                        of(ModBlocks.DOLOMITE).build()))
                .save(pWriter);

        SingleItemRecipeBuilder.stonecutting(Ingredient.of(ModBlocks.DOLOMITE), RecipeCategory.MISC, ModBlocks.DOLOMITE_BRICK_STAIRS)
                .unlockedBy("has_dolomite", inventoryTrigger(ItemPredicate.Builder.item().
                        of(ModBlocks.DOLOMITE).build()))
                .save(pWriter);

        SingleItemRecipeBuilder.stonecutting(Ingredient.of(ModBlocks.DOLOMITE), RecipeCategory.MISC, ModBlocks.DOLOMITE_FANCY_BRICK_STAIRS)
                .unlockedBy("has_dolomite", inventoryTrigger(ItemPredicate.Builder.item().
                        of(ModBlocks.DOLOMITE).build()))
                .save(pWriter);

        SingleItemRecipeBuilder.stonecutting(Ingredient.of(ModBlocks.DOLOMITE), RecipeCategory.MISC, ModBlocks.DOLOMITE_PAVED_BRICK_STAIRS)
                .unlockedBy("has_dolomite", inventoryTrigger(ItemPredicate.Builder.item().
                        of(ModBlocks.DOLOMITE).build()))
                .save(pWriter);

        SingleItemRecipeBuilder.stonecutting(Ingredient.of(ModBlocks.DOLOMITE), RecipeCategory.MISC, ModBlocks.DOLOMITE_POLISHED_STAIRS)
                .unlockedBy("has_dolomite", inventoryTrigger(ItemPredicate.Builder.item().
                        of(ModBlocks.DOLOMITE).build()))
                .save(pWriter);

        SingleItemRecipeBuilder.stonecutting(Ingredient.of(ModBlocks.DOLOMITE_COBBLESTONE), RecipeCategory.MISC, ModBlocks.DOLOMITE_COBBLESTONE_STAIRS)
                .unlockedBy("has_dolomite", inventoryTrigger(ItemPredicate.Builder.item().
                        of(ModBlocks.DOLOMITE).build()))
                .save(pWriter);

        SingleItemRecipeBuilder.stonecutting(Ingredient.of(ModBlocks.DOLOMITE), RecipeCategory.MISC, ModBlocks.DOLOMITE_BRICK_WALL)
                .unlockedBy("has_dolomite", inventoryTrigger(ItemPredicate.Builder.item().
                        of(ModBlocks.DOLOMITE).build()))
                .save(pWriter);

        SingleItemRecipeBuilder.stonecutting(Ingredient.of(ModBlocks.DOLOMITE), RecipeCategory.MISC, ModBlocks.DOLOMITE_WALL)
                .unlockedBy("has_dolomite", inventoryTrigger(ItemPredicate.Builder.item().
                        of(ModBlocks.DOLOMITE).build()))
                .save(pWriter);

        SingleItemRecipeBuilder.stonecutting(Ingredient.of(ModBlocks.DOLOMITE), RecipeCategory.MISC, ModBlocks.DOLOMITE_POLISHED_WALL)
                .unlockedBy("has_dolomite", inventoryTrigger(ItemPredicate.Builder.item().
                        of(ModBlocks.DOLOMITE).build()))
                .save(pWriter);

        SingleItemRecipeBuilder.stonecutting(Ingredient.of(ModBlocks.DOLOMITE), RecipeCategory.MISC, ModBlocks.DOLOMITE_FANCY_BRICK_WALL)
                .unlockedBy("has_dolomite", inventoryTrigger(ItemPredicate.Builder.item().
                        of(ModBlocks.DOLOMITE).build()))
                .save(pWriter);

        SingleItemRecipeBuilder.stonecutting(Ingredient.of(ModBlocks.DOLOMITE), RecipeCategory.MISC, ModBlocks.DOLOMITE_PAVED_BRICK_WALL)
                .unlockedBy("has_dolomite", inventoryTrigger(ItemPredicate.Builder.item().
                        of(ModBlocks.DOLOMITE).build()))
                .save(pWriter);

        SingleItemRecipeBuilder.stonecutting(Ingredient.of(ModBlocks.DOLOMITE_COBBLESTONE), RecipeCategory.MISC, ModBlocks.DOLOMITE_COBBLESTONE_WALL)
                .unlockedBy("has_dolomite", inventoryTrigger(ItemPredicate.Builder.item().
                        of(ModBlocks.DOLOMITE).build()))
                .save(pWriter);

        SingleItemRecipeBuilder.stonecutting(Ingredient.of(ModBlocks.DOLOMITE), RecipeCategory.MISC, ModBlocks.DOLOMITE_LAYERED_WALL)
                .unlockedBy("has_dolomite", inventoryTrigger(ItemPredicate.Builder.item().
                        of(ModBlocks.DOLOMITE).build()))
                .save(pWriter);

        SingleItemRecipeBuilder.stonecutting(Ingredient.of(ModBlocks.DOLOMITE), RecipeCategory.MISC, ModBlocks.DOLOMITE_LAYERED_SLAB)
                .unlockedBy("has_dolomite", inventoryTrigger(ItemPredicate.Builder.item().
                        of(ModBlocks.DOLOMITE).build()))
                .save(pWriter, "reclaimed_rocks:stonecutter_dolomite_layered_slab");

        // LIMESTONE

        SingleItemRecipeBuilder.stonecutting(Ingredient.of(ModBlocks.WEATHERED_LIMESTONE), RecipeCategory.MISC, ModBlocks.WEATHERED_LIMESTONE_LAYERED_BLOCK)
                .unlockedBy("has_WEATHERED_LIMESTONE", inventoryTrigger(ItemPredicate.Builder.item().
                        of(ModBlocks.WEATHERED_LIMESTONE).build()))
                .save(pWriter);

        SingleItemRecipeBuilder.stonecutting(Ingredient.of(ModBlocks.WEATHERED_LIMESTONE), RecipeCategory.MISC, ModBlocks.WEATHERED_LIMESTONE_POLISHED_BLOCK)
                .unlockedBy("has_WEATHERED_LIMESTONE", inventoryTrigger(ItemPredicate.Builder.item().
                        of(ModBlocks.WEATHERED_LIMESTONE).build()))
                .save(pWriter);

        SingleItemRecipeBuilder.stonecutting(Ingredient.of(ModBlocks.WEATHERED_LIMESTONE), RecipeCategory.MISC, ModBlocks.WEATHERED_LIMESTONE_BRICKS)
                .unlockedBy("has_WEATHERED_LIMESTONE", inventoryTrigger(ItemPredicate.Builder.item().
                        of(ModBlocks.WEATHERED_LIMESTONE).build()))
                .save(pWriter);

        SingleItemRecipeBuilder.stonecutting(Ingredient.of(ModBlocks.WEATHERED_LIMESTONE), RecipeCategory.MISC, ModBlocks.WEATHERED_LIMESTONE_PAVED_BRICKS)
                .unlockedBy("has_WEATHERED_LIMESTONE", inventoryTrigger(ItemPredicate.Builder.item().
                        of(ModBlocks.WEATHERED_LIMESTONE).build()))
                .save(pWriter);

        SingleItemRecipeBuilder.stonecutting(Ingredient.of(ModBlocks.WEATHERED_LIMESTONE), RecipeCategory.MISC, ModBlocks.WEATHERED_LIMESTONE_PILLAR)
                .unlockedBy("has_WEATHERED_LIMESTONE", inventoryTrigger(ItemPredicate.Builder.item().
                        of(ModBlocks.WEATHERED_LIMESTONE).build()))
                .save(pWriter);

        SingleItemRecipeBuilder.stonecutting(Ingredient.of(ModBlocks.WEATHERED_LIMESTONE), RecipeCategory.MISC, ModBlocks.WEATHERED_LIMESTONE_FANCY_BRICKS)
                .unlockedBy("has_WEATHERED_LIMESTONE", inventoryTrigger(ItemPredicate.Builder.item().
                        of(ModBlocks.WEATHERED_LIMESTONE).build()))
                .save(pWriter);

        SingleItemRecipeBuilder.stonecutting(Ingredient.of(ModBlocks.WEATHERED_LIMESTONE), RecipeCategory.MISC, ModBlocks.WEATHERED_LIMESTONE_CHISELED_BRICKS)
                .unlockedBy("has_WEATHERED_LIMESTONE", inventoryTrigger(ItemPredicate.Builder.item().
                        of(ModBlocks.WEATHERED_LIMESTONE).build()))
                .save(pWriter);

        SingleItemRecipeBuilder.stonecutting(Ingredient.of(ModBlocks.WEATHERED_LIMESTONE), RecipeCategory.MISC, ModBlocks.WEATHERED_LIMESTONE_SLAB)
                .unlockedBy("has_WEATHERED_LIMESTONE", inventoryTrigger(ItemPredicate.Builder.item().
                        of(ModBlocks.WEATHERED_LIMESTONE).build()))
                .save(pWriter);

        SingleItemRecipeBuilder.stonecutting(Ingredient.of(ModBlocks.WEATHERED_LIMESTONE), RecipeCategory.MISC, ModBlocks.WEATHERED_LIMESTONE_PAVED_BRICK_SLAB)
                .unlockedBy("has_WEATHERED_LIMESTONE", inventoryTrigger(ItemPredicate.Builder.item().
                        of(ModBlocks.WEATHERED_LIMESTONE).build()))
                .save(pWriter);

        SingleItemRecipeBuilder.stonecutting(Ingredient.of(ModBlocks.WEATHERED_LIMESTONE), RecipeCategory.MISC, ModBlocks.WEATHERED_LIMESTONE_POLISHED_SLAB)
                .unlockedBy("has_WEATHERED_LIMESTONE", inventoryTrigger(ItemPredicate.Builder.item().
                        of(ModBlocks.WEATHERED_LIMESTONE).build()))
                .save(pWriter);

        SingleItemRecipeBuilder.stonecutting(Ingredient.of(ModBlocks.WEATHERED_LIMESTONE), RecipeCategory.MISC, ModBlocks.WEATHERED_LIMESTONE_BRICK_SLAB)
                .unlockedBy("has_WEATHERED_LIMESTONE", inventoryTrigger(ItemPredicate.Builder.item().
                        of(ModBlocks.WEATHERED_LIMESTONE).build()))
                .save(pWriter);

        SingleItemRecipeBuilder.stonecutting(Ingredient.of(ModBlocks.WEATHERED_LIMESTONE), RecipeCategory.MISC, ModBlocks.WEATHERED_LIMESTONE_FANCY_BRICK_SLAB)
                .unlockedBy("has_WEATHERED_LIMESTONE", inventoryTrigger(ItemPredicate.Builder.item().
                        of(ModBlocks.WEATHERED_LIMESTONE).build()))
                .save(pWriter);

        SingleItemRecipeBuilder.stonecutting(Ingredient.of(ModBlocks.WEATHERED_LIMESTONE), RecipeCategory.MISC, ModBlocks.WEATHERED_LIMESTONE_LAYERED_SLAB)
                .unlockedBy("has_WEATHERED_LIMESTONE", inventoryTrigger(ItemPredicate.Builder.item().
                        of(ModBlocks.WEATHERED_LIMESTONE).build()))
                .save(pWriter);

        SingleItemRecipeBuilder.stonecutting(Ingredient.of(ModBlocks.WEATHERED_LIMESTONE_COBBLESTONE), RecipeCategory.MISC, ModBlocks.WEATHERED_LIMESTONE_COBBLESTONE_SLAB)
                .unlockedBy("has_WEATHERED_LIMESTONE", inventoryTrigger(ItemPredicate.Builder.item().
                        of(ModBlocks.WEATHERED_LIMESTONE).build()))
                .save(pWriter);

        SingleItemRecipeBuilder.stonecutting(Ingredient.of(ModBlocks.WEATHERED_LIMESTONE), RecipeCategory.MISC, ModBlocks.WEATHERED_LIMESTONE_STAIRS)
                .unlockedBy("has_WEATHERED_LIMESTONE", inventoryTrigger(ItemPredicate.Builder.item().
                        of(ModBlocks.WEATHERED_LIMESTONE).build()))
                .save(pWriter);

        SingleItemRecipeBuilder.stonecutting(Ingredient.of(ModBlocks.WEATHERED_LIMESTONE), RecipeCategory.MISC, ModBlocks.WEATHERED_LIMESTONE_BRICK_STAIRS)
                .unlockedBy("has_WEATHERED_LIMESTONE", inventoryTrigger(ItemPredicate.Builder.item().
                        of(ModBlocks.WEATHERED_LIMESTONE).build()))
                .save(pWriter);

        SingleItemRecipeBuilder.stonecutting(Ingredient.of(ModBlocks.WEATHERED_LIMESTONE), RecipeCategory.MISC, ModBlocks.WEATHERED_LIMESTONE_FANCY_BRICK_STAIRS)
                .unlockedBy("has_WEATHERED_LIMESTONE", inventoryTrigger(ItemPredicate.Builder.item().
                        of(ModBlocks.WEATHERED_LIMESTONE).build()))
                .save(pWriter);

        SingleItemRecipeBuilder.stonecutting(Ingredient.of(ModBlocks.WEATHERED_LIMESTONE), RecipeCategory.MISC, ModBlocks.WEATHERED_LIMESTONE_PAVED_BRICK_STAIRS)
                .unlockedBy("has_WEATHERED_LIMESTONE", inventoryTrigger(ItemPredicate.Builder.item().
                        of(ModBlocks.WEATHERED_LIMESTONE).build()))
                .save(pWriter);

        SingleItemRecipeBuilder.stonecutting(Ingredient.of(ModBlocks.WEATHERED_LIMESTONE), RecipeCategory.MISC, ModBlocks.WEATHERED_LIMESTONE_POLISHED_STAIRS)
                .unlockedBy("has_WEATHERED_LIMESTONE", inventoryTrigger(ItemPredicate.Builder.item().
                        of(ModBlocks.WEATHERED_LIMESTONE).build()))
                .save(pWriter);

        SingleItemRecipeBuilder.stonecutting(Ingredient.of(ModBlocks.WEATHERED_LIMESTONE_COBBLESTONE), RecipeCategory.MISC, ModBlocks.WEATHERED_LIMESTONE_COBBLESTONE_STAIRS)
                .unlockedBy("has_WEATHERED_LIMESTONE", inventoryTrigger(ItemPredicate.Builder.item().
                        of(ModBlocks.WEATHERED_LIMESTONE).build()))
                .save(pWriter);

        SingleItemRecipeBuilder.stonecutting(Ingredient.of(ModBlocks.WEATHERED_LIMESTONE), RecipeCategory.MISC, ModBlocks.WEATHERED_LIMESTONE_BRICK_WALL)
                .unlockedBy("has_WEATHERED_LIMESTONE", inventoryTrigger(ItemPredicate.Builder.item().
                        of(ModBlocks.WEATHERED_LIMESTONE).build()))
                .save(pWriter);

        SingleItemRecipeBuilder.stonecutting(Ingredient.of(ModBlocks.WEATHERED_LIMESTONE), RecipeCategory.MISC, ModBlocks.WEATHERED_LIMESTONE_WALL)
                .unlockedBy("has_WEATHERED_LIMESTONE", inventoryTrigger(ItemPredicate.Builder.item().
                        of(ModBlocks.WEATHERED_LIMESTONE).build()))
                .save(pWriter);

        SingleItemRecipeBuilder.stonecutting(Ingredient.of(ModBlocks.WEATHERED_LIMESTONE), RecipeCategory.MISC, ModBlocks.WEATHERED_LIMESTONE_POLISHED_WALL)
                .unlockedBy("has_WEATHERED_LIMESTONE", inventoryTrigger(ItemPredicate.Builder.item().
                        of(ModBlocks.WEATHERED_LIMESTONE).build()))
                .save(pWriter);

        SingleItemRecipeBuilder.stonecutting(Ingredient.of(ModBlocks.WEATHERED_LIMESTONE), RecipeCategory.MISC, ModBlocks.WEATHERED_LIMESTONE_FANCY_BRICK_WALL)
                .unlockedBy("has_WEATHERED_LIMESTONE", inventoryTrigger(ItemPredicate.Builder.item().
                        of(ModBlocks.WEATHERED_LIMESTONE).build()))
                .save(pWriter);

        SingleItemRecipeBuilder.stonecutting(Ingredient.of(ModBlocks.WEATHERED_LIMESTONE), RecipeCategory.MISC, ModBlocks.WEATHERED_LIMESTONE_PAVED_BRICK_WALL)
                .unlockedBy("has_WEATHERED_LIMESTONE", inventoryTrigger(ItemPredicate.Builder.item().
                        of(ModBlocks.WEATHERED_LIMESTONE).build()))
                .save(pWriter);

        SingleItemRecipeBuilder.stonecutting(Ingredient.of(ModBlocks.WEATHERED_LIMESTONE_COBBLESTONE), RecipeCategory.MISC, ModBlocks.WEATHERED_LIMESTONE_COBBLESTONE_WALL)
                .unlockedBy("has_WEATHERED_LIMESTONE", inventoryTrigger(ItemPredicate.Builder.item().
                        of(ModBlocks.WEATHERED_LIMESTONE).build()))
                .save(pWriter);

        SingleItemRecipeBuilder.stonecutting(Ingredient.of(ModBlocks.WEATHERED_LIMESTONE), RecipeCategory.MISC, ModBlocks.WEATHERED_LIMESTONE_LAYERED_WALL)
                .unlockedBy("has_WEATHERED_LIMESTONE", inventoryTrigger(ItemPredicate.Builder.item().
                        of(ModBlocks.WEATHERED_LIMESTONE).build()))
                .save(pWriter);

        SingleItemRecipeBuilder.stonecutting(Ingredient.of(ModBlocks.WEATHERED_LIMESTONE), RecipeCategory.MISC, ModBlocks.WEATHERED_LIMESTONE_LAYERED_SLAB)
                .unlockedBy("has_WEATHERED_LIMESTONE", inventoryTrigger(ItemPredicate.Builder.item().
                        of(ModBlocks.WEATHERED_LIMESTONE).build()))
                .save(pWriter, "reclaimed_rocks:stonecutter_weathered_limestone_layered_slab");

        // GABBRO

        SingleItemRecipeBuilder.stonecutting(Ingredient.of(ModBlocks.GABBRO), RecipeCategory.MISC, ModBlocks.GABBRO_LAYERED_BLOCK)
                .unlockedBy("has_GABBRO", inventoryTrigger(ItemPredicate.Builder.item().
                        of(ModBlocks.GABBRO).build()))
                .save(pWriter);

        SingleItemRecipeBuilder.stonecutting(Ingredient.of(ModBlocks.GABBRO), RecipeCategory.MISC, ModBlocks.GABBRO_PAVED_BRICK_SLAB)
                .unlockedBy("has_GABBRO", inventoryTrigger(ItemPredicate.Builder.item().
                        of(ModBlocks.GABBRO).build()))
                .save(pWriter);

        SingleItemRecipeBuilder.stonecutting(Ingredient.of(ModBlocks.GABBRO), RecipeCategory.MISC, ModBlocks.GABBRO_POLISHED_BLOCK)
                .unlockedBy("has_GABBRO", inventoryTrigger(ItemPredicate.Builder.item().
                        of(ModBlocks.GABBRO).build()))
                .save(pWriter);

        SingleItemRecipeBuilder.stonecutting(Ingredient.of(ModBlocks.GABBRO), RecipeCategory.MISC, ModBlocks.GABBRO_BRICKS)
                .unlockedBy("has_GABBRO", inventoryTrigger(ItemPredicate.Builder.item().
                        of(ModBlocks.GABBRO).build()))
                .save(pWriter);

        SingleItemRecipeBuilder.stonecutting(Ingredient.of(ModBlocks.GABBRO), RecipeCategory.MISC, ModBlocks.GABBRO_PAVED_BRICKS)
                .unlockedBy("has_GABBRO", inventoryTrigger(ItemPredicate.Builder.item().
                        of(ModBlocks.GABBRO).build()))
                .save(pWriter);

        SingleItemRecipeBuilder.stonecutting(Ingredient.of(ModBlocks.GABBRO), RecipeCategory.MISC, ModBlocks.GABBRO_PILLAR)
                .unlockedBy("has_GABBRO", inventoryTrigger(ItemPredicate.Builder.item().
                        of(ModBlocks.GABBRO).build()))
                .save(pWriter);

        SingleItemRecipeBuilder.stonecutting(Ingredient.of(ModBlocks.GABBRO), RecipeCategory.MISC, ModBlocks.GABBRO_FANCY_BRICKS)
                .unlockedBy("has_GABBRO", inventoryTrigger(ItemPredicate.Builder.item().
                        of(ModBlocks.GABBRO).build()))
                .save(pWriter);

        SingleItemRecipeBuilder.stonecutting(Ingredient.of(ModBlocks.GABBRO), RecipeCategory.MISC, ModBlocks.GABBRO_CHISELED_BRICKS)
                .unlockedBy("has_GABBRO", inventoryTrigger(ItemPredicate.Builder.item().
                        of(ModBlocks.GABBRO).build()))
                .save(pWriter);

        SingleItemRecipeBuilder.stonecutting(Ingredient.of(ModBlocks.GABBRO), RecipeCategory.MISC, ModBlocks.GABBRO_SLAB)
                .unlockedBy("has_GABBRO", inventoryTrigger(ItemPredicate.Builder.item().
                        of(ModBlocks.GABBRO).build()))
                .save(pWriter);

        SingleItemRecipeBuilder.stonecutting(Ingredient.of(ModBlocks.GABBRO), RecipeCategory.MISC, ModBlocks.GABBRO_POLISHED_SLAB)
                .unlockedBy("has_GABBRO", inventoryTrigger(ItemPredicate.Builder.item().
                        of(ModBlocks.GABBRO).build()))
                .save(pWriter);

        SingleItemRecipeBuilder.stonecutting(Ingredient.of(ModBlocks.GABBRO), RecipeCategory.MISC, ModBlocks.GABBRO_BRICK_SLAB)
                .unlockedBy("has_GABBRO", inventoryTrigger(ItemPredicate.Builder.item().
                        of(ModBlocks.GABBRO).build()))
                .save(pWriter);

        SingleItemRecipeBuilder.stonecutting(Ingredient.of(ModBlocks.GABBRO), RecipeCategory.MISC, ModBlocks.GABBRO_FANCY_BRICK_SLAB)
                .unlockedBy("has_GABBRO", inventoryTrigger(ItemPredicate.Builder.item().
                        of(ModBlocks.GABBRO).build()))
                .save(pWriter);

        SingleItemRecipeBuilder.stonecutting(Ingredient.of(ModBlocks.GABBRO), RecipeCategory.MISC, ModBlocks.GABBRO_LAYERED_SLAB)
                .unlockedBy("has_GABBRO", inventoryTrigger(ItemPredicate.Builder.item().
                        of(ModBlocks.GABBRO).build()))
                .save(pWriter);

        SingleItemRecipeBuilder.stonecutting(Ingredient.of(ModBlocks.GABBRO_COBBLESTONE), RecipeCategory.MISC, ModBlocks.GABBRO_COBBLESTONE_SLAB)
                .unlockedBy("has_GABBRO", inventoryTrigger(ItemPredicate.Builder.item().
                        of(ModBlocks.GABBRO).build()))
                .save(pWriter);

        SingleItemRecipeBuilder.stonecutting(Ingredient.of(ModBlocks.GABBRO), RecipeCategory.MISC, ModBlocks.GABBRO_STAIRS)
                .unlockedBy("has_GABBRO", inventoryTrigger(ItemPredicate.Builder.item().
                        of(ModBlocks.GABBRO).build()))
                .save(pWriter);

        SingleItemRecipeBuilder.stonecutting(Ingredient.of(ModBlocks.GABBRO), RecipeCategory.MISC, ModBlocks.GABBRO_BRICK_STAIRS)
                .unlockedBy("has_GABBRO", inventoryTrigger(ItemPredicate.Builder.item().
                        of(ModBlocks.GABBRO).build()))
                .save(pWriter);

        SingleItemRecipeBuilder.stonecutting(Ingredient.of(ModBlocks.GABBRO), RecipeCategory.MISC, ModBlocks.GABBRO_FANCY_BRICK_STAIRS)
                .unlockedBy("has_GABBRO", inventoryTrigger(ItemPredicate.Builder.item().
                        of(ModBlocks.GABBRO).build()))
                .save(pWriter);

        SingleItemRecipeBuilder.stonecutting(Ingredient.of(ModBlocks.GABBRO), RecipeCategory.MISC, ModBlocks.GABBRO_PAVED_BRICK_STAIRS)
                .unlockedBy("has_GABBRO", inventoryTrigger(ItemPredicate.Builder.item().
                        of(ModBlocks.GABBRO).build()))
                .save(pWriter);

        SingleItemRecipeBuilder.stonecutting(Ingredient.of(ModBlocks.GABBRO), RecipeCategory.MISC, ModBlocks.GABBRO_POLISHED_STAIRS)
                .unlockedBy("has_GABBRO", inventoryTrigger(ItemPredicate.Builder.item().
                        of(ModBlocks.GABBRO).build()))
                .save(pWriter);

        SingleItemRecipeBuilder.stonecutting(Ingredient.of(ModBlocks.GABBRO_COBBLESTONE), RecipeCategory.MISC, ModBlocks.GABBRO_COBBLESTONE_STAIRS)
                .unlockedBy("has_GABBRO", inventoryTrigger(ItemPredicate.Builder.item().
                        of(ModBlocks.GABBRO).build()))
                .save(pWriter);

        SingleItemRecipeBuilder.stonecutting(Ingredient.of(ModBlocks.GABBRO), RecipeCategory.MISC, ModBlocks.GABBRO_BRICK_WALL)
                .unlockedBy("has_GABBRO", inventoryTrigger(ItemPredicate.Builder.item().
                        of(ModBlocks.GABBRO).build()))
                .save(pWriter);

        SingleItemRecipeBuilder.stonecutting(Ingredient.of(ModBlocks.GABBRO), RecipeCategory.MISC, ModBlocks.GABBRO_WALL)
                .unlockedBy("has_GABBRO", inventoryTrigger(ItemPredicate.Builder.item().
                        of(ModBlocks.GABBRO).build()))
                .save(pWriter);

        SingleItemRecipeBuilder.stonecutting(Ingredient.of(ModBlocks.GABBRO), RecipeCategory.MISC, ModBlocks.GABBRO_POLISHED_WALL)
                .unlockedBy("has_GABBRO", inventoryTrigger(ItemPredicate.Builder.item().
                        of(ModBlocks.GABBRO).build()))
                .save(pWriter);

        SingleItemRecipeBuilder.stonecutting(Ingredient.of(ModBlocks.GABBRO), RecipeCategory.MISC, ModBlocks.GABBRO_FANCY_BRICK_WALL)
                .unlockedBy("has_GABBRO", inventoryTrigger(ItemPredicate.Builder.item().
                        of(ModBlocks.GABBRO).build()))
                .save(pWriter);

        SingleItemRecipeBuilder.stonecutting(Ingredient.of(ModBlocks.GABBRO), RecipeCategory.MISC, ModBlocks.GABBRO_PAVED_BRICK_WALL)
                .unlockedBy("has_GABBRO", inventoryTrigger(ItemPredicate.Builder.item().
                        of(ModBlocks.GABBRO).build()))
                .save(pWriter);

        SingleItemRecipeBuilder.stonecutting(Ingredient.of(ModBlocks.GABBRO_COBBLESTONE), RecipeCategory.MISC, ModBlocks.GABBRO_COBBLESTONE_WALL)
                .unlockedBy("has_GABBRO", inventoryTrigger(ItemPredicate.Builder.item().
                        of(ModBlocks.GABBRO).build()))
                .save(pWriter);

        SingleItemRecipeBuilder.stonecutting(Ingredient.of(ModBlocks.GABBRO), RecipeCategory.MISC, ModBlocks.GABBRO_LAYERED_WALL)
                .unlockedBy("has_GABBRO", inventoryTrigger(ItemPredicate.Builder.item().
                        of(ModBlocks.GABBRO).build()))
                .save(pWriter);

        SingleItemRecipeBuilder.stonecutting(Ingredient.of(ModBlocks.GABBRO), RecipeCategory.MISC, ModBlocks.GABBRO_LAYERED_SLAB)
                .unlockedBy("has_GABBRO", inventoryTrigger(ItemPredicate.Builder.item().
                        of(ModBlocks.GABBRO).build()))
                .save(pWriter, "reclaimed_rocks:stonecutter_gabbro_layered_slab");
    }






    public static void oreSmelting(RecipeOutput pFinishedRecipeConsumer, List<ItemLike> pIngredients, RecipeCategory pCategory, ItemLike pResult,
                                      float pExperience, int pCookingTIme, String pGroup) {
        oreCooking(pFinishedRecipeConsumer, RecipeSerializer.SMELTING_RECIPE, SmeltingRecipe::new, pIngredients, pCategory, pResult,
                pExperience, pCookingTIme, pGroup, "_from_smelting");
    }

    public static void oreBlasting(RecipeOutput pFinishedRecipeConsumer, List<ItemLike> pIngredients, RecipeCategory pCategory, ItemLike pResult,
                                      float pExperience, int pCookingTime, String pGroup) {
        oreCooking(pFinishedRecipeConsumer, RecipeSerializer.BLASTING_RECIPE, BlastingRecipe::new, pIngredients, pCategory, pResult,
                pExperience, pCookingTime, pGroup, "_from_blasting");
    }

    public static <T extends AbstractCookingRecipe> void oreCooking(RecipeOutput pFinishedRecipeConsumer, RecipeSerializer<T> pCookingSerializer, AbstractCookingRecipe.Factory<T> pFactory,
                                     List<ItemLike> pIngredients, RecipeCategory pCategory, ItemLike pResult, float pExperience, int pCookingTime, String pGroup, String pRecipeName) {
        for(ItemLike itemlike : pIngredients) {
            SimpleCookingRecipeBuilder.generic(Ingredient.of(itemlike), pCategory, pResult, pExperience, pCookingTime,
                            pCookingSerializer, pFactory).group(pGroup).unlockedBy(getHasName(itemlike), has(itemlike))
                    .save(pFinishedRecipeConsumer, ReclaimedRocksMod.MOD_ID + ":" + getItemName(pResult) + pRecipeName + "_" + getItemName(itemlike));
        }
    }

}
