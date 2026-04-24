package com.company.inkafarma_project.security;

import com.company.inkafarma_project.entity.*;
import io.jmix.security.model.EntityAttributePolicyAction;
import io.jmix.security.model.EntityPolicyAction;
import io.jmix.security.role.annotation.EntityAttributePolicy;
import io.jmix.security.role.annotation.EntityPolicy;
import io.jmix.security.role.annotation.ResourceRole;
import io.jmix.securityflowui.role.annotation.MenuPolicy;
import io.jmix.securityflowui.role.annotation.ViewPolicy;

@ResourceRole(name = "External", code = ExternalRole.CODE)
public interface ExternalRole {
    String CODE = "external";

    @EntityAttributePolicy(entityClass = InventoryReport.class,
            attributes = "*", action = EntityAttributePolicyAction.MODIFY)
    @EntityPolicy(entityClass = InventoryReport.class, actions = EntityPolicyAction.ALL)
    void inventoryReport();

    @EntityAttributePolicy(entityClass = DemandAnalysis.class,
            attributes = "*", action = EntityAttributePolicyAction.MODIFY)
    @EntityPolicy(entityClass = DemandAnalysis.class, actions = EntityPolicyAction.ALL)
    void demandAnalysis();

    @MenuPolicy(menuIds = {
            "DemandView",
            "Inventory"
    })
    @ViewPolicy(viewIds = {
            "DemandView",
            "Inventory"
    })
    void screens();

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
}