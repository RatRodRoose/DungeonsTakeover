package com.ratrod.dungeonstakeover.client.particles;

import com.ratrod.dungeonstakeover.common.block.BrazierBlock;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.ParticleRenderType;
import net.minecraft.client.particle.SpriteSet;
import net.minecraft.client.particle.TextureSheetParticle;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;

import java.util.HashMap;
import java.util.Map;

public class FireflyParticle extends TextureSheetParticle {

    private static final Map<BlockPos, Integer> TICK = new HashMap<>();
    private static final Map<BlockPos, Integer> LIVE = new HashMap<>();

    private static SpriteSet spriteSet;
    private static long spawnedTick = Long.MIN_VALUE;

    private final BlockPos anchor;
    private final double homeX;
    private final double homeY;
    private final double homeZ;
    private boolean counted;

    private FireflyParticle(ClientLevel level, BlockPos anchor, double x, double y, double z) {
        super(level, x, y, z);

        this.anchor = anchor;
        this.homeX = x;
        this.homeY = y;
        this.homeZ = z;

        this.lifetime = Integer.MAX_VALUE;
        this.alpha = 0.0F;
        this.quadSize = 0.25F + this.random.nextFloat() * 0.15F;
        this.friction = 0.88F;
        this.hasPhysics = false;
    }

    public static void spawnOrTopUp(Level level, BlockPos pos, RandomSource random) {
        if (spriteSet == null || !(level instanceof ClientLevel clientLevel)) {
            return;
        }

        int missing = 8 - countFor(pos) - spawnedThisTick(level, pos);

        if (missing <= 0) {
            return;
        }

        BlockPos anchor = pos.immutable();

        for (int i = 0; i < missing; ++i) {
            FireflyParticle firefly = new FireflyParticle(clientLevel, anchor, anchor.getX() + 0.5D + (random.nextDouble() - 0.5D) * 3.5D, anchor.getY() + 0.8D + random.nextDouble() * 2.2D, anchor.getZ() + 0.5D + (random.nextDouble() - 0.5D) * 3.5D);

            firefly.pickSprite(spriteSet);
            firefly.counted = true;
            LIVE.merge(anchor, 1, Integer::sum);
            Minecraft.getInstance().particleEngine.add(firefly);
        }

        TICK.merge(anchor, missing, Integer::sum);
    }

    private static int countFor(BlockPos anchor) {
        return LIVE.getOrDefault(anchor, 0);
    }

    private static int spawnedThisTick(Level level, BlockPos anchor) {
        if (level.getGameTime() != spawnedTick) {
            TICK.clear();
            spawnedTick = level.getGameTime();
        }

        return TICK.getOrDefault(anchor, 0);
    }

    @Override
    public void remove() {
        if (this.counted) {
            this.counted = false;
            LIVE.computeIfPresent(this.anchor, (key, value) -> value > 1 ? value - 1 : null);
        }

        super.remove();
    }

    @Override
    public void tick() {
        if (!this.isAnchored()) {
            this.remove();

            return;
        }

        float fadeIn = Mth.clamp((this.age + 1) / 20.0F, 0.0F, 1.0F);

        this.xd += (this.random.nextDouble() - 0.5D) * 0.02D * fadeIn;
        this.yd += ((this.random.nextDouble() - 0.5D) * 0.02D + Mth.sin((this.age + 1) * 0.2F) * 0.004D) * fadeIn;
        this.zd += (this.random.nextDouble() - 0.5D) * 0.02D * fadeIn;

        double dx = this.x - this.homeX;
        double dy = this.y - this.homeY;
        double dz = this.z - this.homeZ;

        if (dx * dx + dy * dy + dz * dz > 2.0D * 2.0D) {
            this.xd -= dx * 0.08D;
            this.yd -= dy * 0.08D;
            this.zd -= dz * 0.08D;
        }

        super.tick();

        this.alpha = fadeIn;
    }

    private boolean isAnchored() {
        if (!this.level.hasChunkAt(this.anchor)) {
            return false;
        }

        BlockState state = this.level.getBlockState(this.anchor);

        return state.getBlock() instanceof BrazierBlock && !state.getValue(BrazierBlock.WATERLOGGED);
    }

    @Override
    protected int getLightColor(float partialTick) {
        return LightTexture.FULL_BRIGHT;
    }

    @Override
    public ParticleRenderType getRenderType() {
        return ParticleRenderType.PARTICLE_SHEET_TRANSLUCENT;
    }

    public static class Provider implements ParticleProvider<SimpleParticleType> {
        public Provider(SpriteSet sprites) {
            spriteSet = sprites;
        }

        @Override
        public Particle createParticle(SimpleParticleType type, ClientLevel level, double x, double y, double z, double xSpeed, double ySpeed, double zSpeed) {
            return null;
        }
    }
}
