package com.ratrod.dungeonstakeover.client.gui;

import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.ratrod.dungeonstakeover.common.block.entity.BossSummonerBlockEntity;
import com.ratrod.dungeonstakeover.network.DTNetwork;
import com.ratrod.dungeonstakeover.network.c2s.SetSummonMobPacket;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.CycleButton;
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

public class BossSummonerScreen extends Screen {

    private final BossSummonerBlockEntity blockEntity;
    private EditBox mobIdEdit;
    private EditBox nbtEdit;
    private CycleButton<Boolean> archIllagerButton;
    private @Nullable Component error;

    public BossSummonerScreen(BossSummonerBlockEntity pBlockEntity) {
        super(Component.translatable("screen.dungeonstakeover.boss_summoner"));

        this.blockEntity = pBlockEntity;
    }

    public static void open(BossSummonerBlockEntity pBlockEntity) {
        Minecraft.getInstance().setScreen(new BossSummonerScreen(pBlockEntity));
    }

    @Override
    protected void init() {
        this.addRenderableWidget(Button.builder(CommonComponents.GUI_DONE, pButton -> this.onDone()).bounds(this.width / 2 - 4 - 150, 212, 150, 20).build());
        this.addRenderableWidget(Button.builder(CommonComponents.GUI_CANCEL, pButton -> this.onCancel()).bounds(this.width / 2 + 4, 212, 150, 20).build());

        this.mobIdEdit = this.addRenderableWidget(new EditBox(this.font, this.width / 2 - 150, 88, 300, 20, Component.translatable("gui.dungeonstakeover.boss_summoner.mob_id")));
        this.mobIdEdit.setMaxLength(128);
        this.mobIdEdit.setValue(this.blockEntity.getMobId());

        CompoundTag entityNbt = this.blockEntity.getEntityNbt();

        this.nbtEdit = this.addRenderableWidget(new EditBox(this.font, this.width / 2 - 150, 138, 300, 20, Component.translatable("gui.dungeonstakeover.boss_summoner.entity_nbt")));
        this.nbtEdit.setMaxLength(1024);
        this.nbtEdit.setValue(entityNbt.isEmpty() ? "" : entityNbt.toString());

        this.archIllagerButton = this.addRenderableWidget(CycleButton.onOffBuilder(this.blockEntity.isArchIllager())
                .displayOnlyValue()
                .create(this.width / 2 + 4 + 100, 178, 50, 20, Component.translatable("gui.dungeonstakeover.boss_summoner.arch_illager")));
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
        pGuiGraphics.drawString(this.font, Component.translatable("gui.dungeonstakeover.boss_summoner.mob_id"), this.width / 2 - 150, 75, 10526880, false);
        pGuiGraphics.drawString(this.font, Component.translatable("gui.dungeonstakeover.boss_summoner.entity_nbt"), this.width / 2 - 150, 125, 10526880, false);
        pGuiGraphics.drawString(this.font, Component.translatable("gui.dungeonstakeover.boss_summoner.arch_illager"), this.width / 2 + 154 - this.font.width(Component.translatable("gui.dungeonstakeover.boss_summoner.arch_illager")), 168, 10526880, false);

        if (this.error != null) {
            pGuiGraphics.drawCenteredString(this.font, this.error, this.width / 2, 200, 16733525);
        }
    }

    private void onDone() {
        ResourceLocation mobId = ResourceLocation.tryParse(this.mobIdEdit.getValue().trim());

        if (mobId == null || !BuiltInRegistries.ENTITY_TYPE.containsKey(mobId)) {
            this.error = Component.translatable("gui.dungeonstakeover.boss_summoner.invalid_mob_id");

            return;
        }

        String rawNbt = this.nbtEdit.getValue().trim();
        CompoundTag entityNbt = null;

        if (!rawNbt.isEmpty()) {
            try {
                entityNbt = TagParser.parseTag(rawNbt);
            } catch (CommandSyntaxException exception) {
                this.error = Component.translatable("gui.dungeonstakeover.boss_summoner.invalid_nbt");

                return;
            }
        }

        DTNetwork.sendToServer(new SetSummonMobPacket(this.blockEntity.getBlockPos(), mobId.toString(), this.archIllagerButton.getValue(), Optional.ofNullable(entityNbt)));
        this.minecraft.setScreen(null);
    }

    private void onCancel() {
        this.minecraft.setScreen(null);
    }
}