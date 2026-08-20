package com.myproject.lifecycle

import io.cucumber.java.Scenario
import io.qameta.allure.Allure
import org.slf4j.LoggerFactory

/**
 * Attaches a plain-text scenario summary to the Allure report.
 * Doesn't touch the driver at all -- a good example of a manager whose
 * afterScenario() work has zero dependency on driver lifecycle order.
 */
class AllureLifecycleManager : LifecycleManager() {

    override val logger = LoggerFactory.getLogger(AllureLifecycleManager::class.java)

    override fun afterScenario(scenario: Scenario) {
        Allure.addAttachment(
            "Scenario Log",
            "text/plain",
            "Scenario: ${scenario.name} | Status: ${scenario.status}",
            ".txt"
        )
    }
}
