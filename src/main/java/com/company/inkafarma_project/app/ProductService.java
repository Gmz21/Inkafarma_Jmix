package com.company.inkafarma_project.app;

import com.company.inkafarma_project.entity.InventoryReport;
import com.company.inkafarma_project.entity.Product;
import io.jmix.core.DataManager;
import io.jmix.core.FetchPlan;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
public class ProductService {
    private final DataManager dataManager;

    public ProductService(DataManager dataManager) { this.dataManager = dataManager; }

    public List<InventoryReport> getInventoryReport() {
        List<Product> products = dataManager.load(Product.class)
                .all()
                .fetchPlan(FetchPlan.BASE)
                .list();

        LocalDate today = LocalDate.now();

        return products.stream().map(p -> {
            InventoryReport row = dataManager.create(InventoryReport.class);
            row.setProductName(p.getName());
            row.setCurrentStock(p.getCurrentStock() != null ? p.getCurrentStock() : 0);
            row.setExpirationDate(p.getExpirationDate());
            row.setPurchasePrice(p.getPurchasePrice());

            if (p.getExpirationDate() != null) {
                row.setDaysLeft(ChronoUnit.DAYS.between(today, p.getExpirationDate()));
            } else {
                row.setDaysLeft(0L);
            }

            // Valor total: 0 si falta precio o stock
            int stock = row.getCurrentStock() != null ? row.getCurrentStock() : 0;
            BigDecimal price = p.getPurchasePrice() != null ? p.getPurchasePrice() : BigDecimal.ZERO;
            row.setTotalValue(price.multiply(BigDecimal.valueOf(stock)));

            return row;
        }).toList();
    }
}