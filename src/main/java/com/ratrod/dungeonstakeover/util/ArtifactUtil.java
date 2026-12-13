package com.ratrod.dungeonstakeover.util;

import com.ratrod.dungeonstakeover.common.player.ArtifactData;
import com.ratrod.dungeonstakeover.registry.DTAttachments;
import net.minecraft.world.entity.player.Player;
import net.nikdo53.neobackports.io.attachment.DataAttachmentRegistry;

public final class ArtifactUtil {
    private ArtifactUtil() {
    }

    public static ArtifactData getArtifactData(Player pPlayer) {
        ArtifactData data = DataAttachmentRegistry.get(pPlayer, DTAttachments.ARTIFACT_DATA.value());

        if (data == null) {
            data = new ArtifactData();
            DataAttachmentRegistry.set(pPlayer, DTAttachments.ARTIFACT_DATA.value(), data);

            ArtifactData stored = DataAttachmentRegistry.get(pPlayer, DTAttachments.ARTIFACT_DATA.value());

            if (stored != null) {
                return stored;
            }
        }

        return data;
    }
}
