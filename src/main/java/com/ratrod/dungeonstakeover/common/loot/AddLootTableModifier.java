package com.ratrod.dungeonstakeover.common.loot;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraftforge.common.loot.IGlobalLootModifier;
import net.minecraftforge.common.loot.LootModifier;

public class AddLootTableModifier extends LootModifier {

    public static final Codec<AddLootTableModifier> CODEC = RecordCodecBuilder.create(inst -> LootModifier.codecStart(inst)
            .and(ResourceLocation.CODEC.fieldOf("loot_table").forGetter(m -> m.lootTable))
            .apply(inst, AddLootTableModifier::new));

    private final ResourceLocation lootTable;

    @Override
    public Codec<? extends IGlobalLootModifier> codec() {
        return CODEC;
    }

    public AddLootTableModifier(LootItemCondition[] conditions, ResourceLocation lootTable) {
        super(conditions);
        this.lootTable = lootTable;
    }

    @Override
    protected ObjectArrayList<ItemStack> doApply(ObjectArrayList<ItemStack> generatedLoot, LootContext context) {
        LootTable table = context.getResolver().getLootTable(this.lootTable);

        if (table != null) {
            table.getRandomItemsRaw(context, generatedLoot::add);
        }

        return generatedLoot;
    }
}