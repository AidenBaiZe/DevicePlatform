package org.example.service;

import org.example.model.TemperatureRecord;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Service;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class TemperatureService {
    @Autowired
    private JdbcTemplate jdbcTemplate;
    public void saveTemperature(String deviceID, Double temperature, String timestamp) {
        String sql = "INSERT INTO temperature_record (device_id, temperature, timestamp, received_at) VALUES (?, ?, ?, ?)";
        jdbcTemplate.update(sql, deviceID, temperature, timestamp, LocalDateTime.now());
        System.out.println("温度数据已保存: " + deviceID + " - " + temperature + "°C");
    }

    //获取所有温度
    public List<TemperatureRecord> getAllTemperatures() {
        String sql = "SELECT * FROM temperature_record ORDER BY received_at DESC";
        return jdbcTemplate.query(sql, new TemperatureRecordRowMapper());
    }

    //根据设备ID获取温度记录
    public List<TemperatureRecord> getTemperaturesByDevice(String deviceID) {
        String sql = "SELECT * FROM temperature_record WHERE device_id = ? ORDER BY received_at DESC";
        return jdbcTemplate.query(sql, new TemperatureRecordRowMapper(), deviceID);
    }

    //获取最近N条温度
    public List<TemperatureRecord> getRecentTemperatures(int limit) {
        String sql = "SELECT * FROM temperature_record ORDER BY received_at DESC LIMIT ?";
        return jdbcTemplate.query(sql, new TemperatureRecordRowMapper(), limit);
    }

    //获取总记录
    public int getRecordCount() {
        String sql = "SELECT COUNT(*) FROM temperature_record";
        return jdbcTemplate.queryForObject(sql, Integer.class);
    }

    //获取指定设备的记录数
    public int getRecordCountByDevice(String deviceID) {
        String sql = "SELECT COUNT(*) FROM temperature_record WHERE device_id = ?";
        return jdbcTemplate.queryForObject(sql, Integer.class, deviceID);
    }






    private static class TemperatureRecordRowMapper implements RowMapper<TemperatureRecord> {
        @Override
        public TemperatureRecord mapRow(ResultSet rs, int rowNum) throws SQLException {
            return new TemperatureRecord(
                    rs.getLong("id"),
                    rs.getString("device_id"),
                    rs.getDouble("temperature"),
                    rs.getString("timestamp"),
                    rs.getTimestamp("received_at").toLocalDateTime()
            );
        }
    }
}
