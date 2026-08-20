package com.myproject.lifecycle

import com.myproject.context.TestContext
import org.slf4j.Logger

/**
 * LifecycleManager is a partial implementation of LifecycleObserver.
 * It supplies the ONE piece of real, shared, working code every concrete
 * manager needs (holding a reference to the scenario's TestContext),
 * while leaving each subclass to supply its own `logger` (so log lines
 * are traceable back to exactly which manager produced them) and its
 * own beforeScenario/afterScenario behavior.
 *
 * `abstract val logger` forces every subclass to supply a logger --
 * the compiler won't allow a subclass to compile without one. This
 * class's OWN code (and any future shared logic added here) can safely
 * call `logger.info(...)` without knowing which concrete logger it is.
 */
abstract class LifecycleManager : LifecycleObserver {

    abstract val logger: Logger

    lateinit var testContext: TestContext

    fun attach(testContext: TestContext) {
        this.testContext = testContext
    }
}
