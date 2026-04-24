package com.company.inkafarma_project.security;

import com.company.inkafarma_project.entity.*;
import io.jmix.security.model.EntityAttributePolicyAction;
import io.jmix.security.model.EntityPolicyAction;
import io.jmix.security.role.annotation.EntityAttributePolicy;
import io.jmix.security.role.annotation.EntityPolicy;
import io.jmix.security.role.annotation.ResourceRole;
import io.jmix.securityflowui.role.annotation.MenuPolicy;
import io.jmix.securityflowui.role.annotation.ViewPolicy;

@ResourceRole(name = "Personal", code = PersonalRole.CODE)
public interface PersonalRole {
    String CODE = "personal";

    @EntityAttributePolicy(entityClass = DemandAnalysis.class,
            attributes = "*", action = EntityAttributePolicyAction.MODIFY)
    @EntityPolicy(entityClass = DemandAnalysis.class, actions = EntityPolicyAction.ALL)
    void demandAnalysis();

    @EntityAttributePolicy(entityClass = InventoryReport.class,
            attributes = "*", action = EntityAttributePolicyAction.MODIFY)
    @EntityPolicy(entityClass = InventoryReport.class, actions = EntityPolicyAction.ALL)
    void inventoryReport();

    @EntityAttributePolicy(entityClass = Product.class,
            attributes = "*", action = EntityAttributePolicyAction.MODIFY)
    @EntityPolicy(entityClass = Product.class, actions = EntityPolicyAction.ALL)
    void product();

    @EntityAttributePolicy(entityClass = StockMovement.class,
            attributes = "*", action = EntityAttributePolicyAction.MODIFY)
    @EntityPolicy(entityClass = StockMovement.class, actions = EntityPolicyAction.ALL)
    void stockMovement();

    @EntityAttributePolicy(entityClass = Supplier.class,
            attributes = "*", action = EntityAttributePolicyAction.MODIFY)
    @EntityPolicy(entityClass = Supplier.class, actions = EntityPolicyAction.ALL)
    void supplier();

    @MenuPolicy(menuIds = {
            "Product.list",
            "Supplier.list",
            "StockMovement.list",
            "DemandView",
            "Inventory"
    })
    @ViewPolicy(viewIds = {
            "Product.list",
            "Supplier.list",
            "StockMovement.list",
            "DemandView",
            "Inventory",
            "Product.detail",
            "StockMovement.detail",
            "Supplier.detail"
    })
    void screens();
}