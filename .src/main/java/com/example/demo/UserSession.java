package com.example.demo;


    public class UserSession {
        private static int signInId;
        private static int OrderId;


        // Private constructor to prevent instantiation
        private UserSession() {
            // Private constructor to prevent instantiation
        }

        // Getter for signInId
        public static int getSignInId() {
            return signInId;
        }

        // Setter for signInId
        public static void setSignInId(int signInId) {
            UserSession.signInId = signInId;
        }


        public static int getOrderId() {
            return OrderId;
        }

        // Setter for signInId
        public static void setOrderId(int OrderId) {
            UserSession.OrderId = OrderId;
        }
    }
