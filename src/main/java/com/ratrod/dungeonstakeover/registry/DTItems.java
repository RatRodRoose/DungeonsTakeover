package com.ratrod.dungeonstakeover.registry;

import com.ratrod.dungeonstakeover.DungeonsTakeover;
import com.ratrod.dungeonstakeover.common.item.armor.CauldronHelmetItem;
import com.ratrod.dungeonstakeover.common.item.weapons.ScatterCrossbowItem;
import com.ratrod.dungeonstakeover.common.item.weapons.SoulKnife;
import com.ratrod.dungeonstakeover.common.item.artifacts.DeathcapMushroom;
import com.ratrod.dungeonstakeover.common.item.artifacts.SoulHarvester;
import com.ratrod.dungeonstakeover.common.item.artifacts.SoulHealer;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.component.ChargedProjectiles;
import net.neoforged.neoforge.common.DeferredSpawnEggItem;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class DTItems {
    public static final DeferredRegister.Items ITEM = DeferredRegister.createItems(DungeonsTakeover.MOD_ID);

    public static final DeferredItem<Item> CONJURED_SLIME_BALL = ITEM.register("conjured_slime_ball", () -> new Item(new Item.Properties()));
    public static final DeferredItem<DeferredSpawnEggItem> CONJURED_SLIME_SPAWN_EGG = ITEM.register("conjured_slime_spawn_egg", () -> new DeferredSpawnEggItem(DTEntityTypes.CONJURED_SLIME, 0xffceed, 0xff69f6, new Item.Properties()));
    public static final DeferredItem<DeferredSpawnEggItem> CORRUPTED_CAULDRON_SPAWN_EGG = ITEM.register("corrupted_cauldron_spawn_egg", () -> new DeferredSpawnEggItem(DTEntityTypes.CORRUPTED_CAULDRON, 0x2e2e2e, 0xff69f6, new Item.Properties()));
    public static final DeferredItem<SoulHarvester> SOUL_HARVESTER = ITEM.register("soul_harvester", () -> new SoulHarvester(new Item.Properties().stacksTo(1)));
    public static final DeferredItem<DeathcapMushroom> DEATHCAP_MUSHROOM = ITEM.register("deathcap_mushroom", () -> new DeathcapMushroom(new Item.Properties().stacksTo(1)));
    public static final DeferredItem<SoulHealer> SOUL_HEALER = ITEM.register("soul_healer", () -> new SoulHealer(new Item.Properties().stacksTo(1)));
    public static final DeferredItem<SoulKnife> SOUL_KNIFE = ITEM.register("soul_knife", () -> new SoulKnife(new Item.Properties()));
    public static final DeferredItem<CauldronHelmetItem> CAULDRON_HELMET = ITEM.register("cauldron_helmet", CauldronHelmetItem::new);
    public static final DeferredItem<ScatterCrossbowItem> SCATTER_CROSSBOW = ITEM.register("scatter_crossbow", () -> new ScatterCrossbowItem(new Item.Properties().stacksTo(1).durability(465).component(DataComponents.CHARGED_PROJECTILES, ChargedProjectiles.EMPTY)));

}
