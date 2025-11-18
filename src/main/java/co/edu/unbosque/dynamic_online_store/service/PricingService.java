package co.edu.unbosque.dynamic_online_store.service;

import co.edu.unbosque.dynamic_online_store.model.ProductContext;
import org.kie.api.runtime.KieContainer;
import org.kie.api.runtime.KieSession;
import org.springframework.stereotype.Service;

@Service
public class PricingService {

    private final KieContainer kieContainer;

    public PricingService(KieContainer kieContainer) {
        this.kieContainer = kieContainer;
    }

    public ProductContext evaluate(ProductContext ctx) {
        KieSession session = kieContainer.newKieSession("rulesKSession");
        session.insert(ctx);
        session.fireAllRules();
        session.dispose();
        return ctx;
    }
}
