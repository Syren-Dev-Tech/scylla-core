package com.github.syren_dev_tech.scylla;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Common utility class for the Scylla mod.
 */
public class ScyllaCommon {
    /**
     * Logger for the Scylla mod.
     */
    public static final Logger LOGGER = LoggerFactory.getLogger(ScyllaCommon.class);

    /**
     * The mod ID for Scylla.
     */
    public static final String MOD_ID = "scylla";

    /**
     * Constructs a new ScyllaCommon instance.
     */
    public ScyllaCommon() { // NOSONAR - Constructor must be public
        LOGGER.info("Time to do a little modding...");
    }
}
