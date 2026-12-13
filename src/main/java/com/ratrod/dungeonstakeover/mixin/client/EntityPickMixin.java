package com.ratrod.dungeonstakeover.mixin.client;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.ratrod.dungeonstakeover.common.block.SummonerBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(Entity.class)
public abstract class EntityPickMixin {

    @WrapOperation(method = "pick", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/Level;clip(Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;"))
    private BlockHitResult dungeonstakeover$pickSummonerBlock(Level pLevel, ClipContext pContext, Operation<BlockHitResult> pOriginal) {
        BlockHitResult result = pOriginal.call(pLevel, pContext);

        if (!(((Entity) (Object) this) instanceof Player player) || !player.canUseGameMasterBlocks()) {
            return result;
        }

        Vec3 from = pContext.getFrom();
        Vec3 to = pContext.getTo();
        BlockHitResult best = null;
        double bestDistance = Double.MAX_VALUE;

        for (BlockPos pos : BlockPos.betweenClosed(BlockPos.containing(from.x, from.y, from.z), BlockPos.containing(to.x, to.y, to.z))) {
            if (!(pLevel.getBlockState(pos).getBlock() instanceof SummonerBlock)) {
                continue;
            }

            BlockHitResult hit = SummonerBlock.PICK_SHAPE.clip(from, to, pos.immutable());

            if (hit != null) {
                double distance = from.distanceToSqr(hit.getLocation());

                if (distance < bestDistance) {
                    bestDistance = distance;
                    best = hit;
                }
            }
        }

        if (best == null) {
            return result;
        }

        if (result != null && result.getType() != HitResult.Type.MISS && from.distanceToSqr(result.getLocation()) <= bestDistance) {
            return result;
        }

        return best;
    }
}
