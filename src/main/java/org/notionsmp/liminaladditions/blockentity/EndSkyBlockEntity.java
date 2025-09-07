package org.notionsmp.liminaladditions.blockentity;

import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.BlockState;
import net.minecraft.util.math.BlockPos;

public class EndSkyBlockEntity extends BlockEntity {
    public EndSkyBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntities.END_SKY_BLOCK_BE_TYPE, pos, state);
    }
}
