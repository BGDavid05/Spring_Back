package edu.bbte.idde.springboot.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class GreetingService {

    private static final Logger LOG = LoggerFactory.getLogger(GreetingService.class);

    @Value("${app.greeting-message:Hello World}")
    private String greetingMessage;

    public void greet() {
        LOG.info(greetingMessage);
    }
}
