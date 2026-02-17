package edu.bbte.idde.springboot.config;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile("dev")
public class ConsoleMessageSender implements MessageSender {

    @Override
    public void sendMessage(String message) {
        System.out.println(message);
    }
}
