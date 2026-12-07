package application.core.account

import godot.annotation.Script
import godot.api.Node

@Script
class Account(val username: String, val password: String) : Node() {

    var balance: Int = 0;
}