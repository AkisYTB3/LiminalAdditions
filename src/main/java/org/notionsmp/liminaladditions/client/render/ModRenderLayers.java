package org.notionsmp.liminaladditions.client.render;

import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.RenderPhase;
import net.minecraft.client.render.VertexFormat;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.util.Identifier;
import org.notionsmp.liminaladditions.LiminalAdditions;

public class ModRenderLayers {
    public static final Identifier CORRUPTION_TEXTURE = new Identifier(LiminalAdditions.MODID, "textures/block/corruption.png");
    public static final Identifier CORRUPTION_NOISE = new Identifier(LiminalAdditions.MODID, "textures/block/corruption_noise.png");

    public static final RenderLayer CORRUPTION_LAYER = RenderLayer.of(
            "corruption",
            VertexFormats.POSITION,
            VertexFormat.DrawMode.QUADS,
            256,
            false,
            false,
            RenderLayer.MultiPhaseParameters.builder()
                    .program(RenderPhase.END_PORTAL_PROGRAM)
                    .texture(
                            RenderPhase.Textures.create()
                                    .add(CORRUPTION_TEXTURE, false, false)
                                    .add(CORRUPTION_NOISE, false, false)
                                    .build()
                    )
                    .build(false)
    );
}