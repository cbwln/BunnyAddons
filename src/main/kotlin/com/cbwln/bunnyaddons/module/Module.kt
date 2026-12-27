package com.cbwln.bunnyaddons.module

abstract class Module(val name: String) {
    var enabled: Boolean = false

    fun toggle() {
        enabled = !enabled
    }
}
