package base

import io.appium.java_client.android.AndroidDriver
import io.appium.java_client.android.options.UiAutomator2Options
import org.junit.jupiter.api.AfterEach
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.TestInfo
import org.openqa.selenium.OutputType
import java.io.File
import java.net.URL
import java.nio.file.Paths

/**
 * Shared setup/teardown for all test classes.
 *
 * Starts a fresh Appium session before each test and quits it after, so
 * tests don't bleed state into each other.
 *
 * Needs:
 *  - Appium server running locally on the default port (4723)
 *  - an emulator/device already up and visible to `adb devices`
 *  - the demo app APK sitting at the path in [APP_PATH]
 */
abstract class BaseTest {

    protected lateinit var driver: AndroidDriver

    companion object {
        // Drop the APK here (see README) before running anything.
        private val APP_PATH = Paths.get("apps", "my-demo-app.apk")
            .toAbsolutePath()
            .toString()

        private const val APPIUM_SERVER_URL = "http://127.0.0.1:4723"
    }

    @BeforeEach
    fun setUp() {
        val options = UiAutomator2Options()
            .setPlatformName("Android")
            .setAutomationName("UiAutomator2")
            .setApp(APP_PATH)
            .setAppPackage("com.saucelabs.mydemoapp.android")
            .setAppActivity("com.saucelabs.mydemoapp.android.view.activities.SplashActivity")
            .setNoReset(false) // fresh state every test, for isolation
            .setNewCommandTimeout(java.time.Duration.ofSeconds(120))

        driver = AndroidDriver(URL(APPIUM_SERVER_URL), options)
    }

    @AfterEach
    fun tearDown(testInfo: TestInfo) {
        if (this::driver.isInitialized) {
            // Grab a screenshot before quitting if something failed, so I
            // can see what the screen actually looked like instead of just
            // guessing from the stack trace. Lands in build/test-failures/.
            try {
                val screenshotDir = File("build/test-failures")
                screenshotDir.mkdirs()
                val screenshotFile = driver.getScreenshotAs(OutputType.FILE)
                val target = File(screenshotDir, "${testInfo.displayName.replace(" ", "_")}.png")
                screenshotFile.copyTo(target, overwrite = true)
                println("Saved screenshot to: ${target.absolutePath}")
            } catch (e: Exception) {
                println("Could not save screenshot: ${e.message}")
            }
            driver.quit()
        }
    }
}
