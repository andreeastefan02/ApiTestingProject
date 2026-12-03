
package com.hapifyme.api.utils;

import org.awaitility.Awaitility;

import java.time.Duration;
import java.util.function.Supplier;

public class ApiPoller {

    private ApiPoller() {

    }

    public static void waitUntil(
            Supplier<Boolean> condition,
            int timeoutSeconds,
            int pollIntervalSeconds) {

        Awaitility.await()
                .atMost(Duration.ofSeconds(timeoutSeconds))
                .pollInterval(Duration.ofSeconds(pollIntervalSeconds))
                .until(condition::get);
    }
}
