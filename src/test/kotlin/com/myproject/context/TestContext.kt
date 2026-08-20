package com.myproject.context

import com.myproject.storage.DataStorage
import org.openqa.selenium.WebDriver

/**
 * TestContext holds everything that belongs to ONE scenario's run:
 * the WebDriver session, and a DataStorage bucket for passing data
 * between step definitions.
 *
 * WHY A CLASS, NOT AN OBJECT (SINGLETON):
 * Every scenario -- even ones running in parallel on different threads --
 * needs its OWN independent driver and its OWN independent data. If this
 * were an `object`, every scenario would share the same driver and the
 * same stored data, which would break instantly under parallel execution.
 *
 * Cucumber creates a fresh instance of this class for every scenario via
 * PicoContainer dependency injection (see build.gradle.kts) -- any step
 * definition class or hook class that takes a TestContext in its
 * constructor automatically receives the SAME instance for that one
 * scenario, and a different instance for every other scenario.
 */
class TestContext {
    lateinit var driver: WebDriver
    val dataStorage = DataStorage()
}
