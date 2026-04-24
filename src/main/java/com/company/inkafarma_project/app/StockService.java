package com.company.inkafarma_project.app;

import com.company.inkafarma_project.entity.DemandAnalysis;
import com.company.inkafarma_project.entity.MovementType;
import com.company.inkafarma_project.entity.Product;
import com.company.inkafarma_project.entity.StockMovement;
import io.jmix.core.DataManager;
import io.jmix.core.FetchPlan;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class StockService {
    private final DataManager dataManager;

    public StockService(DataManager dataManager){
        this.dataManager = dataManager;
    }

    @Transactional
    public void processMovement(StockMovement movement){
        Product product = dataManager.load(Product.class)
                .id(movement.getProduct().getId())
                .one();

        int currentStock = product.getCurrentStock() != null ? product.getCurrentStock():0;
        int qty = movement.getQuantity();

        if (movement.getType() == MovementType.EXIT && qty > currentStock){
            throw new IllegalStateException("Insufficient stock for this operation.");
        }

        if (movement.getType() == MovementType.ENTER) {
            product.setCurrentStock(currentStock + qty);
        }

        if (movement.getType() == MovementType.EXIT) {
            product.setCurrentStock(currentStock - qty);
        }

        dataManager.save(product, movement);

    }

    public List<DemandAnalysis> getDemandAnalysis() {
        List<Product> products = dataManager.load(Product.class)
                .all()
                .fetchPlan(FetchPlan.BASE)
                .list();

        return products.stream()
                .map(p -> {
                    List<StockMovement> movements = dataManager.load(StockMovement.class)
                            .query("select m from StockMovement m where m.product = :prod")
                            .parameter("prod", p)
                            .fetchPlan(FetchPlan.BASE)
                            .list();

                    if (movements.isEmpty()) return null;

                    int entries = movements.stream()
                            .filter(m -> m.getType() == MovementType.ENTER)
                            .mapToInt(StockMovement::getQuantity)
                            .sum();

                    int exits = movements.stream()
                            .filter(m -> m.getType() == MovementType.EXIT)
                            .mapToInt(StockMovement::getQuantity)
                            .sum();

                    DemandAnalysis dto = dataManager.create(DemandAnalysis.class);
                    dto.setProductName(p.getName());
                    dto.setTotalEntries(entries);
                    dto.setTotalExits(exits);
                    return dto;
                })
                .filter(dto -> dto != null)
                .toList();
    }
}