package com.example.tripleirondrops.loot;

import com.example.tripleirondrops.TripleIronDrops;
import com.mojang.serialization.Codec;
import net.minecraftforge.common.loot.IGlobalLootModifier;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class ModLootModifiers {
    private static final DeferredRegister<Codec<? extends IGlobalLootModifier>> SERIALIZERS =
            DeferredRegister.create(ForgeRegistries.Keys.GLOBAL_LOOT_MODIFIER_SERIALIZERS,
                    TripleIronDrops.MOD_ID);

    public static final RegistryObject<Codec<TripleIronLootModifier>> TRIPLE_IRON =
            SERIALIZERS.register("triple_iron", () -> TripleIronLootModifier.CODEC);

    private ModLootModifiers() {}

    public static void register(IEventBus modEventBus) {
        SERIALIZERS.register(modEventBus);
    }
}
