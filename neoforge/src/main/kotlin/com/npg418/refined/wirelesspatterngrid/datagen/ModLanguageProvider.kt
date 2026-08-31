package com.npg418.refined.wirelesspatterngrid.datagen

import com.npg418.refined.wirelesspatterngrid.RSWirelessPatternGrid
import net.minecraft.data.PackOutput
import net.neoforged.neoforge.common.data.LanguageProvider

class ModLanguageProvider(output: PackOutput) : LanguageProvider(output, RSWirelessPatternGrid.MODID, "en_us") {
    override fun addTranslations() {
    }
}