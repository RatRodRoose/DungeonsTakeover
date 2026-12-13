package com.ratrod.dungeonstakeover.registry;

import com.ratrod.dungeonstakeover.DungeonsTakeover;
import com.ratrod.dungeonstakeover.common.entities.MinionData;
import com.ratrod.dungeonstakeover.common.player.ArtifactData;
import com.ratrod.dungeonstakeover.common.player.SoulData;
import net.neoforged.neoforge.attachment.AttachmentType;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

public class DTAttachments {
    public static final DeferredRegister<AttachmentType<?>> ATTACHMENT_TYPE = DeferredRegister.create(NeoForgeRegistries.ATTACHMENT_TYPES, DungeonsTakeover.MOD_ID);

    public static final DeferredHolder<AttachmentType<?>, AttachmentType<MinionData>> MINION_DATA = ATTACHMENT_TYPE.register("minion_data", () -> AttachmentType.serializable(MinionData::new).build());

    public static final DeferredHolder<AttachmentType<?>, AttachmentType<SoulData>> SOUL_DATA = ATTACHMENT_TYPE.register("soul_data", () -> AttachmentType.serializable(() -> new SoulData()).sync(SoulData.STREAM_CODEC).copyOnDeath().build());
    public static final DeferredHolder<AttachmentType<?>, AttachmentType<ArtifactData>> ARTIFACT_DATA = ATTACHMENT_TYPE.register("artifact_data", () -> AttachmentType.serializable(() -> new ArtifactData()).copyOnDeath().build());

    private DTAttachments() {

    }
}
