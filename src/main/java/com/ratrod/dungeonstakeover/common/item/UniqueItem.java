package com.ratrod.dungeonstakeover.common.item;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;

import java.util.List;

public interface UniqueItem {
    String SHIFT_HINT_KEY = "tooltip.dungeonstakeover.shift_hint";

    static void appendPassive(List<Component> pTooltipComponents, String pAbilityKey, boolean pExpanded, List<Component> pDetails) {
        MutableComponent header = Component.translatable(pAbilityKey).withStyle(ChatFormatting.LIGHT_PURPLE);

        if (!pExpanded) {
            header.append(Component.literal(" ")).append(Component.translatable(SHIFT_HINT_KEY).withStyle(ChatFormatting.DARK_GRAY));
            pTooltipComponents.add(header);
            return;
        }

        pTooltipComponents.add(header);
        pTooltipComponents.addAll(pDetails);
    }
}
