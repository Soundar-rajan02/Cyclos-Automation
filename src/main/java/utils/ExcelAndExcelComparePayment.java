package utils;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.*;
import java.util.HashMap;
import java.util.Map;

public class ExcelAndExcelComparePayment {

    public static void writeData(String filePath, Map<String, String> data) {
        Workbook workbook = new XSSFWorkbook();
        Sheet sheet = workbook.createSheet("ExcelAndExcelComparePayment");

        int rowNum = 0;
        for (Map.Entry<String, String> entry : data.entrySet()) {
            Row row = sheet.createRow(rowNum++);
            row.createCell(0).setCellValue(entry.getKey());
            row.createCell(1).setCellValue(entry.getValue());
        }

        try (FileOutputStream fos = new FileOutputStream(filePath)) {
            workbook.write(fos);
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            try { workbook.close(); } catch (IOException ignored) {}
        }
    }

    public static Map<String, String> readData(String fileName) throws Exception {
        Map<String, String> data = new HashMap<>();
        String filePath = "src/test/resources/" + fileName;

        try (FileInputStream fis = new FileInputStream(new File(filePath));
             Workbook workbook = new XSSFWorkbook(fis)) {

            Sheet sheet = workbook.getSheetAt(0);
            for (Row row : sheet) {
                Cell keyCell = row.getCell(0);
                Cell valueCell = row.getCell(1);
                if (keyCell != null && valueCell != null) {
                    data.put(keyCell.getStringCellValue(), valueCell.getStringCellValue());
                }
            }
        }
        return data;
    }

    public static boolean compare(Map<String, String> actual, Map<String, String> expected) {
        return actual.equals(expected);
    }
}
