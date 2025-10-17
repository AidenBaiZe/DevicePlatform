package org.example;

public class Main {
    public static void main(String[] args) {
        try {
            SpringBootWebSocketApplication.main(args);
        } catch (Exception e) {
            System.err.println("application error" + e.getMessage());
            e.printStackTrace();
        }
    }
}