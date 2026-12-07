package application.ui

import application.core.Main
import application.ui.components.Closeable
import godot.annotation.Export
import godot.annotation.Script
import godot.api.Button
import godot.api.Control
import godot.api.LineEdit
import godot.api.RichTextLabel
import godot.core.Dictionary
import godot.extension.connectLambda

@Script
class SigninPage : Control(), Closeable {
    @Export lateinit var userField: LineEdit
    @Export lateinit var passField: LineEdit
    @Export lateinit var confirmpassField: LineEdit

    @Export lateinit var loginPrompt: RichTextLabel
    @Export lateinit var  signinButton: Button

    override fun _ready() {
        signinButton.pressed.connectLambda { onSignInClicked() }

        loginPrompt.metaClicked.connectLambda { meta ->
            if (meta.toString() == "click") {
                close()
                Main.instance.loginPage.open()
            }
        }
    }

    fun getSigninInfo(): Dictionary<String, String> {
        val result: Dictionary<String, String> = Dictionary()
        result["username"] = userField.text
        result["password"] = passField.text
        result["confirmpass"] = confirmpassField.text

        return result
    }

    fun onSignInClicked() {
        Main.querySignin(getSigninInfo())
    }
}
