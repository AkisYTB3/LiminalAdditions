package org.notionsmp.liminaladditions.blockentity;

import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.registry.Registry;
import net.minecraft.registry.Registries;
import net.minecraft.util.Identifier;
import org.notionsmp.liminaladditions.LiminalAdditions;
import org.notionsmp.liminaladditions.block.ModBlocks;

public class ModBlockEntities {
    public static BlockEntityType<EndSkyBlockEntity> END_SKY_BLOCK_BE_TYPE;
    public static BlockEntityType<CorruptionBlockEntity> CORRUPTION_BLOCK_BE_TYPE;

    public static void register() {
        END_SKY_BLOCK_BE_TYPE = Registry.register(
                Registries.BLOCK_ENTITY_TYPE,
                new Identifier(LiminalAdditions.MODID, "end_sky_block"),
                BlockEntityType.Builder.create(EndSkyBlockEntity::new, ModBlocks.END_SKY_BLOCK).build(null)
        );

        CORRUPTION_BLOCK_BE_TYPE = Registry.register(
                Registries.BLOCK_ENTITY_TYPE,
                new Identifier(LiminalAdditions.MODID, "corruption_block"),
                BlockEntityType.Builder.create(CorruptionBlockEntity::new, ModBlocks.CORRUPTION_BLOCK).build(null)
        );
    }
}