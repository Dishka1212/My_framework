package com.myproject.lifecycle

import io.cucumber.java.Scenario

/**
 * LifecycleObserver defines the "moments" in a scenario's run that
 * other classes might want to react to -- before/after a scenario --
 * without needing to know who's actually driving the test run.
 *
 * Every method has a default empty body ({}), so an implementer only
 * needs to override the moments it actually cares about. Without this,
 * every implementing class would be forced to write out all methods
 * even if it only uses one of them.
 */
interface LifecycleObserver {
    fun beforeScenario(scenario: Scenario) {}
    fun afterScenario(scenario: Scenario) {}
}
