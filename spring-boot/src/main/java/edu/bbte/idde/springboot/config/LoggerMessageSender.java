package edu.bbte.idde.springboot.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile("prod")
public class LoggerMessageSender implements MessageSender {

    private static final Logger LOG = LoggerFactory.getLogger(LoggerMessageSender.class);

    @Override
    public void sendMessage(String message) {
        LOG.info(message);
    }
}
