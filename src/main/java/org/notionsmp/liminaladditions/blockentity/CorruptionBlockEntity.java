package org.notionsmp.liminaladditions.blockentity;

import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.BlockState;
import net.minecraft.util.math.BlockPos;

public class CorruptionBlockEntity extends BlockEntity {
    public CorruptionBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntities.CORRUPTION_BLOCK_BE_TYPE, pos, state);
    }
}