package edu.bbte.idde.jdbcservlet.filter;

import edu.bbte.idde.jdbcservlet.config.ConfigProvider;
import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.FilterConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;

@WebFilter("/*")
public class LoggingFilter implements Filter {

    private static final Logger LOG = LoggerFactory.getLogger(LoggingFilter.class);

    private String logLevel;

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        logLevel = ConfigProvider.getString("filter.log.level", "INFO");
        LOG.info("LoggingFilter initialized with log level: {}", logLevel);
    }

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        HttpServletRequest httpRequest = (HttpServletRequest) request;
        HttpServletResponse httpResponse = (HttpServletResponse) response;

        String method = httpRequest.getMethod();
        String uri = httpRequest.getRequestURI();
        String remoteAddr = httpRequest.getRemoteAddr();

        if ("DEBUG".equalsIgnoreCase(logLevel)) {
            LOG.debug("Incoming request: {} {} from {}", method, uri, remoteAddr);
        } else {
            LOG.info("Incoming request: {} {} from {}", method, uri, remoteAddr);
        }

        long startTime = System.currentTimeMillis();
        chain.doFilter(request, response);
        long elapsed = System.currentTimeMillis() - startTime;

        if ("DEBUG".equalsIgnoreCase(logLevel)) {
            LOG.debug("Response: status={} elapsed={}ms", httpResponse.getStatus(), elapsed);
        } else {
            LOG.info("Response: status={} elapsed={}ms", httpResponse.getStatus(), elapsed);
        }
    }

    @Override
    public void destroy() {
        LOG.info("LoggingFilter destroyed");
    }
}
