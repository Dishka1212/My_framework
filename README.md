# My_Automation_framework — refactored

A Selenium + Kotlin + Cucumber automation framework, refactored to demonstrate
core OOP and framework-design principles for interview walkthroughs.

## What changed from the original version, and why

| Old | New | Principle demonstrated |
|---|---|---|
| `DriverManager` (object, global `ThreadLocal<WebDriver>`) | `DriverFactory` (object, stateless) + `TestContext.driver` (per-scenario) | Singleton vs. class: `DriverFactory` has no per-instance state (→ object); each scenario's driver is genuinely separate state (→ lives in a `class`, `TestContext`) |
| Raw `driver.findElement(By.id(...))` calls scattered in `LoginPage` | `RichElement` wrapping a `LocatorBuilder` | Composition over inheritance; "store the recipe, not the result" — immune to stale element references |
| No shared per-scenario state | `TestContext` (constructor-injected via PicoContainer) | Encapsulation + parallel-safety: every scenario gets its own isolated instance |
| No structured way to pass data between steps | `DataStorage` + `DataStorageType` enum | Enums prevent typo bugs; one flexible class instead of one class per data type (DRY) |
| `DriverHooks.kt` + `AllureHooks.kt` + `screenshotplugin.kt` (three separate, hardcoded hook mechanisms) | `LifecycleObserver` interface + `LifecycleManager` abstract class + 3 concrete managers + one `TestHooks` loop | Open/Closed Principle: adding a 4th concern means adding one class to a list, never editing the hook loop itself |

## Package structure

```
com.myproject.base         DriverFactory (object), ConfigReader (object)
com.myproject.context      TestContext (class — one per scenario)
com.myproject.element      LocatorBuilder, RichElement
com.myproject.storage      DataStorage, DataStorageType
com.myproject.lifecycle    LifecycleObserver (interface), LifecycleManager (abstract class),
                            DriverLifecycleManager, ScreenshotLifecycleManager, AllureLifecycleManager
com.myproject.pageobject   LoginPage
com.myproject.stepdefs     LoginStepDefs
hooks                      TestHooks (drives all LifecycleManagers)
runner                     RunnerTest (JUnit5 + Cucumber suite entry point)
```

## Before you run this

This was written and reviewed manually — no Kotlin compiler or Maven Central
access was available in the environment that generated it. **Open it in
IntelliJ and run a Gradle sync + build before treating it as working code.**
If anything fails to resolve, it's almost certainly a small import or
dependency-version mismatch, not a structural issue with the design.

## Interview talking points this repo supports

- Composition vs. inheritance → `RichElement`
- Singleton vs. class → `DriverFactory` vs. `TestContext`
- Enums preventing invalid state → `DataStorageType`
- Interfaces + Open/Closed Principle → `LifecycleObserver`/`LifecycleManager`
- Abstract classes (shared code + enforced per-subclass requirements) → `LifecycleManager.logger`
- Dependency injection in Cucumber → `TestContext` constructor-injected via PicoContainer
