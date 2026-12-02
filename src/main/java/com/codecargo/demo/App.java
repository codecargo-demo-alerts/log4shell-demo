package com.codecargo.demo;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/** Logs untrusted input with log4j-core 2.14.1 (Log4Shell). Deliberately vulnerable; do not deploy. */
public final class App {
    private static final Logger LOG = LogManager.getLogger(App.class);

    private App() {
    }

    public static void main(String[] args) {
        String userAgent = args.length > 0 ? args[0] : "unknown";
        LOG.info("Request from user agent: " + userAgent);
    }
}
