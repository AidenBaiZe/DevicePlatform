package org.example.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.jdbc.core.JdbcTemplate;
import java.time.LocalDateTime;

@Service
public class DeviceControlService
{
    @Autowired
    private JdbcTemplate jdbcTemplate;

    public void sendControlCommand(String deviceId, Integer command, String operator) {
        String sql = "INSERT INTO device_control_command (device_id, command, operator, timestamp, status) VALUES (?, ?, ?, ?, ?)";
        jdbcTemplate.update(sql, deviceId, command, operator, LocalDateTime.now(), "PENDING");
        System.out.println("✅ 控制命令已发送: 设备=" + deviceId + ", 命令=" + command + ", 操作员=" + operator);
    }
}
