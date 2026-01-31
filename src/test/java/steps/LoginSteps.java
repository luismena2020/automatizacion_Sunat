package steps;

import io.cucumber.java.en.*;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import pages.LoginPage;
import utils.DriverFactory;

public class LoginSteps {

    WebDriver driver = DriverFactory.getDriver();
    LoginPage loginPage = new LoginPage(driver);

    @Given("el usuario navega a la página de login")
    public void navegarLogin() {
        loginPage.openLoginPage();
    }

    @When("ingresa el usuario {string} y la contraseña {string}")
    public void ingresarCredenciales(String user, String pass) {
        loginPage.enterUsername(user);
        loginPage.enterPassword(pass);
    }

    @And("presiona el botón Login")
    public void clickLogin() {
        loginPage.clickLogin();
    }

    @Then("el sistema muestra el Dashboard")
    public void validarDashboard() {
        Assert.assertTrue(loginPage.isDashboardDisplayed());
    }
}
