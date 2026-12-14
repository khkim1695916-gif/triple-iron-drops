package com.example.tripleirondrops;

import com.example.tripleirondrops.loot.ModLootModifiers;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(TripleIronDrops.MOD_ID)
public class TripleIronDrops {
    public static final String MOD_ID = "triple_iron_drops";

    public TripleIronDrops() {
        ModLootModifiers.register(FMLJavaModLoadingContext.get().getModEventBus());
    }
}
