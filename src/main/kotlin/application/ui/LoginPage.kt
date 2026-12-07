package application.ui

import application.core.Main
import application.ui.components.Closeable
import application.ui.components.PromptLabel
import godot.annotation.Export
import godot.annotation.Script
import godot.api.Button
import godot.api.Control
import godot.api.InputEvent
import godot.api.InputEventMouseButton
import godot.api.LineEdit
import godot.core.Dictionary
import godot.extension.connectLambda
import godot.global.GD

@Script
class LoginPage : Control(), Closeable {
	@Export lateinit var userField: LineEdit
	@Export lateinit var passField: LineEdit
	@Export lateinit var loginButton: Button
	@Export lateinit var signinPrompt: PromptLabel

	override fun _ready() {
		loginButton.pressed.connectLambda { onLoginClicked() }

		signinPrompt.metaClicked.connectLambda { meta ->
			if (meta.toString() == "click") {
				close()
				Main.instance.signinPage.open()
			}
		}
	}

	private fun getLoginInfo(): Dictionary<String, String> {
		val result: Dictionary<String, String> = Dictionary()

		result["username"] = userField.text
		result["password"] = passField.text

		return result
	}

	fun onLoginClicked() {
		//GD.print("Login")
		Main.queryLogin(getLoginInfo())
	}
}
