package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import pages.ConsultaRucPage;
import utils.ExcelUtils;

public class ConsultaRucTest {

    public static void main(String[] args) throws Exception {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://e-consultaruc.sunat.gob.pe/cl-ti-itmrconsruc/FrameCriterioBusquedaWeb.jsp");

        ConsultaRucPage sunat = new ConsultaRucPage(driver);
        ExcelUtils excel = new ExcelUtils("BaseDatos.xlsx");

        for (int i = 1; i <= excel.getRowCount(); i++) {

            String ruc = excel.getCell(i, 0);
            sunat.ingresarRuc(ruc);
            Thread.sleep(2000);

            if (sunat.existeRuc()) {
                excel.setCell(i, 1, "Si");
                excel.setCell(i, 2, sunat.getTipo());
                excel.setCell(i, 3, sunat.getNombre());
                excel.setCell(i, 4, sunat.getFecha());
                excel.setCell(i, 5, sunat.getEstado());
                excel.setCell(i, 6, sunat.getCondicion());
                excel.setCell(i, 7, sunat.getDomicilio());
                excel.setCell(i, 8, sunat.getActividad());
            } else {
                excel.setCell(i, 1, "No");
            }
        }

        driver.quit();
    }
}
