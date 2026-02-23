package org.tanjim.colonel_test_mod

import net.fabricmc.api.ModInitializer
import org.tanjim.colonel_test_mod.CommanderCommands
class ColonelTestMod : ModInitializer {

    override fun onInitialize() {
        CommanderCommands.register()
    }
}
