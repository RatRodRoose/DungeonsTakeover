package com.ratrod.dungeonstakeover.common.worldgen.surface_rule;

import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.SurfaceRules;
import net.minecraft.world.level.levelgen.VerticalAnchor;
import net.minecraft.world.level.levelgen.placement.CaveSurface;
import net.minecraft.world.level.levelgen.synth.NormalNoise;

import java.util.ArrayList;
import java.util.List;

public class SurfaceRuleBuilder {
    private final List<ResourceKey<Biome>> biomes = new ArrayList<>();
    private final List<SurfaceRules.RuleSource> layers = new ArrayList<>();

    private SurfaceRuleBuilder() {
    }

    @SafeVarargs
    public static SurfaceRuleBuilder create(ResourceKey<Biome>... pBiomes) {
        SurfaceRuleBuilder builder = new SurfaceRuleBuilder();
        builder.biomes.addAll(List.of(pBiomes));
        return builder;
    }

    public SurfaceRuleBuilder floodAt(int pY, ResourceKey<NormalNoise.NoiseParameters> pNoise, double pMinThreshold) {
        return this.when(
                SurfaceRules.yBlockCheck(VerticalAnchor.absolute(pY), 0),
                SurfaceRules.ifTrue(
                        SurfaceRules.not(SurfaceRules.yBlockCheck(VerticalAnchor.absolute(pY + 1), 0)),
                        SurfaceRules.ifTrue(SurfaceRules.noiseCondition(pNoise, pMinThreshold), SurfaceRules.state(Blocks.WATER.defaultBlockState()))
                )
        );
    }

    public SurfaceRuleBuilder surface(BlockState pDryState, BlockState pSubmergedState) {
        return this.when(
                SurfaceRules.ON_FLOOR,
                SurfaceRules.sequence(
                        SurfaceRules.ifTrue(SurfaceRules.waterBlockCheck(0, 0), SurfaceRules.state(pDryState)),
                        SurfaceRules.state(pSubmergedState)
                )
        );
    }

    public SurfaceRuleBuilder underFloor(BlockState pState) {
        return this.when(SurfaceRules.UNDER_FLOOR, SurfaceRules.state(pState));
    }

    public SurfaceRuleBuilder soilDepth(int pDepth, BlockState pState) {
        return this.when(SurfaceRules.stoneDepthCheck(pDepth, false, 0, CaveSurface.FLOOR), SurfaceRules.state(pState));
    }

    public SurfaceRuleBuilder when(SurfaceRules.ConditionSource pCondition, SurfaceRules.RuleSource pRule) {
        this.layers.add(SurfaceRules.ifTrue(pCondition, pRule));
        return this;
    }

    public SurfaceRuleBuilder layer(SurfaceRules.RuleSource pRule) {
        this.layers.add(pRule);
        return this;
    }

    @SuppressWarnings("unchecked")
    public SurfaceRules.RuleSource build() {
        SurfaceRules.RuleSource rule = SurfaceRules.sequence(this.layers.toArray(SurfaceRules.RuleSource[]::new));

        if (!this.biomes.isEmpty()) {
            rule = SurfaceRules.ifTrue(SurfaceRules.isBiome(this.biomes.toArray(new ResourceKey[0])), rule);
        }

        return SurfaceRules.ifTrue(SurfaceRules.abovePreliminarySurface(), rule);
    }
}
