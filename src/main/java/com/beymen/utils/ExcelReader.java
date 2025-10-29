package com.beymen.utils;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

/**
 * Excel dosyalarını okumak için utility sınıfı
 */
public class ExcelReader {
    
    private static final String EXCEL_FILE_PATH = "src/test/resources/test-data.xlsx";
    
    /**
     * Excel dosyasından belirtilen hücre değerini okur
     * @param rowIndex Satır indeksi (0 tabanlı)
     * @param columnIndex Sütun indeksi (0 tabanlı)
     * @return Hücre değeri
     */
    public static String readCellValue(int rowIndex, int columnIndex) {
        try (FileInputStream fis = new FileInputStream(EXCEL_FILE_PATH);
             Workbook workbook = new XSSFWorkbook(fis)) {
            
            Sheet sheet = workbook.getSheetAt(0);
            Row row = sheet.getRow(rowIndex);
            
            if (row != null) {
                Cell cell = row.getCell(columnIndex);
                if (cell != null) {
                    return cell.getStringCellValue();
                }
            }
            
        } catch (IOException e) {
            System.err.println("Excel dosyası okunurken hata oluştu: " + e.getMessage());
        }
        
        return "";
    }
    
    /**
     * Test verilerini içeren Excel dosyasını oluşturur
     */
    public static void createTestDataFile() {
        try (Workbook workbook = new XSSFWorkbook()) {
            Sheet sheet = workbook.createSheet("Test Data");
            
            // İlk satır oluştur
            Row row = sheet.createRow(0);
            
            // A1 hücresine "şort" yaz
            Cell cellA1 = row.createCell(0);
            cellA1.setCellValue("şort");
            
            // B1 hücresine "gömlek" yaz
            Cell cellB1 = row.createCell(1);
            cellB1.setCellValue("gömlek");
            
            // Dosyayı kaydet
            try (FileOutputStream fos = new FileOutputStream(EXCEL_FILE_PATH)) {
                workbook.write(fos);
            }
            
        } catch (IOException e) {
            System.err.println("Excel dosyası oluşturulurken hata oluştu: " + e.getMessage());
        }
    }
}
