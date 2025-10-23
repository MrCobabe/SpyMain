package com.laf.monitoring2;

import org.springframework.stereotype.Component;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class ScreenshotStore {
    private final Map<String, byte[]> latestScreenshots = new ConcurrentHashMap<>();
    public Map<String, byte[]> getLatestScreenshots() {
        return latestScreenshots;
    }

}
