package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ConsultaRucPage {

    WebDriver driver;

    By txtRuc = By.id("txtRuc");
    By btnBuscar = By.id("btnAceptar");

    By lblTipo = By.xpath("//td[text()='Tipo Contribuyente:']/following-sibling::td");
    By lblNombre = By.xpath("//td[text()='Nombre Comercial:']/following-sibling::td");
    By lblFecha = By.xpath("//td[text()='Fecha de Inscripción:']/following-sibling::td");
    By lblEstado = By.xpath("//td[text()='Estado del Contribuyente:']/following-sibling::td");
    By lblCondicion = By.xpath("//td[text()='Condición del Contribuyente:']/following-sibling::td");
    By lblDomicilio = By.xpath("//td[text()='Domicilio Fiscal:']/following-sibling::td");
    By lblActividad = By.xpath("//td[contains(text(),'Actividad')]//following-sibling::td");

    By msgNoExiste = By.xpath("//*[contains(text(),'no existe')]");

    public ConsultaRucPage(WebDriver driver) {
        this.driver = driver;
    }

    public void ingresarRuc(String ruc) {
        driver.findElement(txtRuc).clear();
        driver.findElement(txtRuc).sendKeys(ruc);
        driver.findElement(btnBuscar).click();
    }

    public boolean existeRuc() {
        return driver.findElements(msgNoExiste).isEmpty();
    }

    public String getTipo() { return driver.findElement(lblTipo).getText(); }
    public String getNombre() { return driver.findElement(lblNombre).getText(); }
    public String getFecha() { return driver.findElement(lblFecha).getText(); }
    public String getEstado() { return driver.findElement(lblEstado).getText(); }
    public String getCondicion() { return driver.findElement(lblCondicion).getText(); }
    public String getDomicilio() { return driver.findElement(lblDomicilio).getText(); }
    public String getActividad() { return driver.findElement(lblActividad).getText(); }
}
