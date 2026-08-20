package com.myproject.pageobject

import com.myproject.base.ConfigReader
import com.myproject.context.TestContext
import com.myproject.element.RichElement

/**
 * Page objects expose ACTIONS ("enterUsername"), never raw locators or
 * WebElements. Every field is a RichElement, so waiting/staleness
 * handling is automatic and never repeated here.
 */
class LoginPage(private val testContext: TestContext) {

    private val usernameField = RichElement(testContext, "user-name", name = "Username field")
    private val passwordField = RichElement(testContext, "password", name = "Password field")
    private val loginButton = RichElement(testContext, "login-button", name = "Login button")

    fun navigateToLoginPage() {
        testContext.driver.get(ConfigReader.getBaseUrl())
    }

    fun enterUsername(username: String) = usernameField.safeSendKeys(username)

    fun enterPassword(password: String) = passwordField.safeSendKeys(password)

    fun clickLogin() = loginButton.safeClick()

    fun isOnProductsPage(): Boolean = testContext.driver.currentUrl.contains("inventory")
}
