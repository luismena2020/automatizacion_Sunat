package utils;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.*;

public class ExcelUtils {

    private Workbook workbook;
    private Sheet sheet;
    private String path;

    public ExcelUtils(String path) throws Exception {
        this.path = path;
        FileInputStream fis = new FileInputStream(path);
        workbook = new XSSFWorkbook(fis);
        sheet = workbook.getSheetAt(0);
    }

    public int getRowCount() {
        return sheet.getLastRowNum();
    }

    public String getCell(int row, int col) {
        return sheet.getRow(row).getCell(col).getStringCellValue();
    }

    public void setCell(int row, int col, String value) throws Exception {
        sheet.getRow(row).createCell(col).setCellValue(value);
        FileOutputStream fos = new FileOutputStream(path);
        workbook.write(fos);
        fos.close();
    }
}
