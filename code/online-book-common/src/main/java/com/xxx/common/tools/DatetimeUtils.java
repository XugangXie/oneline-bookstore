package com.xxx.common.tools;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;

/**
 * 日期时间常用格式化与解析。
 */
public final class DatetimeUtils {

    private static final DateTimeFormatter DEFAULT_FORMATTER =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    private DatetimeUtils() {
    }

    public static String format(LocalDateTime time) {
        if (time == null) {
            return null;
        }
        return DEFAULT_FORMATTER.format(time);
    }

    public static LocalDateTime parse(String text) {
        if (text == null || text.isBlank()) {
            return null;
        }
        return LocalDateTime.parse(text, DEFAULT_FORMATTER);
    }

    public static long toEpochMilli(LocalDateTime time, ZoneId zoneId) {
        if (time == null || zoneId == null) {
            throw new IllegalArgumentException("time and zoneId must not be null");
        }
        return time.atZone(zoneId).toInstant().toEpochMilli();
    }

    public static LocalDateTime fromEpochMilli(long epochMilli, ZoneId zoneId) {
        if (zoneId == null) {
            throw new IllegalArgumentException("zoneId must not be null");
        }
        return ZonedDateTime.ofInstant(java.time.Instant.ofEpochMilli(epochMilli), zoneId).toLocalDateTime();
    }
}
