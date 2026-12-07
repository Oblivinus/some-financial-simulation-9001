package application.ui

import application.core.Main
import application.ui.components.Closeable
import godot.annotation.Export
import godot.annotation.Script
import godot.api.Control
import godot.api.InputEvent
import godot.api.Label

@Script
class MainPage : Control(), Closeable {

    @Export lateinit var greetingLabel: Label

    override fun _ready() {

    }

    override fun _unhandledInput(event: InputEvent) {

    }

    override fun open() {
        super.open()
        if (Main.logged == null) { return }

        greetingLabel.text = "Hello, ${Main.logged!!.username}"
    }
}
