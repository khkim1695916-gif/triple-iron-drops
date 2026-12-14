package com.example.tripleirondrops.loot;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraftforge.common.loot.IGlobalLootModifier;
import net.minecraftforge.common.loot.LootModifier;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;

public final class TripleIronLootModifier extends LootModifier {
    private static final ResourceLocation IRON_ORE_TABLE =
            new ResourceLocation("minecraft", "blocks/iron_ore");
    private static final ResourceLocation DEEPSLATE_IRON_ORE_TABLE =
            new ResourceLocation("minecraft", "blocks/deepslate_iron_ore");

    public static final Codec<TripleIronLootModifier> CODEC =
            RecordCodecBuilder.create(instance ->
                    LootModifier.codecStart(instance).apply(instance, TripleIronLootModifier::new));

    public TripleIronLootModifier(LootItemCondition[] conditions) {
        super(conditions);
    }

    @Override
    protected ObjectArrayList<ItemStack> doApply(ObjectArrayList<ItemStack> generatedLoot,
                                                  LootContext context) {
        ResourceLocation tableId = context.getQueriedLootTableId();
        if (!IRON_ORE_TABLE.equals(tableId) && !DEEPSLATE_IRON_ORE_TABLE.equals(tableId)) {
            return generatedLoot;
        }

        // Vanilla computes Fortune first. Multiply its final raw-iron result by 3.
        // Silk Touch yields the ore block instead, so it is left untouched.
        for (ItemStack stack : generatedLoot) {
            if (stack.is(Items.RAW_IRON)) {
                stack.setCount(stack.getCount() * 3);
            }
        }
        return generatedLoot;
    }

    @Override
    public Codec<? extends IGlobalLootModifier> codec() {
        return CODEC;
    }
}
