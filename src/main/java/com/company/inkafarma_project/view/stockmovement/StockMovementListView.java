package com.company.inkafarma_project.view.stockmovement;

import com.company.inkafarma_project.entity.StockMovement;

import com.company.inkafarma_project.view.main.MainView;

import com.vaadin.flow.router.Route;
import io.jmix.flowui.view.*;


@Route(value = "stock-movements", layout = MainView.class)
@ViewController(id = "StockMovement.list")
@ViewDescriptor(path = "stock-movement-list-view.xml")
@LookupComponent("stockMovementsDataGrid")
@DialogMode(width = "64em")
public class StockMovementListView extends StandardListView<StockMovement> {
}