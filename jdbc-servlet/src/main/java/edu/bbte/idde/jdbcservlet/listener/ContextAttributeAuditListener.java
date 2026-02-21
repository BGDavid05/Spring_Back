package edu.bbte.idde.jdbcservlet.listener;

import jakarta.servlet.ServletContextAttributeEvent;
import jakarta.servlet.ServletContextAttributeListener;
import jakarta.servlet.annotation.WebListener;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@WebListener
public class ContextAttributeAuditListener implements ServletContextAttributeListener {

    private static final Logger LOG = LoggerFactory.getLogger(ContextAttributeAuditListener.class);

    @Override
    public void attributeAdded(ServletContextAttributeEvent event) {
        LOG.info("Context attribute added: {}={}", event.getName(), event.getValue());
    }

    @Override
    public void attributeRemoved(ServletContextAttributeEvent event) {
        LOG.info("Context attribute removed: {} (oldValue={})", event.getName(), event.getValue());
    }

    @Override
    public void attributeReplaced(ServletContextAttributeEvent event) {
        // event.getValue() itt altalbn a regi ertek
        LOG.info("Context attribute replaced: {} (oldValue={})", event.getName(), event.getValue());
    }
}