package tests

import base.BaseTest
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Test
import pages.CartPage
import pages.CatalogPage
import pages.LoginPage
import pages.ProductDetailPage

/**
 * Automates TC-02 (see TEST_CASES.md): add a single item to the cart with
 * default selection (colour and size for example).
 *
 * This test logs in for itself, rather than depending on
 * LoginTest having run first, so it remains isolated and can run standalone
 * or in any order (see TEST_SCENARIOS.md, "Automation Coverage").
 * In case it would be run in sequence without clearing out Appium/Emulator, t would need to be altered.
 */
class AddToCartTest : BaseTest() {

    private val validUsername = "bod@example.com"
    private val validPassword = "10203040"

    @BeforeEach
    fun loginBeforeEachTest() {
        LoginPage(driver).loginAs(validUsername, validPassword)
    }

    @Test
    @DisplayName("TC-02: Add a single item to the cart with default options")
    fun addSingleItemWithDefaults() {
        val catalogPage = CatalogPage(driver)
        val productDetailPage = ProductDetailPage(driver)
        val cartPage = CartPage(driver)

        assertThat(catalogPage.isLoaded())
            .withFailMessage("Expected to land on the product catalog after login")
            .isTrue()

        val expectedName = catalogPage.getFirstProductName()
        val expectedPrice = catalogPage.getFirstProductPrice()

        catalogPage.openFirstProduct()

        // Price on detail screen should match what the catalog listed.
        assertThat(productDetailPage.getPrice()).isEqualTo(expectedPrice)

        // Default color/quantity, just hit add to cart.
        productDetailPage.tapAddToCart()

        cartPage.openCart()

        assertThat(cartPage.isLoaded())
            .withFailMessage("Expected to land on the cart screen")
            .isTrue()
        assertThat(cartPage.getLineItemCount())
            .withFailMessage("Expected exactly one line item in the cart")
            .isEqualTo(1)
        assertThat(cartPage.getFirstItemTitle()).isEqualTo(expectedName)
        assertThat(cartPage.getFirstItemPrice()).isEqualTo(expectedPrice)
        assertThat(cartPage.getFirstItemQuantity()).isEqualTo("1")
        assertThat(cartPage.getItemsCountSummary()).isEqualTo("1 Items")
        assertThat(cartPage.getTotalPrice()).isEqualTo(expectedPrice)
    }
}
