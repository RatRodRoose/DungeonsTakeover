package com.ratrod.dungeonstakeover.client.renderers.layers;

import com.ratrod.dungeonstakeover.DungeonsTakeover;
import com.ratrod.dungeonstakeover.client.models.armor.CauldronHelmetModel;
import com.ratrod.dungeonstakeover.client.models.entity.boss.CorruptedCauldronModel;
import com.ratrod.dungeonstakeover.client.models.entity.hostile.ConjuredSlimeModel;
import com.ratrod.dungeonstakeover.client.models.entity.misc.ArchIllagerModel;
import com.ratrod.dungeonstakeover.client.models.misc.FireEntityModel;
import com.ratrod.dungeonstakeover.client.models.projectile.ConjuredBallModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.builders.LayerDefinition;

import java.util.function.Supplier;

public class DTModelLayers {

    public static final ModelLayerLocation CONJURED_SLIME = new ModelLayerLocation(DungeonsTakeover.prefix("conjured_slime"), "main");
    public static final ModelLayerLocation CONJURED_SLIME_OUTER = new ModelLayerLocation(DungeonsTakeover.prefix("conjured_slime"), "outer");
    public static final ModelLayerLocation CONJURED_BALL = new ModelLayerLocation(DungeonsTakeover.prefix("conjured_ball"), "main");
    public static final ModelLayerLocation CONJURED_FIRE = new ModelLayerLocation(DungeonsTakeover.prefix("conjured_fire"), "main");
    public static final ModelLayerLocation CORRUPTED_CAULDRON = new ModelLayerLocation(DungeonsTakeover.prefix("corrupted_cauldron"), "main");
    public static final ModelLayerLocation CORRUPTED_CAULDRON_FIRE = new ModelLayerLocation(DungeonsTakeover.prefix("corrupted_cauldron"), "fire");
    public static final ModelLayerLocation CAULDRON_HELMET = new ModelLayerLocation(DungeonsTakeover.prefix("cauldron_helmet"), "main");
    public static final ModelLayerLocation ARCH_ILLAGER = new ModelLayerLocation(DungeonsTakeover.prefix("arch_illager"), "main");

    public static final Supplier<LayerDefinition> CONJURED_SLIME_LAYER = ConjuredSlimeModel::createInnerBodyLayer;
    public static final Supplier<LayerDefinition> CONJURED_SLIME_OUTER_LAYER = ConjuredSlimeModel::createOuterBodyLayer;
    public static final Supplier<LayerDefinition> CONJURED_BALL_LAYER = ConjuredBallModel::createBodyLayer;
    public static final Supplier<LayerDefinition> CONJURED_FIRE_LAYER = FireEntityModel::createBodyLayer;
    public static final Supplier<LayerDefinition> CORRUPTED_CAULDRON_LAYER = CorruptedCauldronModel::createBodyLayer;
    public static final Supplier<LayerDefinition> CORRUPTED_CAULDRON_FIRE_LAYER = CorruptedCauldronModel::createFireLayer;
    public static final Supplier<LayerDefinition> CAULDRON_HELMET_LAYER = CauldronHelmetModel::createBodyLayer;
    public static final Supplier<LayerDefinition> ARCH_ILLAGER_LAYER = ArchIllagerModel::createBodyLayer;
}
