package com.ratrod.dungeonstakeover.registry;

import com.ratrod.dungeonstakeover.DungeonsTakeover;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.RangedAttribute;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class DTAttributes {
    public static final DeferredRegister<Attribute> ATTRIBUTE = DeferredRegister.create(BuiltInRegistries.ATTRIBUTE, DungeonsTakeover.MOD_ID);

    public static final DeferredHolder<Attribute, Attribute> SOUL_GATHERING = create("soul_gathering", 0.0);


    public static DeferredHolder<Attribute, Attribute> create(String name, double defaultValue) {
        return ATTRIBUTE.register(name, () -> new RangedAttribute(
                String.format("attribute.name.%s", name), defaultValue, 0, 1024
        ).setSyncable(true));
    }
}
