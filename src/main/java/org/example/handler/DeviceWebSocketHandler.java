package org.example.handler;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.example.service.TemperatureService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.*;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class DeviceWebSocketHandler implements WebSocketHandler {
    private final ObjectMapper objectMapper = new ObjectMapper();
    private final Map<String, WebSocketSession> sessions = new ConcurrentHashMap<>();
    
    @Autowired
    private TemperatureService temperatureService;
    @Override
    public void afterConnectionEstablished(WebSocketSession session) {
        sessions.put(session.getId(), session);
        System.out.println("Device connected: " + session.getId());
    }
    @Override
    public void handleMessage(WebSocketSession session, WebSocketMessage<?> message) throws Exception {
        if (message instanceof TextMessage) {
            String payload = ((TextMessage) message).getPayload();
            System.out.println("Receive messages: " + payload);
            
            try {
                Map<String, Object> data = objectMapper.readValue(payload, Map.class);

                if(data.containsKey("command")) {
                    handleContrlResponse()
                }
                String deviceId = (String) data.get("deviceId");
                Double temperature = ((Number) data.get("temperature")).doubleValue();
                String timestamp = (String) data.get("timestamp");
                
                System.out.println("Device: " + deviceId + ", Temperature: " + String.format("%.2f", temperature) + "°C, Time: " + timestamp);
                
                // 保存温度数据到数据库
                temperatureService.saveTemperature(deviceId, temperature, timestamp);
                System.out.println("温度数据已保存: " + deviceId + " - " + temperature + "°C");
                
                String response = objectMapper.writeValueAsString(Map.of(
                        "status", "success",
                        "message", "received",
                        "deviceID", deviceId,
                        "receivedTemp", temperature,
                        "timestamp", timestamp
                ));
                
                session.sendMessage(new TextMessage(response));
                System.out.println("call back:" + deviceId);
                
            } catch (Exception e) {
                System.err.println("error: " + e.getMessage());
                String errorResponse = objectMapper.writeValueAsString(Map.of(
                        "status", "error",
                        "message", "failed"
                ));
                session.sendMessage(new TextMessage(errorResponse));
            }
        }
    }

    @Override
    public void handleTransportError(WebSocketSession session, Throwable exception) throws Exception {
        System.out.println("connection failed: " + exception.getMessage());
        sessions.remove(session.getId());
    }

    @Override
    public void afterConnectionClosed(WebSocketSession session, CloseStatus closeStatus) throws Exception {
        sessions.remove(session.getId());
        System.out.println("device disconnect: " + session.getId());
    }

    @Override
    public boolean supportsPartialMessages() {
        return false;
    }
}
