package saucedemo.steps;

import saucedemo.pages.LoginPage;
import utils.DriverManager;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import static org.assertj.core.api.Assertions.assertThat;

public class LoginSteps {

    LoginPage loginPage = new LoginPage();

    @Given("el usuario abre la pagina de login")
    public void abrirPagina() {

        loginPage.openPage();
    }

    @When("el usuario ingresa credenciales validas")
    public void login() {

        loginPage.login(
                "standard_user",
                "secret_sauce"
        );
    }

    @Then("el usuario debe ver el inventario")
    public void validarLogin() {

        String url = DriverManager
                .getDriver()
                .getCurrentUrl();

        assertThat(url).contains("inventory");
    }
}