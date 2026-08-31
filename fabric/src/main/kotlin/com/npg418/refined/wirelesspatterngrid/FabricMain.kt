package com.npg418.refined.wirelesspatterngrid

import com.npg418.refined.wirelesspatterngrid.config.FabricConfigBuilder
import com.npg418.refined.wirelesspatterngrid.init.CONFIGS
import com.npg418.refined.wirelesspatterngrid.init.ITEM_MAP
import net.fabricmc.api.ModInitializer
import net.minecraft.core.Registry
import net.minecraft.core.registries.BuiltInRegistries
import net.minecraft.resources.ResourceLocation

class FabricMain : ModInitializer {
    override fun onInitialize() {
        RSWirelessPatternGrid.LOGGER.debug("Hello from Fabric Mod!")

        CONFIGS.forEach { FabricConfigBuilder(it).register(RSWirelessPatternGrid.MODID) }

        ITEM_MAP.forEach { (name, item) ->
            Registry.register(
                BuiltInRegistries.ITEM,
                ResourceLocation.fromNamespaceAndPath(RSWirelessPatternGrid.MODID, name),
                item.get()
            )
        }
    }
}