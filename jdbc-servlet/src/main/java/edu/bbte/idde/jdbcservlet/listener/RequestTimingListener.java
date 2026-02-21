package edu.bbte.idde.jdbcservlet.listener;

import jakarta.servlet.ServletRequestEvent;
import jakarta.servlet.ServletRequestListener;
import jakarta.servlet.annotation.WebListener;
import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@WebListener
public class RequestTimingListener implements ServletRequestListener {

    private static final Logger LOG = LoggerFactory.getLogger(RequestTimingListener.class);
    private static final String START_TIME_ATTR = RequestTimingListener.class.getName() + ".startTime";

    @Override
    public void requestInitialized(ServletRequestEvent sre) {
        sre.getServletRequest().setAttribute(START_TIME_ATTR, System.currentTimeMillis());

        if (sre.getServletRequest() instanceof HttpServletRequest req) {
            LOG.info("Request started: {} {} from {}",
                    req.getMethod(), req.getRequestURI(), req.getRemoteAddr());
        } else {
            LOG.info("Request started (non-HTTP)");
        }
    }

    @Override
    public void requestDestroyed(ServletRequestEvent sre) {
        Object start = sre.getServletRequest().getAttribute(START_TIME_ATTR);
        long elapsed = (start instanceof Long s) ? (System.currentTimeMillis() - s) : -1;

        if (sre.getServletRequest() instanceof HttpServletRequest req) {
            LOG.info("Request finished: {} {} elapsed={}ms",
                    req.getMethod(), req.getRequestURI(), elapsed);
        } else {
            LOG.info("Request finished (non-HTTP) elapsed={}ms", elapsed);
        }
    }
}