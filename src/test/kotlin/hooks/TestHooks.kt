package hooks

import com.myproject.context.TestContext
import com.myproject.lifecycle.AllureLifecycleManager
import com.myproject.lifecycle.DriverLifecycleManager
import com.myproject.lifecycle.LifecycleManager
import com.myproject.lifecycle.ScreenshotLifecycleManager
import io.cucumber.java.After
import io.cucumber.java.Before
import io.cucumber.java.Scenario

/**
 * TestHooks doesn't know HOW each concern (driver, screenshots, Allure
 * reporting) does its job -- it just holds a list of LifecycleManagers
 * and calls beforeScenario/afterScenario on every one of them.
 *
 * WHY THIS REPLACES DriverHooks.kt + AllureHooks.kt:
 * The old version had one hardcoded @Before/@After hook class per
 * concern. Adding a 4th concern (say, video recording) previously meant
 * writing a whole new hook class from scratch. Now it means: write a
 * new LifecycleManager, and add ONE line to the list below. This loop
 * itself never changes -- Open/Closed Principle in action.
 *
 * TestContext is constructor-injected by Cucumber's PicoContainer, so
 * this class and every step definition class automatically share the
 * exact same TestContext instance for a given scenario.
 */
class TestHooks(private val testContext: TestContext) {

    private val managers: List<LifecycleManager> = listOf(
        DriverLifecycleManager(),      // must run first on setup: everything else needs a live driver
        ScreenshotLifecycleManager(),
        AllureLifecycleManager()
    ).onEach { it.attach(testContext) }

    @Before
    fun beforeScenario(scenario: Scenario) {
        managers.forEach { it.beforeScenario(scenario) }
    }

    @After
    fun afterScenario(scenario: Scenario) {
        // Reversed on teardown: Screenshot/Allure need the driver still
        // alive to do their work, so DriverLifecycleManager must quit LAST.
        managers.reversed().forEach { it.afterScenario(scenario) }
    }
}
