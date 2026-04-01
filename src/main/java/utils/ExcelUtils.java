package utils;

import org.apache.poi.xssf.usermodel.*;

import java.io.FileInputStream;

/**
 
 * Excel Utility Class - Reads test data
 
 */
 
public class ExcelUtils {

    public static String getData(String filePath, int row, int col){

        String data = "";

        try {
 
            FileInputStream fis = new FileInputStream(filePath);
 
            XSSFWorkbook wb = new XSSFWorkbook(fis);
 
            XSSFSheet sheet = wb.getSheetAt(0);

            data = sheet.getRow(row).getCell(col).getStringCellValue();

            wb.close();
 
        } catch (Exception e){
 
            System.out.println("Error reading Excel: " + e.getMessage());
 
        }

        return data;
 
    }
 
}
 