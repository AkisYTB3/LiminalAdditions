package org.notionsmp.liminaladditions.blockentity.ber;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.block.entity.BlockEntityRenderer;
import net.minecraft.client.render.block.entity.BlockEntityRendererFactory;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.Direction;
import org.joml.Matrix4f;
import org.notionsmp.liminaladditions.blockentity.CorruptionBlockEntity;
import org.notionsmp.liminaladditions.client.render.ModRenderLayers;

@Environment(EnvType.CLIENT)
public class CorruptionBlockEntityRenderer implements BlockEntityRenderer<CorruptionBlockEntity> {
    public CorruptionBlockEntityRenderer(BlockEntityRendererFactory.Context ctx) {
    }

    @Override
    public void render(CorruptionBlockEntity entity, float tickDelta, MatrixStack matrices, VertexConsumerProvider vertexConsumers, int light, int overlay) {
        Matrix4f matrix = matrices.peek().getPositionMatrix();
        VertexConsumer consumer = vertexConsumers.getBuffer(getLayer());
        renderSides(entity, matrix, consumer);
    }

    private void renderSides(CorruptionBlockEntity entity, Matrix4f matrix, VertexConsumer consumer) {
        float bottom = getBottomYOffset();
        float top = getTopYOffset();

        renderSide(entity, matrix, consumer, 0.0F, 1.0F, 0.0F, 1.0F, 1.0F, 1.0F, 1.0F, 1.0F, Direction.SOUTH);
        renderSide(entity, matrix, consumer, 0.0F, 1.0F, 1.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, Direction.NORTH);
        renderSide(entity, matrix, consumer, 1.0F, 1.0F, 1.0F, 0.0F, 0.0F, 1.0F, 1.0F, 0.0F, Direction.EAST);
        renderSide(entity, matrix, consumer, 0.0F, 0.0F, 0.0F, 1.0F, 0.0F, 1.0F, 1.0F, 0.0F, Direction.WEST);
        renderSide(entity, matrix, consumer, 0.0F, 1.0F, bottom, bottom, 0.0F, 0.0F, 1.0F, 1.0F, Direction.DOWN);
        renderSide(entity, matrix, consumer, 0.0F, 1.0F, top, top, 1.0F, 1.0F, 0.0F, 0.0F, Direction.UP);
    }

    private void renderSide(CorruptionBlockEntity entity, Matrix4f model, VertexConsumer vertices,
                            float x1, float x2, float y1, float y2,
                            float z1, float z2, float z3, float z4, Direction side) {
        vertices.vertex(model, x1, y1, z1).next();
        vertices.vertex(model, x2, y1, z2).next();
        vertices.vertex(model, x2, y2, z3).next();
        vertices.vertex(model, x1, y2, z4).next();
    }

    protected float getTopYOffset() {
        return 1F;
    }

    protected float getBottomYOffset() {
        return 0F;
    }

    protected RenderLayer getLayer() {
        return ModRenderLayers.CORRUPTION_LAYER;
    }

    @Override
    public boolean rendersOutsideBoundingBox(CorruptionBlockEntity blockEntity) {
        return true;
    }
}