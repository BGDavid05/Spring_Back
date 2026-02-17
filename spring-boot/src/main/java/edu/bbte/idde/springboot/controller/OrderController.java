package edu.bbte.idde.springboot.controller;

import edu.bbte.idde.springboot.exception.InvalidOrderException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private static final Logger LOG = LoggerFactory.getLogger(OrderController.class);

    @PostMapping
    public ResponseEntity<Map<String, Object>> create(@RequestBody Map<String, Object> body) {
        LOG.info("POST /api/orders");

        String productName = (String) body.get("productName");
        Integer quantity = (Integer) body.get("quantity");

        if (productName == null || productName.isBlank()) {
            throw new InvalidOrderException("Product name is required");
        }
        if (quantity == null || quantity <= 0) {
            throw new InvalidOrderException("Quantity must be greater than 0");
        }

        Map<String, Object> response = Map.of(
                "id", UUID.randomUUID().toString(),
                "productName", productName,
                "quantity", quantity
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}
