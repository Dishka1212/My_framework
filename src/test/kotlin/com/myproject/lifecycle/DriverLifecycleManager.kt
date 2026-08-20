package com.myproject.lifecycle

import com.myproject.base.DriverFactory
import io.cucumber.java.Scenario
import org.slf4j.LoggerFactory

/**
 * Owns the WebDriver session's lifecycle: creates it before the
 * scenario runs, quits it after. This is the manager other managers
 * (Screenshot, Allure) implicitly depend on -- see TestHooks for how
 * ordering is handled so the driver isn't quit before they've used it.
 */
class DriverLifecycleManager : LifecycleManager() {

    override val logger = LoggerFactory.getLogger(DriverLifecycleManager::class.java)

    override fun beforeScenario(scenario: Scenario) {
        logger.info("Starting driver for scenario: ${scenario.name}")
        testContext.driver = DriverFactory.createDriver()
    }

    override fun afterScenario(scenario: Scenario) {
        logger.info("Quitting driver for scenario: ${scenario.name}")
        testContext.driver.quit()
    }
}
