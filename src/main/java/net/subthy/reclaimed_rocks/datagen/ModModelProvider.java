package net.subthy.reclaimed_rocks.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricModelProvider;
import net.minecraft.data.models.BlockModelGenerators;
import net.minecraft.data.models.ItemModelGenerators;
import net.minecraft.data.models.model.ModelLocationUtils;
import net.minecraft.data.models.model.ModelTemplates;
import net.minecraft.data.models.model.TextureMapping;
import net.minecraft.data.models.model.TextureSlot;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.subthy.reclaimed_rocks.block.ModBlocks;

/**
 * Block states, block models and item models. Block items without an explicit item model
 * automatically get one that points at the block model.
 */
public class ModModelProvider extends FabricModelProvider {
    private BlockModelGenerators generators;

    public ModModelProvider(FabricDataOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockModelGenerators generators) {
        this.generators = generators;

        // DOLOMITE
        cube(ModBlocks.DOLOMITE);
        cube(ModBlocks.DOLOMITE_BRICKS);
        cube(ModBlocks.DOLOMITE_COBBLESTONE);
        cube(ModBlocks.DOLOMITE_POLISHED_BLOCK);
        cube(ModBlocks.DOLOMITE_FANCY_BRICKS);
        cube(ModBlocks.DOLOMITE_LAYERED_BLOCK);
        // WEATHERED_LIMESTONE
        cube(ModBlocks.WEATHERED_LIMESTONE);
        cube(ModBlocks.WEATHERED_LIMESTONE_BRICKS);
        cube(ModBlocks.WEATHERED_LIMESTONE_COBBLESTONE);
        cube(ModBlocks.WEATHERED_LIMESTONE_POLISHED_BLOCK);
        cube(ModBlocks.WEATHERED_LIMESTONE_FANCY_BRICKS);
        cube(ModBlocks.WEATHERED_LIMESTONE_LAYERED_BLOCK);
        // GABBRO
        cube(ModBlocks.GABBRO);
        cube(ModBlocks.GABBRO_BRICKS);
        cube(ModBlocks.GABBRO_COBBLESTONE);
        cube(ModBlocks.GABBRO_POLISHED_BLOCK);
        cube(ModBlocks.GABBRO_FANCY_BRICKS);
        cube(ModBlocks.GABBRO_LAYERED_BLOCK);

        // Block with side texture, top and bottom (<name>.png on the sides, <name>_top.png on top and bottom)
        sideTopBottom(ModBlocks.DOLOMITE_PAVED_BRICKS);
        sideTopBottom(ModBlocks.DOLOMITE_PILLAR);
        sideTopBottom(ModBlocks.DOLOMITE_CHISELED_BRICKS);
        sideTopBottom(ModBlocks.WEATHERED_LIMESTONE_PAVED_BRICKS);
        sideTopBottom(ModBlocks.WEATHERED_LIMESTONE_PILLAR);
        sideTopBottom(ModBlocks.WEATHERED_LIMESTONE_CHISELED_BRICKS);
        sideTopBottom(ModBlocks.GABBRO_PAVED_BRICKS);
        sideTopBottom(ModBlocks.GABBRO_PILLAR);
        sideTopBottom(ModBlocks.GABBRO_CHISELED_BRICKS);

        // Slabs: slab(slab, block whose texture and model it uses)
        slab(ModBlocks.DOLOMITE_SLAB, ModBlocks.DOLOMITE);
        slab(ModBlocks.DOLOMITE_PAVED_BRICK_SLAB, ModBlocks.DOLOMITE_PAVED_BRICKS);
        slab(ModBlocks.DOLOMITE_POLISHED_SLAB, ModBlocks.DOLOMITE_POLISHED_BLOCK);
        slab(ModBlocks.DOLOMITE_COBBLESTONE_SLAB, ModBlocks.DOLOMITE_COBBLESTONE);
        slab(ModBlocks.DOLOMITE_BRICK_SLAB, ModBlocks.DOLOMITE_BRICKS);
        slab(ModBlocks.DOLOMITE_FANCY_BRICK_SLAB, ModBlocks.DOLOMITE_FANCY_BRICKS);
        slab(ModBlocks.DOLOMITE_LAYERED_SLAB, ModBlocks.DOLOMITE_LAYERED_BLOCK);

        slab(ModBlocks.WEATHERED_LIMESTONE_SLAB, ModBlocks.WEATHERED_LIMESTONE);
        slab(ModBlocks.WEATHERED_LIMESTONE_PAVED_BRICK_SLAB, ModBlocks.WEATHERED_LIMESTONE_PAVED_BRICKS);
        slab(ModBlocks.WEATHERED_LIMESTONE_POLISHED_SLAB, ModBlocks.WEATHERED_LIMESTONE_POLISHED_BLOCK);
        slab(ModBlocks.WEATHERED_LIMESTONE_COBBLESTONE_SLAB, ModBlocks.WEATHERED_LIMESTONE_COBBLESTONE);
        slab(ModBlocks.WEATHERED_LIMESTONE_BRICK_SLAB, ModBlocks.WEATHERED_LIMESTONE_BRICKS);
        slab(ModBlocks.WEATHERED_LIMESTONE_FANCY_BRICK_SLAB, ModBlocks.WEATHERED_LIMESTONE_FANCY_BRICKS);
        slab(ModBlocks.WEATHERED_LIMESTONE_LAYERED_SLAB, ModBlocks.WEATHERED_LIMESTONE_LAYERED_BLOCK);

        slab(ModBlocks.GABBRO_SLAB, ModBlocks.GABBRO);
        slab(ModBlocks.GABBRO_PAVED_BRICK_SLAB, ModBlocks.GABBRO_PAVED_BRICKS);
        slab(ModBlocks.GABBRO_POLISHED_SLAB, ModBlocks.GABBRO_POLISHED_BLOCK);
        slab(ModBlocks.GABBRO_COBBLESTONE_SLAB, ModBlocks.GABBRO_COBBLESTONE);
        slab(ModBlocks.GABBRO_BRICK_SLAB, ModBlocks.GABBRO_BRICKS);
        slab(ModBlocks.GABBRO_FANCY_BRICK_SLAB, ModBlocks.GABBRO_FANCY_BRICKS);
        slab(ModBlocks.GABBRO_LAYERED_SLAB, ModBlocks.GABBRO_LAYERED_BLOCK);

        // Stairs: stairs(stairs, block whose texture it uses)
        stairs(ModBlocks.DOLOMITE_STAIRS, ModBlocks.DOLOMITE);
        stairs(ModBlocks.DOLOMITE_LAYERED_STAIRS, ModBlocks.DOLOMITE_LAYERED_BLOCK);
        stairs(ModBlocks.DOLOMITE_POLISHED_STAIRS, ModBlocks.DOLOMITE_POLISHED_BLOCK);
        stairs(ModBlocks.DOLOMITE_COBBLESTONE_STAIRS, ModBlocks.DOLOMITE_COBBLESTONE);
        stairs(ModBlocks.DOLOMITE_BRICK_STAIRS, ModBlocks.DOLOMITE_BRICKS);
        stairs(ModBlocks.DOLOMITE_FANCY_BRICK_STAIRS, ModBlocks.DOLOMITE_FANCY_BRICKS);
        stairs(ModBlocks.DOLOMITE_PAVED_BRICK_STAIRS, ModBlocks.DOLOMITE_PAVED_BRICKS);

        stairs(ModBlocks.WEATHERED_LIMESTONE_STAIRS, ModBlocks.WEATHERED_LIMESTONE);
        stairs(ModBlocks.WEATHERED_LIMESTONE_LAYERED_STAIRS, ModBlocks.WEATHERED_LIMESTONE_LAYERED_BLOCK);
        stairs(ModBlocks.WEATHERED_LIMESTONE_POLISHED_STAIRS, ModBlocks.WEATHERED_LIMESTONE);
        stairs(ModBlocks.WEATHERED_LIMESTONE_COBBLESTONE_STAIRS, ModBlocks.WEATHERED_LIMESTONE_COBBLESTONE);
        stairs(ModBlocks.WEATHERED_LIMESTONE_BRICK_STAIRS, ModBlocks.WEATHERED_LIMESTONE_BRICKS);
        stairs(ModBlocks.WEATHERED_LIMESTONE_FANCY_BRICK_STAIRS, ModBlocks.WEATHERED_LIMESTONE_FANCY_BRICKS);
        stairs(ModBlocks.WEATHERED_LIMESTONE_PAVED_BRICK_STAIRS, ModBlocks.WEATHERED_LIMESTONE_PAVED_BRICKS);

        stairs(ModBlocks.GABBRO_STAIRS, ModBlocks.GABBRO);
        stairs(ModBlocks.GABBRO_LAYERED_STAIRS, ModBlocks.GABBRO_LAYERED_BLOCK);
        stairs(ModBlocks.GABBRO_POLISHED_STAIRS, ModBlocks.GABBRO_POLISHED_BLOCK);
        stairs(ModBlocks.GABBRO_COBBLESTONE_STAIRS, ModBlocks.GABBRO_COBBLESTONE);
        stairs(ModBlocks.GABBRO_BRICK_STAIRS, ModBlocks.GABBRO_BRICKS);
        stairs(ModBlocks.GABBRO_FANCY_BRICK_STAIRS, ModBlocks.GABBRO_FANCY_BRICKS);
        stairs(ModBlocks.GABBRO_PAVED_BRICK_STAIRS, ModBlocks.GABBRO_PAVED_BRICKS);

        // Walls: wall(wall, block whose texture it uses)
        wall(ModBlocks.DOLOMITE_BRICK_WALL, ModBlocks.DOLOMITE_BRICKS);
        wall(ModBlocks.DOLOMITE_WALL, ModBlocks.DOLOMITE);
        wall(ModBlocks.DOLOMITE_PAVED_BRICK_WALL, ModBlocks.DOLOMITE_PAVED_BRICKS);
        wall(ModBlocks.DOLOMITE_POLISHED_WALL, ModBlocks.DOLOMITE_POLISHED_BLOCK);
        wall(ModBlocks.DOLOMITE_FANCY_BRICK_WALL, ModBlocks.DOLOMITE_FANCY_BRICKS);
        wall(ModBlocks.DOLOMITE_COBBLESTONE_WALL, ModBlocks.DOLOMITE_COBBLESTONE);
        wall(ModBlocks.DOLOMITE_LAYERED_WALL, ModBlocks.DOLOMITE_LAYERED_BLOCK);

        wall(ModBlocks.WEATHERED_LIMESTONE_BRICK_WALL, ModBlocks.WEATHERED_LIMESTONE_BRICKS);
        wall(ModBlocks.WEATHERED_LIMESTONE_WALL, ModBlocks.WEATHERED_LIMESTONE);
        wall(ModBlocks.WEATHERED_LIMESTONE_PAVED_BRICK_WALL, ModBlocks.WEATHERED_LIMESTONE_PAVED_BRICKS);
        wall(ModBlocks.WEATHERED_LIMESTONE_POLISHED_WALL, ModBlocks.WEATHERED_LIMESTONE_POLISHED_BLOCK);
        wall(ModBlocks.WEATHERED_LIMESTONE_FANCY_BRICK_WALL, ModBlocks.WEATHERED_LIMESTONE_FANCY_BRICKS);
        wall(ModBlocks.WEATHERED_LIMESTONE_COBBLESTONE_WALL, ModBlocks.WEATHERED_LIMESTONE_COBBLESTONE);
        wall(ModBlocks.WEATHERED_LIMESTONE_LAYERED_WALL, ModBlocks.WEATHERED_LIMESTONE_LAYERED_BLOCK);

        wall(ModBlocks.GABBRO_BRICK_WALL, ModBlocks.GABBRO_BRICKS);
        wall(ModBlocks.GABBRO_WALL, ModBlocks.GABBRO);
        wall(ModBlocks.GABBRO_PAVED_BRICK_WALL, ModBlocks.GABBRO_PAVED_BRICKS);
        wall(ModBlocks.GABBRO_POLISHED_WALL, ModBlocks.GABBRO_POLISHED_BLOCK);
        wall(ModBlocks.GABBRO_FANCY_BRICK_WALL, ModBlocks.GABBRO_FANCY_BRICKS);
        wall(ModBlocks.GABBRO_COBBLESTONE_WALL, ModBlocks.GABBRO_COBBLESTONE);
        wall(ModBlocks.GABBRO_LAYERED_WALL, ModBlocks.GABBRO_LAYERED_BLOCK);
    }

    @Override
    public void generateItemModels(ItemModelGenerators generators) {
        // Every item here is a block item; their models are made in generateBlockStateModels.
    }

    private void cube(Block block) {
        generators.createTrivialCube(block);
    }

    private void sideTopBottom(Block block) {
        ResourceLocation side = TextureMapping.getBlockTexture(block);
        ResourceLocation top = TextureMapping.getBlockTexture(block, "_top");
        TextureMapping textures = new TextureMapping()
                .put(TextureSlot.SIDE, side)
                .put(TextureSlot.FRONT, side)
                .put(TextureSlot.TOP, top)
                .put(TextureSlot.BOTTOM, top);
        ResourceLocation model = ModelTemplates.CUBE_ORIENTABLE_TOP_BOTTOM.create(block, textures, generators.modelOutput);
        generators.blockStateOutput.accept(BlockModelGenerators.createSimpleBlock(block, model));
    }

    private void slab(Block slab, Block base) {
        TextureMapping textures = TextureMapping.cube(TextureMapping.getBlockTexture(base));
        ResourceLocation bottom = ModelTemplates.SLAB_BOTTOM.create(slab, textures, generators.modelOutput);
        ResourceLocation top = ModelTemplates.SLAB_TOP.create(slab, textures, generators.modelOutput);
        // A double slab looks like the full block it is made from.
        generators.blockStateOutput.accept(BlockModelGenerators.createSlab(slab, bottom, top, ModelLocationUtils.getModelLocation(base)));
    }

    private void stairs(Block stairs, Block base) {
        TextureMapping textures = TextureMapping.cube(TextureMapping.getBlockTexture(base));
        ResourceLocation inner = ModelTemplates.STAIRS_INNER.create(stairs, textures, generators.modelOutput);
        ResourceLocation straight = ModelTemplates.STAIRS_STRAIGHT.create(stairs, textures, generators.modelOutput);
        ResourceLocation outer = ModelTemplates.STAIRS_OUTER.create(stairs, textures, generators.modelOutput);
        generators.blockStateOutput.accept(BlockModelGenerators.createStairs(stairs, inner, straight, outer));
    }

    private void wall(Block wall, Block base) {
        TextureMapping textures = TextureMapping.cube(TextureMapping.getBlockTexture(base));
        ResourceLocation post = ModelTemplates.WALL_POST.create(wall, textures, generators.modelOutput);
        ResourceLocation lowSide = ModelTemplates.WALL_LOW_SIDE.create(wall, textures, generators.modelOutput);
        ResourceLocation tallSide = ModelTemplates.WALL_TALL_SIDE.create(wall, textures, generators.modelOutput);
        generators.blockStateOutput.accept(BlockModelGenerators.createWall(wall, post, lowSide, tallSide));
        ResourceLocation inventory = ModelTemplates.WALL_INVENTORY.create(wall, textures, generators.modelOutput);
        generators.delegateItemModel(wall, inventory);
    }
}
