package pages

import io.appium.java_client.AppiumBy
import io.appium.java_client.android.AndroidDriver
import org.openqa.selenium.support.ui.ExpectedConditions
import org.openqa.selenium.support.ui.WebDriverWait
import java.time.Duration

/**
 * Product catalog/list screen.
 *
 * titleTV, priceTV, productIV all repeat once per card in the RecyclerView,
 * so findElements + index [0] is how I grab "the first product" reliably.
 */
class CatalogPage(private val driver: AndroidDriver) {

    private val productTitleHeader = AppiumBy.id("com.saucelabs.mydemoapp.android:id/productTV")
    private val productImages = AppiumBy.id("com.saucelabs.mydemoapp.android:id/productIV")
    private val productTitles = AppiumBy.id("com.saucelabs.mydemoapp.android:id/titleTV")
    private val productPrices = AppiumBy.id("com.saucelabs.mydemoapp.android:id/priceTV")

    private fun wait(timeoutSeconds: Long = 10): WebDriverWait =
        WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds))

    /** Are we actually on the catalog screen ("Products" header showing)? */
    fun isLoaded(): Boolean {
        return try {
            wait().until(ExpectedConditions.visibilityOfElementLocated(productTitleHeader))
            true
        } catch (e: Exception) {
            false
        }
    }

    fun getFirstProductName(): String =
        wait().until(ExpectedConditions.presenceOfAllElementsLocatedBy(productTitles))[0].text

    fun getFirstProductPrice(): String =
        wait().until(ExpectedConditions.presenceOfAllElementsLocatedBy(productPrices))[0].text

    /** Taps the first product to open its detail screen. */
    fun openFirstProduct() {
        wait().until(ExpectedConditions.presenceOfAllElementsLocatedBy(productImages))[0].click()
    }
}
