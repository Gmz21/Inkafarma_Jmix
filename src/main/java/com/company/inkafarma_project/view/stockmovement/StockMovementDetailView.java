package com.company.inkafarma_project.view.stockmovement;

import com.company.inkafarma_project.app.StockService;
import com.company.inkafarma_project.entity.StockMovement;
import com.company.inkafarma_project.view.main.MainView;
import com.vaadin.flow.router.Route;
import io.jmix.flowui.view.*;

@Route(value = "stock-movements/:id", layout = MainView.class)
@ViewController(id = "StockMovement.detail")
@ViewDescriptor(path = "stock-movement-detail-view.xml")
@EditedEntityContainer("stockMovementDc")
public class StockMovementDetailView extends StandardDetailView<StockMovement> {

    private final StockService stockService;

    public StockMovementDetailView(StockService stockService){
        this.stockService = stockService;
    }

    @Subscribe
    public void onBeforeSave(BeforeSaveEvent event){
        stockService.processMovement(getEditedEntity());
    }
}