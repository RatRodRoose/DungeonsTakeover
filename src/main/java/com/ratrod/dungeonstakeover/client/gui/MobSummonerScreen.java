package com.ratrod.dungeonstakeover.client.gui;

import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.ratrod.dungeonstakeover.common.block.entity.MobSummonerBlockEntity;
import com.ratrod.dungeonstakeover.network.DTNetwork;
import com.ratrod.dungeonstakeover.network.c2s.SetMobSummonerMobPacket;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.TagParser;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.Nullable;

import java.util.Optional;

public class MobSummonerScreen extends Screen {
    private final MobSummonerBlockEntity blockEntity;
    private EditBox mobIdEdit;
    private EditBox nbtEdit;
    private @Nullable Component error;

    public MobSummonerScreen(MobSummonerBlockEntity pBlockEntity) {
        super(Component.translatable("screen.dungeonstakeover.mob_summoner"));

        this.blockEntity = pBlockEntity;
    }

    public static void open(MobSummonerBlockEntity pBlockEntity) {
        Minecraft.getInstance().setScreen(new MobSummonerScreen(pBlockEntity));
    }

    @Override
    protected void init() {
        this.addRenderableWidget(Button.builder(CommonComponents.GUI_DONE, pButton -> this.onDone()).bounds(this.width / 2 - 4 - 150, 202, 150, 20).build());
        this.addRenderableWidget(Button.builder(CommonComponents.GUI_CANCEL, pButton -> this.onCancel()).bounds(this.width / 2 + 4, 202, 150, 20).build());

        this.mobIdEdit = this.addRenderableWidget(new EditBox(this.font, this.width / 2 - 150, 92, 300, 20, Component.translatable("gui.dungeonstakeover.mob_summoner.mob_id")));
        this.mobIdEdit.setMaxLength(128);
        this.mobIdEdit.setValue(this.blockEntity.getMobId());

        CompoundTag entityNbt = this.blockEntity.getEntityNbt();

        this.nbtEdit = this.addRenderableWidget(new EditBox(this.font, this.width / 2 - 150, 144, 300, 20, Component.translatable("gui.dungeonstakeover.mob_summoner.entity_nbt")));
        this.nbtEdit.setMaxLength(1024);
        this.nbtEdit.setValue(entityNbt.isEmpty() ? "" : entityNbt.toString());
    }

    @Override
    protected void setInitialFocus() {
        this.setInitialFocus(this.mobIdEdit);
    }

    @Override
    public void renderBackground(GuiGraphics pGuiGraphics, int pMouseX, int pMouseY, float pPartialTick) {
        this.renderTransparentBackground(pGuiGraphics);
    }

    @Override
    public void render(GuiGraphics pGuiGraphics, int pMouseX, int pMouseY, float pPartialTick) {
        super.render(pGuiGraphics, pMouseX, pMouseY, pPartialTick);

        pGuiGraphics.drawCenteredString(this.font, this.title, this.width / 2, 40, 16777215);
        pGuiGraphics.drawString(this.font, Component.translatable("gui.dungeonstakeover.mob_summoner.mob_id"), this.width / 2 - 150, 79, 10526880, false);
        pGuiGraphics.drawString(this.font, Component.translatable("gui.dungeonstakeover.mob_summoner.entity_nbt"), this.width / 2 - 150, 131, 10526880, false);

        if (this.error != null) {
            pGuiGraphics.drawCenteredString(this.font, this.error, this.width / 2, 190, 16733525);
        }
    }

    private void onDone() {
        ResourceLocation mobId = ResourceLocation.tryParse(this.mobIdEdit.getValue().trim());

        if (mobId == null || !BuiltInRegistries.ENTITY_TYPE.containsKey(mobId)) {
            this.error = Component.translatable("gui.dungeonstakeover.mob_summoner.invalid_mob_id");

            return;
        }

        String rawNbt = this.nbtEdit.getValue().trim();
        CompoundTag entityNbt = null;

        if (!rawNbt.isEmpty()) {
            try {
                entityNbt = TagParser.parseTag(rawNbt);
            } catch (CommandSyntaxException exception) {
                this.error = Component.translatable("gui.dungeonstakeover.mob_summoner.invalid_nbt");

                return;
            }
        }

        DTNetwork.sendToServer(new SetMobSummonerMobPacket(this.blockEntity.getBlockPos(), mobId.toString(), Optional.ofNullable(entityNbt)));
        this.minecraft.setScreen(null);
    }

    private void onCancel() {
        this.minecraft.setScreen(null);
    }
}