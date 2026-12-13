package com.ratrod.dungeonstakeover.util;

import net.minecraft.core.Direction;
import net.minecraft.network.protocol.game.ClientboundTeleportEntityPacket;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.SlabType;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

public final class EntityUtil {
    private EntityUtil() {
    }

    public static void moveDownToGround(Entity pEntity) {
        HitResult hitResult = rayTrace(pEntity);

        if (hitResult.getType() == HitResult.Type.BLOCK) {
            BlockHitResult blockHitResult = (BlockHitResult) hitResult;

            if (blockHitResult.getDirection() == Direction.UP) {
                BlockState hitBlock = pEntity.level().getBlockState(blockHitResult.getBlockPos());

                if (hitBlock.getBlock() instanceof SlabBlock && hitBlock.getValue(BlockStateProperties.SLAB_TYPE) == SlabType.BOTTOM) {
                    pEntity.setPos(pEntity.getX(), (double) ((float) blockHitResult.getBlockPos().getY() + 1.0625F - 0.5F), pEntity.getZ());
                } else {
                    pEntity.setPos(pEntity.getX(), (double) ((float) blockHitResult.getBlockPos().getY() + 1.0625F), pEntity.getZ());
                }

                if (pEntity.level() instanceof ServerLevel serverLevel) {
                    serverLevel.getChunkSource().broadcast(pEntity, new ClientboundTeleportEntityPacket(pEntity));
                }
            }
        }
    }

    private static HitResult rayTrace(Entity pEntity) {
        Vec3 startPos = new Vec3(pEntity.getX(), pEntity.getY(), pEntity.getZ());
        Vec3 endPos = new Vec3(pEntity.getX(), (double) pEntity.level().getMinBuildHeight(), pEntity.getZ());

        return pEntity.level().clip(new ClipContext(startPos, endPos, ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, pEntity));
    }
}
