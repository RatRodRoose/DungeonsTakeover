package com.ratrod.dungeonstakeover.common.entities.misc;

import com.ratrod.dungeonstakeover.DungeonsTakeover;
import com.ratrod.dungeonstakeover.client.renderers.misc.ConjuredFireTextures;
import com.ratrod.dungeonstakeover.config.DTConfigManager;
import com.ratrod.dungeonstakeover.registry.DTEffeks;
import com.ratrod.dungeonstakeover.registry.DTEntityTypes;
import com.ratrod.dungeonstakeover.util.EntityUtil;
import mod.chloeprime.aaaparticles.api.common.AAALevel;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

public class ConjuredFire extends GroundProjectile {
    public ConjuredFire(EntityType<? extends ConjuredFire> pEntityType, Level pLevel) {
        super(pEntityType, pLevel);

        this.setYRot(0.0F);
        this.lifeTicks = DTConfigManager.COMMON.corruptedCauldronFireLifetimeTicks.get();
    }

    public ConjuredFire(Level pLevel, double pX, double pY, double pZ, @Nullable LivingEntity pOwner) {
        this(DTEntityTypes.CONJURED_FIRE.value(), pLevel);

        this.setOwner(pOwner);
        this.setPos(pX, pY, pZ);
    }

    public ConjuredFire(Level pLevel, BlockPos pPos, @Nullable LivingEntity pOwner) {
        this(pLevel, pPos.getX(), pPos.getY(), pPos.getZ(), pOwner);
    }

    public ConjuredFire(Level pLevel, Vec3 pPos, @Nullable LivingEntity pOwner) {
        this(pLevel, pPos.x(), pPos.y(), pPos.z(), pOwner);
    }

    public ResourceLocation getResourceLocation() {
        return ConjuredFireTextures.TEXTURE;
    }

    @Override
    public float getPickRadius() {
        return 1.0F;
    }

    @Override
    public void tick() {
        super.tick();

        if (this.level().isClientSide()) {
            if (!DTConfigManager.CLIENT.reducedParticles.get() && this.tickCount % 3 == 0) {
                AAALevel.addParticle(level(), DTEffeks.CONJURED_FIRE_EMBERS.paced("conjured_fire_embers", this.getId(), this.tickCount, 3, 5).position(this.getX(), this.getY() + 0.175D, this.getZ()).scale(0.6F));
            }

            if (this.level().random.nextInt(24) == 0) {
                this.level().playLocalSound(this.blockPosition().getX() + 0.5, this.blockPosition().getY() + 0.5, this.blockPosition().getZ() + 0.5, SoundEvents.FIRE_AMBIENT, SoundSource.BLOCKS, 1.0F + this.level().random.nextFloat(), this.level().random.nextFloat() * 0.7F + 0.3F, false);
            }
        } else {
            if (!this.isNoGravity()) {
                EntityUtil.moveDownToGround(this);
            }

            if (this.lifeTicks > 13) {
                for (LivingEntity livingEntity : this.level().getEntitiesOfClass(LivingEntity.class, this.getBoundingBox())) {
                    this.dealDamageTo(livingEntity);
                }
            }

            --this.lifeTicks;

            if (this.lifeTicks < 0) {
                this.discard();
            }

            if (this.isInWater()) {
                this.level().broadcastEntityEvent(this, (byte) 6);
                this.discard();
            }
        }
    }

    public void dealDamageTo(LivingEntity pTarget) {
        LivingEntity owner = this.getOwner();
        Vec3 movement = pTarget.getDeltaMovement();
        float damage = DTConfigManager.COMMON.corruptedCauldronFireDamage.get().floatValue();

        if (!pTarget.isAlive() || pTarget.isInvulnerable()) {
            return;
        }

        if (owner == null) {
            if (pTarget.hurt(this.damageSources().generic(), damage) && !pTarget.fireImmune()) {
                pTarget.setDeltaMovement(movement);
                pTarget.invulnerableTime = 15;
            }
        } else {
            if (pTarget == owner) {
                return;
            }

            if (owner instanceof Mob mobOwner) {
                if (mobOwner instanceof Enemy && pTarget instanceof Enemy && mobOwner.getTarget() != pTarget) {
                    return;
                }
            }

            if (owner.isAlliedTo(pTarget)) {
                return;
            }

            if (pTarget.hurt(this.damageSources().indirectMagic(this, owner), damage) && !pTarget.fireImmune()) {
                pTarget.setDeltaMovement(movement);

                pTarget.invulnerableTime = 15;
            }
        }
    }

    @Override
    public void handleEntityEvent(byte pId) {
        super.handleEntityEvent(pId);

        if (pId == 6 && !this.isSilent()) {
            this.level().playLocalSound(this.getX(), this.getY(), this.getZ(), SoundEvents.FIRE_EXTINGUISH, this.getSoundSource(), 1.0F, 1.0F, false);
        }
    }
}
