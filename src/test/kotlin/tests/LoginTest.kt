package tests

import base.BaseTest
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Test
import pages.LoginPage

/**
 * Automates TC-01 (see TEST_CASES.md): login with valid credentials via the
 * drop-down menu.
 */
class LoginTest : BaseTest() {

    private val validUsername = "bod@example.com"
    private val validPassword = "10203040"

    @Test
    @DisplayName("TC-01: Login with valid credentials via drop-down menu")
    fun loginWithValidCredentials() {
        val loginPage = LoginPage(driver)

        loginPage.loginAs(validUsername, validPassword)

        // Back on the catalog screen (menu icon visible again) = login
        // actually went through, no error blocking us.
        assertThat(loginPage.isMenuIconVisible())
            .withFailMessage("Expected to be navigated away from the login screen after a successful login")
            .isTrue()
    }
}
/**
 * No option to check the currently logged-in user. Test stops after clicking on login.
 */