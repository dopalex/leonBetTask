package org.example.util;

public class TimeUtil {
    public static String toUtc(long kickoffMillis) {
        return java.time.Instant.ofEpochMilli(kickoffMillis)
                .atOffset(java.time.ZoneOffset.UTC)
                .format(java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss 'UTC'"));
    }
}
