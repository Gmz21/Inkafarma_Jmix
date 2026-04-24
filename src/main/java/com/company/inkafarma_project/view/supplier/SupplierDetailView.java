package com.company.inkafarma_project.view.supplier;

import com.company.inkafarma_project.entity.Supplier;
import com.company.inkafarma_project.view.main.MainView;
import com.vaadin.flow.router.Route;
import io.jmix.flowui.view.EditedEntityContainer;
import io.jmix.flowui.view.StandardDetailView;
import io.jmix.flowui.view.ViewController;
import io.jmix.flowui.view.ViewDescriptor;

@Route(value = "suppliers/:id", layout = MainView.class)
@ViewController(id = "Supplier.detail")
@ViewDescriptor(path = "supplier-detail-view.xml")
@EditedEntityContainer("supplierDc")
public class SupplierDetailView extends StandardDetailView<Supplier> {
}