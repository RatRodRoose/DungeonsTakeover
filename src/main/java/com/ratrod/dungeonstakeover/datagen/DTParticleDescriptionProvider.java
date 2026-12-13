package com.ratrod.dungeonstakeover.datagen;

import com.ratrod.dungeonstakeover.DungeonsTakeover;
import com.ratrod.dungeonstakeover.registry.DTParticleTypes;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.common.data.ParticleDescriptionProvider;

public class DTParticleDescriptionProvider extends ParticleDescriptionProvider {
    public DTParticleDescriptionProvider(PackOutput output, ExistingFileHelper fileHelper) {
        super(output, fileHelper);
    }

    @Override
    protected void addDescriptions() {
        this.sprite(DTParticleTypes.FIREFLY.get(), DungeonsTakeover.prefix("firefly"));
    }
}
