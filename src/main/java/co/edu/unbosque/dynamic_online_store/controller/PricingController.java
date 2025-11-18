package co.edu.unbosque.dynamic_online_store.controller;


import co.edu.unbosque.dynamic_online_store.model.ProductContext;
import co.edu.unbosque.dynamic_online_store.service.PricingService;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/pricing")
public class PricingController {

    private final PricingService service;

    public PricingController(PricingService service) {
        this.service = service;
    }

    @PostMapping("/evaluate")
    public ProductContext evaluate(@RequestBody ProductContext ctx) {
        return service.evaluate(ctx);
    }
}
