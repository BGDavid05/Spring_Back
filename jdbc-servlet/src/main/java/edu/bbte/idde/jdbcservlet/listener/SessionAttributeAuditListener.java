package edu.bbte.idde.jdbcservlet.listener;

import jakarta.servlet.annotation.WebListener;
import jakarta.servlet.http.HttpSessionAttributeListener;
import jakarta.servlet.http.HttpSessionBindingEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@WebListener
public class SessionAttributeAuditListener implements HttpSessionAttributeListener {

    private static final Logger LOG = LoggerFactory.getLogger(SessionAttributeAuditListener.class);

    @Override
    public void attributeAdded(HttpSessionBindingEvent event) {
        LOG.info("Session attribute added: sessionId={} {}={}",
                event.getSession().getId(), event.getName(), event.getValue());
    }

    @Override
    public void attributeRemoved(HttpSessionBindingEvent event) {
        LOG.info("Session attribute removed: sessionId={} {} (oldValue={})",
                event.getSession().getId(), event.getName(), event.getValue());
    }

    @Override
    public void attributeReplaced(HttpSessionBindingEvent event) {
        LOG.info("Session attribute replaced: sessionId={} {} (oldValue={})",
                event.getSession().getId(), event.getName(), event.getValue());
    }
}