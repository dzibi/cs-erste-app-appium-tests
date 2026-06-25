package pages

import io.appium.java_client.AppiumBy
import io.appium.java_client.android.AndroidDriver
import org.openqa.selenium.support.ui.ExpectedConditions
import org.openqa.selenium.support.ui.WebDriverWait
import java.time.Duration

/**
 * Cart screen.
 *
 * Heads up: `cartBt` is the resource-id for both "Add to cart" on the
 * product detail screen AND "Proceed To Checkout" here — different buttons,
 * app just reuses the id. Not a copy-paste mistake on my end.
 */
class CartPage(private val driver: AndroidDriver) {

    private val cartHeader = AppiumBy.id("com.saucelabs.mydemoapp.android:id/productTV")
    private val cartIcon = AppiumBy.id("com.saucelabs.mydemoapp.android:id/cartRL")
    private val itemTitles = AppiumBy.id("com.saucelabs.mydemoapp.android:id/titleTV")
    private val itemPrices = AppiumBy.id("com.saucelabs.mydemoapp.android:id/priceTV")
    private val itemQuantities = AppiumBy.id("com.saucelabs.mydemoapp.android:id/noTV")
    private val itemsCountSummary = AppiumBy.id("com.saucelabs.mydemoapp.android:id/itemsTV")
    private val totalPrice = AppiumBy.id("com.saucelabs.mydemoapp.android:id/totalPriceTV")
    private val noItemsTitle = AppiumBy.id("com.saucelabs.mydemoapp.android:id/noItemTitleTV")

    private fun wait(timeoutSeconds: Long = 10): WebDriverWait =
        WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds))

    /** Taps the cart icon, from wherever it's visible in the header. */
    fun openCart() {
        wait().until(ExpectedConditions.elementToBeClickable(cartIcon)).click()
    }

    fun isLoaded(): Boolean {
        return try {
            wait().until(ExpectedConditions.visibilityOfElementLocated(cartHeader))
            true
        } catch (e: Exception) {
            false
        }
    }

    fun isEmpty(): Boolean =
        driver.findElements(noItemsTitle).isNotEmpty()

    fun getLineItemCount(): Int =
        driver.findElements(itemTitles).size

    fun getFirstItemTitle(): String =
        wait().until(ExpectedConditions.presenceOfAllElementsLocatedBy(itemTitles))[0].text

    fun getFirstItemPrice(): String =
        wait().until(ExpectedConditions.presenceOfAllElementsLocatedBy(itemPrices))[0].text

    fun getFirstItemQuantity(): String =
        wait().until(ExpectedConditions.presenceOfAllElementsLocatedBy(itemQuantities))[0].text

    fun getItemsCountSummary(): String =
        wait().until(ExpectedConditions.visibilityOfElementLocated(itemsCountSummary)).text

    fun getTotalPrice(): String =
        wait().until(ExpectedConditions.visibilityOfElementLocated(totalPrice)).text
}
