package net.subthy.reclaimed_rocks.item;

import net.subthy.reclaimed_rocks.ReclaimedRocksMod;
import net.subthy.reclaimed_rocks.block.ModBlocks;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;

public class ModCreativeModeTabs {
    public static final CreativeModeTab RECLAIMED_ROCKS_TAB = Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB,
            ResourceLocation.fromNamespaceAndPath(ReclaimedRocksMod.MOD_ID, "reclaimed_rocks_tab"),
            FabricItemGroup.builder().icon(() -> new ItemStack(ModBlocks.DOLOMITE))
                    .title(Component.translatable("creativetab.reclaimed_rocks_tab"))
                    .displayItems((displayParameters, output) -> {
                        output.accept(ModBlocks.DOLOMITE);
                        output.accept(ModBlocks.DOLOMITE_PILLAR);
                        output.accept(ModBlocks.DOLOMITE_CHISELED_BRICKS);
                        output.accept(ModBlocks.DOLOMITE_LAYERED_BLOCK);
                        output.accept(ModBlocks.DOLOMITE_BRICKS);
                        output.accept(ModBlocks.DOLOMITE_COBBLESTONE);
                        output.accept(ModBlocks.DOLOMITE_PAVED_BRICKS);
                        output.accept(ModBlocks.DOLOMITE_PAVED_BRICK_SLAB);
                        output.accept(ModBlocks.DOLOMITE_POLISHED_BLOCK);
                        output.accept(ModBlocks.DOLOMITE_FANCY_BRICKS);
                        output.accept(ModBlocks.DOLOMITE_BRICK_SLAB);
                        output.accept(ModBlocks.DOLOMITE_POLISHED_SLAB);
                        output.accept(ModBlocks.DOLOMITE_SLAB);
                        output.accept(ModBlocks.DOLOMITE_FANCY_BRICK_SLAB);
                        output.accept(ModBlocks.DOLOMITE_COBBLESTONE_SLAB);
                        output.accept(ModBlocks.DOLOMITE_LAYERED_SLAB);
                        output.accept(ModBlocks.DOLOMITE_COBBLESTONE_STAIRS);
                        output.accept(ModBlocks.DOLOMITE_LAYERED_STAIRS);
                        output.accept(ModBlocks.DOLOMITE_FANCY_BRICK_STAIRS);
                        output.accept(ModBlocks.DOLOMITE_BRICK_STAIRS);
                        output.accept(ModBlocks.DOLOMITE_STAIRS);
                        output.accept(ModBlocks.DOLOMITE_PAVED_BRICK_STAIRS);
                        output.accept(ModBlocks.DOLOMITE_POLISHED_STAIRS);
                        output.accept(ModBlocks.DOLOMITE_BRICK_WALL);
                        output.accept(ModBlocks.DOLOMITE_POLISHED_WALL);
                        output.accept(ModBlocks.DOLOMITE_PAVED_BRICK_WALL);
                        output.accept(ModBlocks.DOLOMITE_COBBLESTONE_WALL);
                        output.accept(ModBlocks.DOLOMITE_FANCY_BRICK_WALL);
                        output.accept(ModBlocks.DOLOMITE_WALL);
                        output.accept(ModBlocks.DOLOMITE_LAYERED_WALL);

                        output.accept(ModBlocks.WEATHERED_LIMESTONE);
                        output.accept(ModBlocks.WEATHERED_LIMESTONE_PILLAR);
                        output.accept(ModBlocks.WEATHERED_LIMESTONE_CHISELED_BRICKS);
                        output.accept(ModBlocks.WEATHERED_LIMESTONE_LAYERED_BLOCK);
                        output.accept(ModBlocks.WEATHERED_LIMESTONE_BRICKS);
                        output.accept(ModBlocks.WEATHERED_LIMESTONE_COBBLESTONE);
                        output.accept(ModBlocks.WEATHERED_LIMESTONE_PAVED_BRICKS);
                        output.accept(ModBlocks.WEATHERED_LIMESTONE_PAVED_BRICK_SLAB);
                        output.accept(ModBlocks.WEATHERED_LIMESTONE_POLISHED_BLOCK);
                        output.accept(ModBlocks.WEATHERED_LIMESTONE_FANCY_BRICKS);
                        output.accept(ModBlocks.WEATHERED_LIMESTONE_BRICK_SLAB);
                        output.accept(ModBlocks.WEATHERED_LIMESTONE_POLISHED_SLAB);
                        output.accept(ModBlocks.WEATHERED_LIMESTONE_SLAB);
                        output.accept(ModBlocks.WEATHERED_LIMESTONE_FANCY_BRICK_SLAB);
                        output.accept(ModBlocks.WEATHERED_LIMESTONE_COBBLESTONE_SLAB);
                        output.accept(ModBlocks.WEATHERED_LIMESTONE_LAYERED_SLAB);
                        output.accept(ModBlocks.WEATHERED_LIMESTONE_COBBLESTONE_STAIRS);
                        output.accept(ModBlocks.WEATHERED_LIMESTONE_LAYERED_STAIRS);
                        output.accept(ModBlocks.WEATHERED_LIMESTONE_FANCY_BRICK_STAIRS);
                        output.accept(ModBlocks.WEATHERED_LIMESTONE_BRICK_STAIRS);
                        output.accept(ModBlocks.WEATHERED_LIMESTONE_STAIRS);
                        output.accept(ModBlocks.WEATHERED_LIMESTONE_PAVED_BRICK_STAIRS);
                        output.accept(ModBlocks.WEATHERED_LIMESTONE_POLISHED_STAIRS);
                        output.accept(ModBlocks.WEATHERED_LIMESTONE_BRICK_WALL);
                        output.accept(ModBlocks.WEATHERED_LIMESTONE_POLISHED_WALL);
                        output.accept(ModBlocks.WEATHERED_LIMESTONE_PAVED_BRICK_WALL);
                        output.accept(ModBlocks.WEATHERED_LIMESTONE_COBBLESTONE_WALL);
                        output.accept(ModBlocks.WEATHERED_LIMESTONE_FANCY_BRICK_WALL);
                        output.accept(ModBlocks.WEATHERED_LIMESTONE_WALL);
                        output.accept(ModBlocks.WEATHERED_LIMESTONE_LAYERED_WALL);

                        output.accept(ModBlocks.GABBRO);
                        output.accept(ModBlocks.GABBRO_PILLAR);
                        output.accept(ModBlocks.GABBRO_CHISELED_BRICKS);
                        output.accept(ModBlocks.GABBRO_LAYERED_BLOCK);
                        output.accept(ModBlocks.GABBRO_BRICKS);
                        output.accept(ModBlocks.GABBRO_COBBLESTONE);
                        output.accept(ModBlocks.GABBRO_PAVED_BRICKS);
                        output.accept(ModBlocks.GABBRO_PAVED_BRICK_SLAB);
                        output.accept(ModBlocks.GABBRO_POLISHED_BLOCK);
                        output.accept(ModBlocks.GABBRO_FANCY_BRICKS);
                        output.accept(ModBlocks.GABBRO_BRICK_SLAB);
                        output.accept(ModBlocks.GABBRO_POLISHED_SLAB);
                        output.accept(ModBlocks.GABBRO_SLAB);
                        output.accept(ModBlocks.GABBRO_FANCY_BRICK_SLAB);
                        output.accept(ModBlocks.GABBRO_COBBLESTONE_SLAB);
                        output.accept(ModBlocks.GABBRO_LAYERED_SLAB);
                        output.accept(ModBlocks.GABBRO_COBBLESTONE_STAIRS);
                        output.accept(ModBlocks.GABBRO_LAYERED_STAIRS);
                        output.accept(ModBlocks.GABBRO_FANCY_BRICK_STAIRS);
                        output.accept(ModBlocks.GABBRO_BRICK_STAIRS);
                        output.accept(ModBlocks.GABBRO_STAIRS);
                        output.accept(ModBlocks.GABBRO_PAVED_BRICK_STAIRS);
                        output.accept(ModBlocks.GABBRO_POLISHED_STAIRS);
                        output.accept(ModBlocks.GABBRO_BRICK_WALL);
                        output.accept(ModBlocks.GABBRO_POLISHED_WALL);
                        output.accept(ModBlocks.GABBRO_PAVED_BRICK_WALL);
                        output.accept(ModBlocks.GABBRO_COBBLESTONE_WALL);
                        output.accept(ModBlocks.GABBRO_FANCY_BRICK_WALL);
                        output.accept(ModBlocks.GABBRO_WALL);
                        output.accept(ModBlocks.GABBRO_LAYERED_WALL);
                    }).build());

    /** Called from the mod initializer; loading this class registers the tab. */
    public static void register() {
    }
}
