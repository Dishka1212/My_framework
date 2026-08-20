package com.myproject.stepdefs

import com.myproject.context.TestContext
import com.myproject.pageobject.LoginPage
import com.myproject.storage.DataStorageType
import io.cucumber.java.en.Given
import io.cucumber.java.en.When
import io.cucumber.java.en.Then
import org.junit.jupiter.api.Assertions

/**
 * TestContext is constructor-injected by Cucumber's PicoContainer --
 * this is the SAME instance TestHooks used to start the driver, so the
 * driver is already alive by the time any step here runs.
 */
class LoginStepDefs(private val testContext: TestContext) {

    private val loginPage = LoginPage(testContext)

    @Given("the user is on the login page")
    fun goToLogin() {
        loginPage.navigateToLoginPage()
    }

    @When("the user logs in with username {string} and password {string}")
    fun doLogin(username: String, password: String) {
        loginPage.enterUsername(username)
        loginPage.enterPassword(password)
        loginPage.clickLogin()
        // Stored under a compiler-checked enum label -- a later step
        // (in this scenario, or a future one) can retrieve it reliably.
        testContext.dataStorage.addItem(DataStorageType.LOGGED_IN_USER, username)
    }

    @Then("the user should see the products page")
    fun verifyPage() {
        Assertions.assertTrue(loginPage.isOnProductsPage())
        val loggedInUser: String? = testContext.dataStorage.getItem(DataStorageType.LOGGED_IN_USER)
        Assertions.assertEquals("standard_user", loggedInUser)
    }
}
