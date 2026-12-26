package com.lipms.lipms.common.utils;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

    public final class DateTimeUtils {

        private static final DateTimeFormatter DATE_FORMAT =
                DateTimeFormatter.ofPattern("dd-MM-yyyy");

        private static final DateTimeFormatter DATE_TIME_FORMAT =
                DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");

        private DateTimeUtils() {
            // Utility class
        }

        public static LocalDate getCurrentDate() {
            return LocalDate.now();
        }

        public static LocalDateTime getCurrentDateTime() {
            return LocalDateTime.now();
        }

        public static String formatDate(LocalDate date) {
            return date == null ? null : date.format(DATE_FORMAT);
        }

        public static String formatDateTime(LocalDateTime dateTime) {
            return dateTime == null ? null : dateTime.format(DATE_TIME_FORMAT);
        }
    }

