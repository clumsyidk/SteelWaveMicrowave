package com.steelwave.microwave;

import net.fabricmc.api.ModInitializer;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.core.Registry;

public final class SteelWaveMicrowave implements ModInitializer {
    public static final String MOD_ID = "steelwave_microwave";

    public static final ResourceLocation MICROWAVE_ID = ResourceLocation.fromNamespaceAndPath(MOD_ID, "microwave");
    public static final ResourceKey<Block> MICROWAVE_KEY = ResourceKey.create(Registries.BLOCK, MICROWAVE_ID);
    public static final ResourceKey<net.minecraft.world.item.Item> MICROWAVE_ITEM_KEY = ResourceKey.create(Registries.ITEM, MICROWAVE_ID);

    public static final Block MICROWAVE = Registry.register(
            BuiltInRegistries.BLOCK,
            MICROWAVE_ID,
            new MicrowaveBlock(BlockBehaviour.Properties.of()
                    .setId(MICROWAVE_KEY)
                    .mapColor(MapColor.METAL)
                    .strength(3.5F, 6.0F)
                    .sound(SoundType.METAL)
                    .noOcclusion())
    );

    public static final Item MICROWAVE_ITEM = Registry.register(
            BuiltInRegistries.ITEM,
            MICROWAVE_ID,
            new BlockItem(MICROWAVE, new Item.Properties().setId(MICROWAVE_ITEM_KEY))
    );

    @Override
    public void onInitialize() {
        System.out.println("[SteelWave Microwave] Stainless steel systems online.");
    }
}
