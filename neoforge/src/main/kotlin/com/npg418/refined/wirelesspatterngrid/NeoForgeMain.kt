package com.npg418.refined.wirelesspatterngrid

import com.npg418.refined.wirelesspatterngrid.config.NeoForgeConfigBuilder
import com.npg418.refined.wirelesspatterngrid.datagen.ModItemModelProvider
import com.npg418.refined.wirelesspatterngrid.datagen.ModLanguageProvider
import com.npg418.refined.wirelesspatterngrid.init.CONFIGS
import com.npg418.refined.wirelesspatterngrid.init.ITEM_MAP
import net.neoforged.bus.api.IEventBus
import net.neoforged.bus.api.SubscribeEvent
import net.neoforged.fml.ModContainer
import net.neoforged.fml.common.Mod
import net.neoforged.neoforge.data.event.GatherDataEvent
import net.neoforged.neoforge.registries.DeferredRegister


@Mod(RSWirelessPatternGrid.MODID)
class NeoForgeMain(eventBus: IEventBus, container: ModContainer) {
    companion object {
        val ITEMS: DeferredRegister.Items = DeferredRegister.createItems(RSWirelessPatternGrid.MODID)
    }

    init {
        RSWirelessPatternGrid.LOGGER.debug("Hello from Neoforge Mod!")

        eventBus.register(this)

        CONFIGS.forEach { NeoForgeConfigBuilder(it).register(container) }

        ITEM_MAP.forEach(ITEMS::register)
        ITEMS.register(eventBus)
    }

    @SubscribeEvent
    fun gatherData(event: GatherDataEvent) {
        val generator = event.generator
        val output = generator.packOutput
        val existingFileHelper = event.existingFileHelper

        generator.addProvider(
            event.includeClient(),
            ModItemModelProvider(output, existingFileHelper)
        )
        generator.addProvider(
            event.includeClient(),
            ModLanguageProvider(output)
        )
    }
}