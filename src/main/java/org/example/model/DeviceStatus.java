package org.example.model;

import java.time.LocalDateTime;

public class DeviceStatus {
    private Long id;
    private String deviceId;
    private Integer status;
    private Integer lastCommand;
    private LocalDateTime lastUpdate;
    private String description;

    public DeviceStatus() {}

    public DeviceStatus(String deviceId, Integer status) {
        this.deviceId = deviceId;
        this.status = status;
        this.lastUpdate = LocalDateTime.now();
    }

    public DeviceStatus(Long id, String deviceId, Integer status, Integer lastCommand,
                        LocalDateTime lastUpdate, String description) {
        this.id = id;
        this.deviceId = deviceId;
        this.status = status;
        this.lastCommand = lastCommand;
        this.lastUpdate = lastUpdate;
        this.description = description;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getDeviceId() { return deviceId; }
    public void setDeviceId(String deviceId) { this.deviceId = deviceId; }

    public Integer getStatus() { return status; }
    public void setStatus(Integer status) { this.status = status; }

    public Integer getLastCommand() { return lastCommand; }
    public void setLastCommand(Integer lastCommand) { this.lastCommand = lastCommand; }

    public LocalDateTime getLastUpdate() { return lastUpdate; }
    public void setLastUpdate(LocalDateTime lastUpdate) { this.lastUpdate = lastUpdate; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getStatusDescription() {
        switch (status) {
            case 1: return "运行中";
            case 2: return "已停止";
            case 3: return "已暂停";
            default: return "未知状态";
        }
    }

    public String getLastCommandDescription() {
        if (lastCommand == null) return "无";
        switch (lastCommand) {
            case 1: return "启动";
            case 2: return "停止";
            case 3: return "暂停";
            default: return "未知";
        }
    }
}
