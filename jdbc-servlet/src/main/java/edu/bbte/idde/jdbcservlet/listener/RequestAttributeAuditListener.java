package edu.bbte.idde.jdbcservlet.listener;

import jakarta.servlet.ServletRequestAttributeEvent;
import jakarta.servlet.ServletRequestAttributeListener;
import jakarta.servlet.annotation.WebListener;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@WebListener
public class RequestAttributeAuditListener implements ServletRequestAttributeListener {

    private static final Logger LOG = LoggerFactory.getLogger(RequestAttributeAuditListener.class);

    @Override
    public void attributeAdded(ServletRequestAttributeEvent event) {
        LOG.info("Request attribute added: {}={}", event.getName(), event.getValue());
    }

    @Override
    public void attributeRemoved(ServletRequestAttributeEvent event) {
        LOG.info("Request attribute removed: {} (oldValue={})", event.getName(), event.getValue());
    }

    @Override
    public void attributeReplaced(ServletRequestAttributeEvent event) {
        LOG.info("Request attribute replaced: {} (oldValue={})", event.getName(), event.getValue());
    }
}