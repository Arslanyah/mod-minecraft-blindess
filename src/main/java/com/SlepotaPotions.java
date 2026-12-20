
package com.example;

import net.fabricmc.fabric.api.registry.FabricBrewingRecipeRegistryBuilder;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.alchemy.Potion;
import net.minecraft.world.item.alchemy.Potions;

public class SlepotaPotions {

    // Обычное зелье: 10 секунд
    public static final Holder<Potion> SLEPOTA =
            Registry.registerForHolder(
                    BuiltInRegistries.POTION,
                    ExampleMod.id("slepota"),
                    new Potion(
                            "slepota",
                            new MobEffectInstance(
                                    MobEffects.BLINDNESS,
                                    200,
                                    0
                            )
                    )
            );

    // Улучшенное зелье: 15 секунд
    public static final Holder<Potion> SLEPOTA_LONG =
            Registry.registerForHolder(
                    BuiltInRegistries.POTION,
                    ExampleMod.id("long_slepota"),
                    new Potion(
                            "long_slepota",
                            new MobEffectInstance(
                                    MobEffects.BLINDNESS,
                                    300,
                                    0
                            )
                    )
            );

    public static void register() {

        FabricBrewingRecipeRegistryBuilder.BUILD.register(builder -> {

            // Мутное зелье + жареный лосось
            builder.registerPotionRecipe(
                    Potions.AWKWARD,
                    Ingredient.of(Items.COOKED_SALMON),
                    SLEPOTA
            );

            // Slepota + редстоун
            builder.registerPotionRecipe(
                    SLEPOTA,
                    Ingredient.of(Items.REDSTONE),
                    SLEPOTA_LONG
            );

            // Обычное зелье + порох = взрывное
            builder.registerItemRecipe(
                    Items.POTION,
                    Ingredient.of(Items.GUNPOWDER),
                    Items.SPLASH_POTION
            );
        });

        ExampleMod.LOGGER.info("Slepota potions registered!");
    }
}
