package edu.bbte.idde.springboot.controller;

import edu.bbte.idde.springboot.exception.ProductNotFoundException;
import edu.bbte.idde.springboot.model.Product;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private static final Logger LOG = LoggerFactory.getLogger(ProductController.class);

    @GetMapping("/{id}")
    public Product getById(@PathVariable Long id) {
        LOG.info("GET /api/products/{}", id);
        if (id == 1L) {
            return new Product("Sample Product", 4.5f);
        }
        throw new ProductNotFoundException(id);
    }
}
