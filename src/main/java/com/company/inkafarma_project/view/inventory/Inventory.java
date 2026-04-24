package com.company.inkafarma_project.view.inventory;


import com.company.inkafarma_project.app.ProductService;
import com.company.inkafarma_project.entity.InventoryReport;
import com.company.inkafarma_project.view.main.MainView;

import com.vaadin.flow.router.Route;
import io.jmix.flowui.model.CollectionContainer;
import io.jmix.flowui.view.*;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

@Route(value = "inventory", layout = MainView.class)
@ViewController(id = "Inventory")
@ViewDescriptor(path = "inventory.xml")
public class Inventory extends StandardView {

    @Autowired
    private ProductService productService;

    @ViewComponent
    private CollectionContainer<InventoryReport> inventoryReportDc;

    @Subscribe
    public void onBeforeShow(BeforeShowEvent event){
        List<InventoryReport> data = productService.getInventoryReport();
        inventoryReportDc.setItems(data);
    }

}