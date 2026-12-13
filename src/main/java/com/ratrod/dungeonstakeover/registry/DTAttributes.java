package com.ratrod.dungeonstakeover.registry;

import com.ratrod.dungeonstakeover.DungeonsTakeover;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.RangedAttribute;
import net.nikdo53.neobackports.registry.DeferredHolder;
import net.nikdo53.neobackports.registry.DeferredRegisterTyped;

public class DTAttributes {
    public static final DeferredRegisterTyped<Attribute> ATTRIBUTE = DeferredRegisterTyped.create(BuiltInRegistries.ATTRIBUTE, DungeonsTakeover.MOD_ID);

    public static final DeferredHolder<Attribute, Attribute> SOUL_GATHERING = create("soul_gathering", 0.0);


    public static DeferredHolder<Attribute, Attribute> create(String name, double defaultValue) {
        return ATTRIBUTE.register(name, () -> new RangedAttribute(
                String.format("attribute.name.%s", name), defaultValue, 0, 1024
        ).setSyncable(true));
    }
}
