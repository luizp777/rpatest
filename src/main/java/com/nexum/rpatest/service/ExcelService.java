package com.nexum.rpatest.service;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Service;

import com.nexum.rpatest.domain.ProductResult;

@Service
public class ExcelService {
    public List<String> readProducts(String filePath) throws IOException {
        List<String> products = new ArrayList<>();
        try (FileInputStream fis = new FileInputStream(filePath);
             Workbook workbook = new XSSFWorkbook(fis)) {
            Sheet sheet = workbook.getSheetAt(0);
            for (Row row : sheet) {
                if (row.getRowNum() == 0) continue; // Pula cabeçalho
                Cell cell = row.getCell(0);
                if (cell != null) products.add(cell.getStringCellValue());
            }
        }
        return products;
    }

    public void writeResults(String filePath, String product, List<ProductResult> top3Results) throws IOException {
        try (FileInputStream fis = new FileInputStream(filePath);
             Workbook workbook = new XSSFWorkbook(fis)) {
            
            Sheet sheet = workbook.getSheetAt(0);
            
            Row headerRow = sheet.getRow(0);
            if (headerRow != null && headerRow.getCell(1) == null) {
                int colIdx = 1;
                for (int i = 1; i <= 3; i++) {
                    headerRow.createCell(colIdx++).setCellValue("Loja " + i);
                    headerRow.createCell(colIdx++).setCellValue("Anúncio " + i);
                    headerRow.createCell(colIdx++).setCellValue("Preço " + i);
                    headerRow.createCell(colIdx++).setCellValue("Link " + i);
                }
            }

            for (Row row : sheet) {
                Cell cell = row.getCell(0);
                if (cell != null && cell.getStringCellValue().equalsIgnoreCase(product)) {
                    
                    int currentColumn = 1;
                    
                    for (ProductResult result : top3Results) {
                        int ultimaLinha = sheet.getLastRowNum();
                        Row nexrowtRow = sheet.createRow(ultimaLinha + 1);

                        nexrowtRow.createCell(currentColumn++).setCellValue(result.source());
                        nexrowtRow.createCell(currentColumn++).setCellValue(result.adName());
                        nexrowtRow.createCell(currentColumn++).setCellValue(result.price());
                        nexrowtRow.createCell(currentColumn++).setCellValue(result.link());

                        currentColumn = 1;
                    }
                    break;
                }
            }
            
            try (FileOutputStream fos = new FileOutputStream(filePath)) {
                workbook.write(fos);
            }
        }
    }
}
