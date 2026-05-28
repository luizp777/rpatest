package com.nexum.rpatest;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.nexum.rpatest.domain.ExecutionLog;
import com.nexum.rpatest.domain.ProductResult;
import com.nexum.rpatest.repository.ExecutionLogRepository;
import com.nexum.rpatest.service.ExcelService;
import com.nexum.rpatest.service.ScraperService;

@Component
public class RpaOrchestrator implements CommandLineRunner {

    @Autowired
    private ExcelService excelService;
    @Autowired
    private ScraperService scraperService;
    @Autowired
    private ExecutionLogRepository logRepository;

    @Override
    public void run(String... args) throws Exception {
        String filePath = "produtos.xlsx";

        System.out.println("=== INICIANDO PROCESSO RPA NEXUM ===");

        List<String> products = excelService.readProducts(filePath);

        for (String product : products) {
            System.out.println("Processando produto: " + product);
            ExecutionLog dbLog = new ExecutionLog();
            dbLog.setProductName(product);
            dbLog.setExecutionTime(LocalDateTime.now());

            try {
                List<ProductResult> top3Results = scraperService.getTop3LowestPrices(product);
                excelService.writeResults(filePath, product, top3Results);

                StringBuilder detalhesLog = new StringBuilder("Top 3 Encontrados:\n");
                for (int i = 0; i < top3Results.size(); i++) {
                    ProductResult res = top3Results.get(i);
                    detalhesLog.append(i + 1).append("º - ")
                            .append(res.adName()).append(" | R$ ").append(res.price())
                            .append(" | Fonte: ").append(res.source())
                            .append(" | Link: ").append(res.link()).append("\n");
                }

                dbLog.setStatus("SUCESSO");
                dbLog.setDetails(detalhesLog.toString());
                System.out.println("SUCESSO!\n" + detalhesLog);
            } catch (Exception e) {
                dbLog.setStatus("ERRO");
                dbLog.setDetails(e.getMessage());
                System.out.println("ERRO ao processar " + product + ": " + e.getMessage());
            } finally {
                logRepository.save(dbLog);
            }
        }

        System.out.println("=== PROCESSO RPA FINALIZADO ===");
    }
}
