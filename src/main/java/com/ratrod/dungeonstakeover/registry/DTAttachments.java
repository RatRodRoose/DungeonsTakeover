package com.ratrod.dungeonstakeover.registry;

import com.ratrod.dungeonstakeover.DungeonsTakeover;
import com.ratrod.dungeonstakeover.common.entities.MinionData;
import com.ratrod.dungeonstakeover.common.player.ArtifactData;
import com.ratrod.dungeonstakeover.common.player.SoulData;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.CapabilityManager;
import net.minecraftforge.common.capabilities.CapabilityToken;
import net.nikdo53.neobackports.io.attachment.AdvancedCapabilityType;
import net.nikdo53.neobackports.io.attachment.AttachmentType;
import net.nikdo53.neobackports.io.attachment.DataAttachment;
import net.nikdo53.neobackports.registry.DeferredHolder;
import net.nikdo53.neobackports.registry.DeferredRegisterTyped;
import net.nikdo53.neobackports.registry.NeoForgeRegistries;

public class DTAttachments {
    public static final DeferredRegisterTyped<AttachmentType<?>> ATTACHMENT_TYPE = DeferredRegisterTyped.create(NeoForgeRegistries.ATTACHMENT_TYPES, DungeonsTakeover.MOD_ID);

    public static final Capability<MinionAttachment> MINION_DATA_CAP = CapabilityManager.get(new CapabilityToken<>() {
    });
    public static final Capability<SoulAttachment> SOUL_DATA_CAP = CapabilityManager.get(new CapabilityToken<>() {
    });
    public static final Capability<ArtifactAttachment> ARTIFACT_DATA_CAP = CapabilityManager.get(new CapabilityToken<>() {
    });

    public static final DeferredHolder<AttachmentType<?>, AttachmentType<MinionData>> MINION_DATA = ATTACHMENT_TYPE.register("minion_data",
            () -> AttachmentType.builder(MINION_DATA_CAP, MinionData::new)
                    .serialize(MinionData.CODEC)
                    .canAttachTo(AdvancedCapabilityType.ENTITY)
                    .build());

    public static final DeferredHolder<AttachmentType<?>, AttachmentType<SoulData>> SOUL_DATA = ATTACHMENT_TYPE.register("soul_data",
            () -> AttachmentType.builder(SOUL_DATA_CAP, SoulData::new)
                    .serialize(SoulData.CODEC)
                    .sync(SoulData.STREAM_CODEC)
                    .copyOnDeath()
                    .canAttachTo(AdvancedCapabilityType.PLAYER)
                    .build());

    public static final DeferredHolder<AttachmentType<?>, AttachmentType<ArtifactData>> ARTIFACT_DATA = ATTACHMENT_TYPE.register("artifact_data",
            () -> AttachmentType.builder(ARTIFACT_DATA_CAP, ArtifactData::new)
                    .serialize(ArtifactData.CODEC)
                    .copyOnDeath()
                    .canAttachTo(AdvancedCapabilityType.PLAYER)
                    .build());

    public static class MinionAttachment extends DataAttachment<MinionData> {
    }

    public static class SoulAttachment extends DataAttachment<SoulData> {
    }

    public static class ArtifactAttachment extends DataAttachment<ArtifactData> {
    }

    private DTAttachments() {
    }
}
