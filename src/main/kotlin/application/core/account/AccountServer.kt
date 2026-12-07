package application.core.account

import godot.annotation.Script
import godot.api.Node
import godot.core.Dictionary
import godot.global.GD

@Script
class AccountServer : Node() {
    companion object {
        val accounts: Dictionary<String, Account> = Dictionary()

        fun registerAccount(account: Account) {
            accounts[account.username] = account
        }

        fun isUserRegistered(username: String): Boolean {
            return accounts.has(username)
        }

        fun createAccount(signinInfo: Dictionary<String, String>) {
            val username: String = signinInfo["username"]!!
            val password: String = signinInfo["password"]!!
            val account: Account = Account(username, password)
            registerAccount(account)

            GD.print("Account created")
        }
    }
}