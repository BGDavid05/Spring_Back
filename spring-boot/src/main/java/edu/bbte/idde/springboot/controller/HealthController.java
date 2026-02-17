package edu.bbte.idde.springboot.controller;

import edu.bbte.idde.springboot.dto.HealthDTO;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/api")
public class HealthController {

    private static final Logger LOG = LoggerFactory.getLogger(HealthController.class);

    private HealthDTO.Status currentStatus = HealthDTO.Status.UP;

    @GetMapping("/health")
    public HealthDTO health() {
        LOG.info("GET /api/health");
        return new HealthDTO(LocalDateTime.now(), HealthDTO.Status.UP);
    }

    @GetMapping("/status")
    public HealthDTO.Status getStatus() {
        LOG.info("GET /api/status");
        return currentStatus;
    }

    @PutMapping("/status")
    public HealthDTO.Status updateStatus(@RequestBody HealthDTO.Status status) {
        LOG.info("PUT /api/status -> {}", status);
        this.currentStatus = status;
        return currentStatus;
    }
}
