package com.company.inkafarma_project.view.demand;


import com.company.inkafarma_project.app.StockService;
import com.company.inkafarma_project.entity.DemandAnalysis;
import com.company.inkafarma_project.view.main.MainView;

import com.vaadin.flow.router.Route;
import io.jmix.flowui.model.CollectionContainer;
import io.jmix.flowui.view.*;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

@Route(value = "demand-view", layout = MainView.class)
@ViewController(id = "DemandView")
@ViewDescriptor(path = "demand-view.xml")
public class DemandView extends StandardView {

    @Autowired
    private StockService stockService;

    @ViewComponent
    private CollectionContainer<DemandAnalysis> demandAnalysisDc;

    @Subscribe
    public void onBeforeShow(BeforeShowEvent event) {
        List<DemandAnalysis> data = stockService.getDemandAnalysis();
        demandAnalysisDc.setItems(data);
    }

}