package pages

import io.appium.java_client.AppiumBy
import io.appium.java_client.android.AndroidDriver
import org.openqa.selenium.support.ui.ExpectedConditions
import org.openqa.selenium.support.ui.WebDriverWait
import java.time.Duration

/**
 * Login screen.
 *
 * Locators pulled from the running app via Appium Inspector (My Demo App
 * Android, v2.2.0).
 */
class LoginPage(private val driver: AndroidDriver) {

    private val menuIcon = AppiumBy.id("com.saucelabs.mydemoapp.android:id/menuIV")

    // Had to scroll the drawer to actually see "Log In" — a plain find
    // wasn't enough, so this scrolls the drawer until it's visible/clickable.
    private val loginMenuItem = AppiumBy.androidUIAutomator(
        "new UiScrollable(new UiSelector().scrollable(true))" +
            ".scrollIntoView(new UiSelector().description(\"Login Menu Item\"))"
    )
    private val usernameField = AppiumBy.id("com.saucelabs.mydemoapp.android:id/nameET")
    private val passwordField = AppiumBy.id("com.saucelabs.mydemoapp.android:id/passwordET")
    private val loginButton = AppiumBy.id("com.saucelabs.mydemoapp.android:id/loginBtn")

    private fun wait(timeoutSeconds: Long = 10): WebDriverWait =
        WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds))

    /** Opens the drawer and taps Login. */
    fun openLoginScreenFromDrawer() {
        wait().until(ExpectedConditions.elementToBeClickable(menuIcon)).click()
        wait().until(ExpectedConditions.elementToBeClickable(loginMenuItem)).click()
    }

    fun enterUsername(username: String) {
        wait().until(ExpectedConditions.visibilityOfElementLocated(usernameField)).sendKeys(username)
    }

    fun enterPassword(password: String) {
        wait().until(ExpectedConditions.visibilityOfElementLocated(passwordField)).sendKeys(password)
    }

    fun tapLogin() {
        wait().until(ExpectedConditions.elementToBeClickable(loginButton)).click()
    }

    /** Full login flow in one call. */
    fun loginAs(username: String, password: String) {
        openLoginScreenFromDrawer()
        enterUsername(username)
        enterPassword(password)
        tapLogin()
    }

    /** Menu icon showing again = we're back on the catalog screen, post-login. */
    fun isMenuIconVisible(): Boolean =
        driver.findElements(menuIcon).isNotEmpty()
}
