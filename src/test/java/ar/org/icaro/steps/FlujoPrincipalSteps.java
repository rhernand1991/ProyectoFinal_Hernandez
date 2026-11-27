package ar.org.icaro.steps;

import ar.org.icaro.pages.LoginPage;
import ar.org.icaro.pages.DashboardPage;
import ar.org.icaro.pages.PIMPage;
import ar.org.icaro.runner.Hooks;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import org.testng.Assert;

public class FlujoPrincipalSteps {

    private LoginPage loginPage;
    private DashboardPage dashboardPage;
    private PIMPage pimPage;

    @Given("el usuario se encuentra en la pagina de login")
    public void elUsuarioSeEncuentraEnLaPaginaDeLogin() {
        loginPage = new LoginPage(Hooks.driver);
        dashboardPage = new DashboardPage(Hooks.driver);
        pimPage = new PIMPage(Hooks.driver);

        loginPage.goTo();
    }

    @When("el usuario ingresa credenciales {string} y {string}")
    public void elUsuarioIngresaCredenciales(String username, String password) {
        loginPage.loginAs(username, password);
    }

    @Then("el usuario visualiza el dashboard")
    public void elUsuarioVisualizaElDashboard() {
        Assert.assertTrue(dashboardPage.isOnDashboard());
    }

    @When("el usuario navega a la seccion PIM")
    public void elUsuarioNavegaALaSeccionPIM() {
        dashboardPage.goToPIM();
    }

    @When("el usuario busca al empleado {string}")
    public void elUsuarioBuscaAlEmpleado(String name) {
        pimPage.searchEmployeeByName(name);
    }
    @Then("el usuario visualiza los resultados de la busqueda")
    public void elUsuarioVisualizaLosResultadosDeLaBusqueda() {
        Assert.assertTrue(pimPage.hasResults());
    }

    @When("el usuario cierra sesion")
    public void elUsuarioCierraSesion() {
        dashboardPage.logout();
    }

    @Then("el usuario visualiza la pagina de login")
    public void elUsuarioVisualizaLaPaginaDeLogin() {
        Assert.assertTrue(loginPage.isOnLoginPage());
    }
}
