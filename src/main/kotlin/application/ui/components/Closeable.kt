package application.ui.components

import godot.api.Control

interface Closeable {
    fun open() {
        if (this is Control) {
            this.visible = true
        }
    }

    fun close() {
        if (this is Control) {
            this.visible = false
        }
    }
}