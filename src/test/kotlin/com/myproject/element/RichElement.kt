package com.myproject.element

import com.myproject.context.TestContext
import org.openqa.selenium.StaleElementReferenceException
import org.openqa.selenium.support.ui.ExpectedConditions
import org.openqa.selenium.support.ui.WebDriverWait
import java.time.Duration

/**
 * RichElement wraps a TestContext + LocatorBuilder -- it HOLDS them
 * (composition) rather than extending/inheriting from WebElement.
 *
 * WHY COMPOSITION INSTEAD OF INHERITANCE:
 * If RichElement inherited from WebElement, it would automatically
 * expose WebElement's raw, unguarded methods (like a plain .click()
 * with no wait). Composition means RichElement decides its own public
 * surface -- only safeClick(), safeSendKeys(), getTextSafely() exist
 * publicly. There is no way for a caller to reach the raw element and
 * accidentally bypass the built-in wait, because the raw element is
 * never exposed at all.
 *
 * Every method here follows the same shape: build the current locator,
 * WAIT for the right condition, THEN perform the raw Selenium action --
 * never the other way around.
 */
class RichElement(
    private val testContext: TestContext,
    private val locatorBuilder: LocatorBuilder,
    val name: String? = null
) {
    // Secondary constructor: lets callers pass a plain id string directly,
    // without manually wrapping it in a LocatorBuilder every time.
    constructor(testContext: TestContext, id: String, name: String? = null) :
        this(testContext, LocatorBuilder(id), name)

    private fun wait() = WebDriverWait(testContext.driver, Duration.ofSeconds(10))

    fun safeClick() {
        val element = wait().until(ExpectedConditions.elementToBeClickable(locatorBuilder.build()))
        element.click()
    }

    fun safeSendKeys(text: String) {
        val element = wait().until(ExpectedConditions.visibilityOfElementLocated(locatorBuilder.build()))
        element.clear()
        element.sendKeys(text)
    }

    fun getTextSafely(): String {
        return try {
            wait().until(ExpectedConditions.visibilityOfElementLocated(locatorBuilder.build())).text
        } catch (e: StaleElementReferenceException) {
            getTextSafely() // element changed mid-read; re-locate fresh and retry once
        }
    }
}
