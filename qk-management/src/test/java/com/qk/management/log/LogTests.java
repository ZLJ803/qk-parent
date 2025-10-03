package com.qk.management.log;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
/**
 *@author ZLJ
 *@date 2025/10/3 23:20
 *@Description
 */public class LogTests {
    public static final Logger log = LoggerFactory.getLogger(LogTests.class);

    public static void main(String[] args) {

        int a =100;

        log.info("info0000000000000000000000000000000");
        log.debug("debug00000000000000000000000000000");
        log.error("error000000000000000000000000000000");
        log.warn("warn00000000000000000000000000000000");
        log.trace("trace000000000000000000000000000000");
    }
}
