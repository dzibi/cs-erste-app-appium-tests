package pages

import io.appium.java_client.AppiumBy
import io.appium.java_client.android.AndroidDriver
import org.openqa.selenium.support.ui.ExpectedConditions
import org.openqa.selenium.support.ui.WebDriverWait
import java.time.Duration

/**
 * Product detail screen — reached by tapping a product from the catalog.
 */
class ProductDetailPage(private val driver: AndroidDriver) {

    private val priceText = AppiumBy.id("com.saucelabs.mydemoapp.android:id/priceTV")
    private val addToCartButton = AppiumBy.id("com.saucelabs.mydemoapp.android:id/cartBt")
    private val quantityText = AppiumBy.id("com.saucelabs.mydemoapp.android:id/noTV")

    private fun wait(timeoutSeconds: Long = 10): WebDriverWait =
        WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds))

    fun getPrice(): String =
        wait().until(ExpectedConditions.visibilityOfElementLocated(priceText)).text

    fun getQuantity(): String =
        wait().until(ExpectedConditions.visibilityOfElementLocated(quantityText)).text

    /** Adds the product to cart with whatever options are currently selected. */
    fun tapAddToCart() {
        wait().until(ExpectedConditions.elementToBeClickable(addToCartButton)).click()
    }
}
