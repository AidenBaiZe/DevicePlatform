package org.example.model;

import java.time.Instant;
import java.time.LocalDateTime;

public class DeviceControlCommand {
    private Long id;
    private String deviceId;
    private Integer command;
    private String operator;
    private LocalDateTime timestamp;
    private String status;

    public DeviceControlCommand(){};

    public DeviceControlCommand(String deviceId, Integer command, String operator) {
        this.deviceId = deviceId;
        this.command = command;
        this.operator = operator;
        this.timestamp = LocalDateTime.now();
        this.status = "PENDING";
    }

    public DeviceControlCommand(Long id, String deviceId, Integer command, String operator,
                                LocalDateTime timestamp, String status) {
        this.id = id;
        this.deviceId = deviceId;
        this.command = command;
        this.operator = operator;
        this.timestamp = timestamp;
        this.status = status;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getDeviceId() { return deviceId; }
    public void setDeviceId(String deviceId) { this.deviceId = deviceId; }

    public Integer getCommand() { return command; }
    public void setCommand(Integer command) { this.command = command; }

    public String getOperator() { return operator; }
    public void setOperator(String operator) { this.operator = operator; }

    public LocalDateTime getTimestamp() { return timestamp; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getCommandDescription() {
        switch (command) {
            case 1: return "启动";
            case 2: return "停止";
            case 3: return "暂停";
            default: return "未知";
        }
    }
}
