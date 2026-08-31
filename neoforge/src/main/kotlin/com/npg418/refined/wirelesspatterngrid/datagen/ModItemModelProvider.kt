package com.npg418.refined.wirelesspatterngrid.datagen

import com.npg418.refined.wirelesspatterngrid.RSWirelessPatternGrid
import net.minecraft.data.PackOutput
import net.neoforged.neoforge.client.model.generators.ItemModelProvider
import net.neoforged.neoforge.common.data.ExistingFileHelper

class ModItemModelProvider(output: PackOutput, existingFileHelper: ExistingFileHelper) :
    ItemModelProvider(output, RSWirelessPatternGrid.MODID, existingFileHelper) {
    override fun registerModels() {
    }
}