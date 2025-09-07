package org.notionsmp.liminaladditions;

import net.fabricmc.api.ModInitializer;
import org.notionsmp.liminaladditions.block.ModBlocks;
import org.notionsmp.liminaladditions.blockentity.ModBlockEntities;

public class LiminalAdditions implements ModInitializer {
    public static final String MODID = "liminaladditions";

    @Override
    public void onInitialize() {
        ModBlocks.register();
        ModBlockEntities.register();
    }
}
