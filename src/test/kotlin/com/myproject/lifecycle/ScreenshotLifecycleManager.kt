package com.myproject.lifecycle

import io.cucumber.java.Scenario
import org.openqa.selenium.OutputType
import org.openqa.selenium.TakesScreenshot
import org.slf4j.LoggerFactory

/**
 * Reacts to a scenario finishing. Doesn't know or care what started
 * the driver -- it just knows that by the time afterScenario() runs,
 * testContext.driver should still be a live session (see TestHooks
 * for why ordering guarantees this).
 */
class ScreenshotLifecycleManager : LifecycleManager() {

    override val logger = LoggerFactory.getLogger(ScreenshotLifecycleManager::class.java)

    override fun afterScenario(scenario: Scenario) {
        if (scenario.isFailed) {
            logger.warn("Scenario failed, capturing screenshot: ${scenario.name}")
            val screenshot = (testContext.driver as TakesScreenshot).getScreenshotAs(OutputType.BYTES)
            scenario.attach(screenshot, "image/png", "failure-screenshot")
        }
    }
}
