package application.core

import application.core.account.Account
import application.core.account.AccountServer
import application.ui.LoginPage
import application.ui.MainPage
import application.ui.SigninPage
import godot.annotation.Export
import godot.annotation.Script
import godot.api.Node
import godot.core.Dictionary
import godot.global.GD

@Script
public class Main() : Node() {

    @Export lateinit var mainPage: MainPage
    @Export lateinit var loginPage: LoginPage
    @Export lateinit var signinPage: SigninPage

    companion object {
        lateinit var instance: Main

        var logged: Account? = null

        fun queryLogin(loginInfo: Dictionary<String, String>) {
            val username: String = loginInfo["username"]!!
            val password: String = loginInfo["password"]!!

            if (username == "") {
                GD.print("Invalid username")
                return
            }

            if (password == "") {
                GD.print("Invalid password")
                return
            }

            if (!AccountServer.isUserRegistered(username)){
                GD.print("Account not exists")
                return
            }

            val account: Account = AccountServer.accounts[username]!!
            if (password != account.password){
                GD.print("password is wrong")
                return
            }

            logged = account
            instance.mainPage.open()
            instance.loginPage.close()
        }

        fun querySignin(signinInfo: Dictionary<String, String>) {
            val username: String = signinInfo["username"]!!
            val password: String = signinInfo["password"]!!
            val confirmpass: String = signinInfo["confirmpass"]!!

            if (username == "") {
                GD.print("Invalid username")
                return
            }

            if (password == "") {
                GD.print("Invalid password")
                return
            }

            if (password != confirmpass) {
                GD.print("passwords do not match")
                return
            }

            if (AccountServer.isUserRegistered(username)) {
                GD.print("username is already registered")
                return
            }

            AccountServer.createAccount(signinInfo)
        }
    }

    lateinit var accountServer: AccountServer

    override fun _ready() {
        instance = this
        init()
    }

    private fun init() {
        accountServer = AccountServer()
        addChild(accountServer)
    }
}
