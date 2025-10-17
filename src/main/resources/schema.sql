CREATE TABLE IF NOT EXISTS temperature_record (
    id BIGSERIAL PRIMARY KEY,
    device_id VARCHAR(255) NOT NULL,
    temperature DOUBLE PRECISION NOT NULL,
    timestamp VARCHAR(255) NOT NULL,
    received_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);
CREATE INDEX IF NOT EXISTS idx_device_id ON temperature_record(device_id);
CREATE INDEX IF NOT EXISTS idx_received_at ON temperature_record(received_at);

CREATE TABLE IF NOT EXISTS device_control_command (
    id BIGSERIAL PRIMARY KEY,
    device_id VARCHAR(255) NOT NULL,
    command INTEGER NOT NULL,
    operator VARCHAR(255) NOT NULL,
    timestamp TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    status VARCHAR(50) NOT NULL DEFAULT 'PENDING'
);
CREATE INDEX IF NOT EXISTS idx_command_device_id ON device_control_command(device_id);
CREATE INDEX IF NOT EXISTS idx_command_timestamp ON device_control_command(timestamp);

CREATE TABLE IF NOT EXISTS device_status (
    id BIGSERIAL PRIMARY KEY,
    device_id VARCHAR(255) NOT NULL UNIQUE,
    status INTEGER NOT NULL,
    last_command INTEGER,
    last_update TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    description VARCHAR(500)
);
CREATE INDEX IF NOT EXISTS idx_command_device_id ON device_control_command(device_id);
CREATE INDEX IF NOT EXISTS idx_command_timestamp ON device_control_command(timestamp);
