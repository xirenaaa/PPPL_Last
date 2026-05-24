package com.automation.steps;

import com.automation.context.ScenarioContext;
import com.automation.pages.LoginPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class LoginSteps {

    private final ScenarioContext context;
    private LoginPage loginPage;

    public LoginSteps(ScenarioContext context) {
        this.context = context;
    }

    @Given("Pengguna membuka halaman login")
    public void pengguna_membuka_halaman_login() {
        loginPage = new LoginPage(context.getDriver(), context.getWait());
        loginPage.open();
    }

    @When("Pengguna memasukkan username {string} dan password {string}")
    public void pengguna_memasukkan_username_dan_password(String username, String password) {
        loginPage.enterUsername(username);
        loginPage.enterPassword(password);
    }

    @And("Pengguna menekan tombol login")
    public void pengguna_menekan_tombol_login() {
        loginPage.clickLoginButton();
    }

    @Then("Pengguna seharusnya diarahkan ke halaman Products")
    public void pengguna_seharusnya_diarahkan_ke_halaman_products() {
        assertTrue(
                loginPage.isOnProductsPage(),
                "Pengguna seharusnya diarahkan ke halaman Products setelah login berhasil"
        );
    }

    @Then("Pengguna seharusnya melihat pesan error yang mengandung {string}")
    public void pengguna_seharusnya_melihat_pesan_error(String expectedErrorText) {
        String actualErrorMessage = loginPage.getErrorMessage();
        assertTrue(
                actualErrorMessage.contains(expectedErrorText),
                String.format(
                        "Pesan error yang diharapkan mengandung '%s', tetapi yang muncul adalah: '%s'",
                        expectedErrorText,
                        actualErrorMessage
                )
        );
    }
}
