package com.lipms.lipms.common.utils;
 public final class MaskingUtils {

        private MaskingUtils() {
            // Utility class
        }

        public static String maskEmail(String email) {

            if (email == null || !email.contains("@")) {
                return email;
            }

            String[] parts = email.split("@", 2);
            String username = parts[0];

            if (username.isEmpty()) {
                return email;
            }

            String maskedUsername = username.charAt(0) + "****";

            return maskedUsername + "@" + parts[1];
        }

        public static String maskPhoneNumber(String phoneNumber) {

            if (phoneNumber == null || phoneNumber.length() <= 4) {
                return phoneNumber;
            }

            int visibleDigits = 4;

            return "*".repeat(phoneNumber.length() - visibleDigits)
                    + phoneNumber.substring(phoneNumber.length() - visibleDigits);
        }

        public static String maskAadhaar(String aadhaar) {

            if (aadhaar == null || aadhaar.length() <= 4) {
                return aadhaar;
            }

            return "XXXXXXXX" + aadhaar.substring(aadhaar.length() - 4);
        }

        public static String maskAccountNumber(String accountNumber) {

            if (accountNumber == null || accountNumber.length() <= 4) {
                return accountNumber;
            }

            return "XXXX" + accountNumber.substring(accountNumber.length() - 4);
        }
    }

