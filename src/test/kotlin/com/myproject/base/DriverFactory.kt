package com.myproject.base

import io.github.bonigarcia.wdm.WebDriverManager
import org.openqa.selenium.WebDriver
import org.openqa.selenium.chrome.ChromeDriver
import org.openqa.selenium.chrome.ChromeOptions
import org.openqa.selenium.firefox.FirefoxDriver
import org.openqa.selenium.firefox.FirefoxOptions
import java.time.Duration

/**
 * DriverFactory's only job: build a correctly-configured WebDriver and
 * hand it back. Each call returns a brand new, independent driver.
 *
 * WHY THIS IS AN `object` (SINGLETON), NOT A `class`:
 * There is nothing about "one DriverFactory" that would ever differ
 * from "another DriverFactory" -- it holds no per-instance data, only
 * behavior. Compare this to TestContext, which genuinely needs a
 * separate instance per scenario. When a class has no meaningful
 * per-instance state, making it a singleton avoids pointless repeated
 * instantiation of something that would behave identically every time.
 *
 * Note: implicit wait is intentionally set to ZERO. This framework
 * relies exclusively on RichElement's explicit waits -- mixing implicit
 * and explicit waits is a known source of unpredictable timeouts.
 */
object DriverFactory {

    fun createDriver(): WebDriver {
        val browser = ConfigReader.getProperty("BROWSER").lowercase()
        val headless = ConfigReader.getProperty("HEADLESS").toBoolean()

        val driver: WebDriver = when (browser) {
            "chrome" -> {
                WebDriverManager.chromedriver().setup()
                val options = ChromeOptions()
                if (headless) options.addArguments("--headless=new")
                ChromeDriver(options)
            }
            "firefox" -> {
                WebDriverManager.firefoxdriver().setup()
                val options = FirefoxOptions()
                if (headless) options.addArguments("-headless")
                FirefoxDriver(options)
            }
            else -> throw IllegalArgumentException("Unsupported browser: $browser")
        }

        driver.manage().timeouts().implicitlyWait(Duration.ZERO)
        driver.manage().window().maximize()
        return driver
    }
}
