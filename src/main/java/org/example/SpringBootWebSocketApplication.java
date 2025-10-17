package org.example;

import org.example.handler.DeviceWebSocketHandler;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.socket.config.annotation.EnableWebSocket;
import org.springframework.web.socket.config.annotation.WebSocketConfigurer;
import org.springframework.web.socket.config.annotation.WebSocketHandlerRegistry;

@SpringBootApplication
@EnableWebSocket
public class SpringBootWebSocketApplication implements WebSocketConfigurer {
    @Autowired
    private DeviceWebSocketHandler deviceWebSocketHandler;
    public static void main(String[] args) {
        SpringApplication.run(SpringBootWebSocketApplication.class, args);
        System.out.println(": ws://localhost:8080/ws/device");
    }
    @Override
    public void registerWebSocketHandlers(WebSocketHandlerRegistry registry) {
        registry.addHandler(deviceWebSocketHandler, "/ws/device")
                .setAllowedOrigins("*");
    }
}