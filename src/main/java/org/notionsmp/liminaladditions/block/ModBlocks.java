package org.notionsmp.liminaladditions.block;

import net.fabricmc.fabric.api.item.v1.FabricItemSettings;
import net.fabricmc.fabric.api.object.builder.v1.block.FabricBlockSettings;
import net.minecraft.block.Block;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import org.notionsmp.liminaladditions.LiminalAdditions;

public class ModBlocks {
    public static final Block END_SKY_BLOCK = registerBlock("end_sky_block",
            new EndSkyBlock(FabricBlockSettings.create().strength(1.5f)));

    public static final Block CORRUPTION_BLOCK = registerBlock("corruption_block",
            new CorruptionBlock(FabricBlockSettings.create().strength(2.0f).luminance(10)));

    private static Block registerBlock(String name, Block block) {
        registerBlockItem(name, block);
        return Registry.register(Registries.BLOCK, new Identifier(LiminalAdditions.MODID, name), block);
    }

    private static Item registerBlockItem(String name, Block block) {
        return Registry.register(Registries.ITEM, new Identifier(LiminalAdditions.MODID, name),
                new BlockItem(block, new FabricItemSettings()));
    }

    public static void register() {}
}