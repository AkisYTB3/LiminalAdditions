package org.notionsmp.liminaladditions;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.BlockEntityRendererRegistry;
import org.notionsmp.liminaladditions.blockentity.ModBlockEntities;
import org.notionsmp.liminaladditions.blockentity.ber.*;

public class LiminalAdditionsClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        BlockEntityRendererRegistry.register(ModBlockEntities.END_SKY_BLOCK_BE_TYPE, EndSkyBlockEntityRenderer::new);
        BlockEntityRendererRegistry.register(ModBlockEntities.CORRUPTION_BLOCK_BE_TYPE, CorruptionBlockEntityRenderer::new);
    }
}
